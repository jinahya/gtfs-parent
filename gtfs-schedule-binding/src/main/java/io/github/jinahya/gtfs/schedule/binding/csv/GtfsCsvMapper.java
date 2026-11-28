package io.github.jinahya.gtfs.schedule.binding.csv;

import java.io.IOException;
import java.io.Reader;
import java.io.UncheckedIOException;
import java.io.Writer;
import java.lang.reflect.Constructor;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.NoSuchElementException;
import java.util.Objects;
import java.util.Spliterator;
import java.util.Spliterators;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentMap;
import java.util.function.Function;
import java.util.stream.Stream;
import java.util.stream.StreamSupport;

/**
 * Maps records of a dataset file to and from instances of its binding class.
 * <p>
 * Reading is lenient: unknown columns are ignored, missing columns and empty values are {@code null}, and values are
 * stripped of surrounding spaces. Writing is strict: all columns are written in the order defined by the
 * specification, and numbers are written in plain (non-scientific) notation.
 *
 * @param <T> binding type
 */
public final class GtfsCsvMapper<T> {

    private static final ConcurrentMap<Class<?>, GtfsCsvMapper<?>> MAPPERS = new ConcurrentHashMap<>();

    /**
     * Returns the mapper for specified binding class.
     *
     * @param type the binding class, e.g. {@code Stop.class}.
     * @param <T>  binding type
     * @return the mapper for {@code type}.
     * @throws IllegalArgumentException if {@code type} is not a binding class.
     */
    @SuppressWarnings("unchecked")
    public static <T> GtfsCsvMapper<T> of(final Class<T> type) {
        Objects.requireNonNull(type, "type is null");
        return (GtfsCsvMapper<T>) MAPPERS.computeIfAbsent(type, GtfsCsvMapper::new);
    }

    private record Column(String name, Class<?> type, Method getter, Method setter) {
    }

    private static String camel(final String columnName) {
        final StringBuilder b = new StringBuilder(columnName.length());
        boolean upper = true; // the property name follows "get"/"set"
        for (final char c : columnName.toCharArray()) {
            if (c == '_') {
                upper = true;
                continue;
            }
            b.append(upper ? Character.toUpperCase(c) : c);
            upper = false;
        }
        return b.toString();
    }

    private GtfsCsvMapper(final Class<T> type) {
        super();
        this.type = type;
        try {
            fileName = (String) type.getField("FILE_NAME").get(null);
            @SuppressWarnings("unchecked") final List<String> names =
                    (List<String>) type.getField("COLUMN_NAMES").get(null);
            final List<Column> columns = new ArrayList<>(names.size());
            for (final String name : names) {
                final String property = camel(name);
                final Method getter = type.getMethod("get" + property);
                final Method setter = type.getMethod("set" + property, getter.getReturnType());
                columns.add(new Column(name, getter.getReturnType(), getter, setter));
            }
            this.columns = List.copyOf(columns);
            constructor = type.getConstructor();
        } catch (final ReflectiveOperationException | ClassCastException roe) {
            throw new IllegalArgumentException("not a binding class: " + type, roe);
        }
    }

    // ---------------------------------------------------------------------------------------------------------- values
    private static Object parse(final Class<?> type, final String value) {
        if (type == String.class) {
            return value;
        }
        if (type == Integer.class) {
            return Integer.valueOf(value);
        }
        if (type == Double.class) {
            return Double.valueOf(value);
        }
        if (type == BigDecimal.class) {
            return new BigDecimal(value);
        }
        throw new AssertionError("unhandled type: " + type);
    }

    private static String format(final Object value) {
        return switch (value) {
            case null -> null;
            case Double d -> BigDecimal.valueOf(d).stripTrailingZeros().toPlainString();
            case BigDecimal d -> d.toPlainString();
            default -> value.toString();
        };
    }

    // --------------------------------------------------------------------------------------------------------- reading

    /**
     * Returns a lazily populated stream of instances read from specified reader. The stream should be closed, which
     * closes the {@code reader}.
     *
     * @param reader the reader of the file content; should decode {@code UTF-8}.
     * @return a stream of instances.
     * @throws IOException if an I/O error occurs while reading the header.
     */
    public Stream<T> read(final Reader reader) throws IOException {
        final GtfsCsvReader csv = new GtfsCsvReader(reader);
        final Function<List<String>, T> mapper = mapper(csv.getHeader());
        final Iterator<T> iterator = new Iterator<>() {
            private List<String> next;
            private int line = 1; // the header

            @Override
            public boolean hasNext() {
                if (next == null) {
                    try {
                        next = csv.readRecord();
                    } catch (final IOException ioe) {
                        throw new UncheckedIOException(ioe);
                    }
                    line++;
                }
                return next != null;
            }

            @Override
            public T next() {
                if (!hasNext()) {
                    throw new NoSuchElementException();
                }
                try {
                    return mapper.apply(next);
                } catch (final IllegalArgumentException iae) {
                    throw new IllegalArgumentException(fileName + ", record " + line + ": " + iae.getMessage(), iae);
                } finally {
                    next = null;
                }
            }
        };
        return StreamSupport.stream(
                Spliterators.spliteratorUnknownSize(iterator, Spliterator.ORDERED | Spliterator.NONNULL), false
        ).onClose(() -> {
            try {
                csv.close();
            } catch (final IOException ioe) {
                throw new UncheckedIOException(ioe);
            }
        });
    }

    private Function<List<String>, T> mapper(final List<String> header) {
        final int[] indices = columns.stream().mapToInt(c -> header.indexOf(c.name())).toArray();
        return record -> {
            final T instance;
            try {
                instance = constructor.newInstance();
            } catch (final ReflectiveOperationException roe) {
                throw new RuntimeException(roe);
            }
            for (int i = 0; i < indices.length; i++) {
                final int index = indices[i];
                if (index < 0 || index >= record.size()) {
                    continue; // missing column, or a short record
                }
                final String value = record.get(index).strip();
                if (value.isEmpty()) {
                    continue;
                }
                final Column column = columns.get(i);
                final Object parsed;
                try {
                    parsed = parse(column.type(), value);
                } catch (final NumberFormatException nfe) {
                    throw new IllegalArgumentException(column.name() + ": invalid value: " + value, nfe);
                }
                invoke(column.setter(), instance, parsed);
            }
            return instance;
        };
    }

    // --------------------------------------------------------------------------------------------------------- writing

    /**
     * Writes specified instances, preceded by the header, to specified writer. The {@code writer} is flushed, but not
     * closed.
     *
     * @param writer    the writer; should encode {@code UTF-8}.
     * @param instances the instances to write.
     * @throws IOException if an I/O error occurs.
     */
    public void write(final Writer writer, final Iterable<? extends T> instances) throws IOException {
        Objects.requireNonNull(instances, "instances is null");
        final GtfsCsvWriter csv = new GtfsCsvWriter(writer, columns.stream().map(Column::name).toList());
        final List<String> values = new ArrayList<>(columns.size());
        for (final T instance : instances) {
            values.clear();
            for (final Column column : columns) {
                values.add(format(invoke(column.getter(), instance)));
            }
            csv.writeRecord(values);
        }
        csv.flush();
    }

    // -----------------------------------------------------------------------------------------------------------------
    private static Object invoke(final Method method, final Object target, final Object... args) {
        try {
            return method.invoke(target, args);
        } catch (final IllegalAccessException iae) {
            throw new RuntimeException(iae);
        } catch (final InvocationTargetException ite) {
            throw new RuntimeException(ite.getCause());
        }
    }

    /**
     * Returns the binding class.
     *
     * @return the binding class.
     */
    public Class<T> getType() {
        return type;
    }

    /**
     * Returns the name of the dataset file, e.g. {@code stops.txt}.
     *
     * @return the name of the dataset file.
     */
    public String getFileName() {
        return fileName;
    }

    private final Class<T> type;

    private final String fileName;

    private final List<Column> columns;

    private final Constructor<T> constructor;
}
