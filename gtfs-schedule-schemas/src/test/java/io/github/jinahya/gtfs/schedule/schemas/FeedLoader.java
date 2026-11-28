package io.github.jinahya.gtfs.schedule.schemas;

import io.github.jinahya.gtfs.schedule.binding.Agency;
import io.github.jinahya.gtfs.schedule.binding.Calendar;
import io.github.jinahya.gtfs.schedule.binding.CalendarDate;
import io.github.jinahya.gtfs.schedule.binding.FareAttribute;
import io.github.jinahya.gtfs.schedule.binding.FareRule;
import io.github.jinahya.gtfs.schedule.binding.FeedInfo;
import io.github.jinahya.gtfs.schedule.binding.Frequency;
import io.github.jinahya.gtfs.schedule.binding.Level;
import io.github.jinahya.gtfs.schedule.binding.Pathway;
import io.github.jinahya.gtfs.schedule.binding.Route;
import io.github.jinahya.gtfs.schedule.binding.Shape;
import io.github.jinahya.gtfs.schedule.binding.Stop;
import io.github.jinahya.gtfs.schedule.binding.StopTime;
import io.github.jinahya.gtfs.schedule.binding.Transfer;
import io.github.jinahya.gtfs.schedule.binding.Trip;
import io.github.jinahya.gtfs.schedule.binding.csv.GtfsZip;

import java.io.IOException;
import java.lang.reflect.Method;
import java.math.BigDecimal;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Types;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;
import java.util.stream.Stream;
import java.util.zip.ZipFile;

/**
 * A minimal loader of the schema tables, for testing the schemas.
 * <p>
 * Applies the column mapping rules of the schemas: table names are the binding class names in snake case, column names
 * are the spec names, dates become {@code DATE}s, and times become seconds since "noon minus 12h". It is not the
 * persistence layer; it does no validation and inserts row by row.
 */
public final class FeedLoader {

    /**
     * The binding classes of the schema tables, in an order satisfying the foreign keys.
     */
    public static final List<Class<?>> TYPES = List.of(
            FeedInfo.class, Agency.class, Level.class, Calendar.class, CalendarDate.class, Stop.class, Route.class,
            Trip.class, StopTime.class, Shape.class, Frequency.class, Transfer.class, Pathway.class,
            FareAttribute.class, FareRule.class);

    // tables loaded by the generic insert, after stops
    private static final List<Class<?>> AFTER_STOPS = TYPES.subList(TYPES.indexOf(Route.class), TYPES.size());

    private static final Set<String> DATE_COLUMNS = Set.of(
            "feed_start_date", "feed_end_date", "start_date", "end_date", "date");

    private static final Set<String> TIME_COLUMNS = Set.of(
            "arrival_time", "departure_time", "start_pickup_drop_off_window", "end_pickup_drop_off_window", "start_time",
            "end_time");

    /**
     * Returns the table name of the specified binding class.
     *
     * @param type the binding class.
     * @return the table name.
     */
    public static String table(final Class<?> type) {
        return type.getSimpleName().replaceAll("([a-z0-9])([A-Z])", "$1_$2").toLowerCase();
    }

    /**
     * Parses the specified GTFS time into seconds since "noon minus 12h".
     *
     * @param time the time in {@code H:MM:SS} or {@code HH:MM:SS}; may be past {@code 24:00:00}.
     * @return the seconds; {@code null} if {@code time} is {@code null} or blank.
     */
    public static Integer seconds(final String time) {
        if (time == null || time.isBlank()) {
            return null;
        }
        final String[] parts = time.strip().split(":");
        if (parts.length != 3) {
            throw new IllegalArgumentException("invalid time: " + time);
        }
        return Integer.parseInt(parts[0]) * 3600 + Integer.parseInt(parts[1]) * 60 + Integer.parseInt(parts[2]);
    }

    /**
     * Parses the specified GTFS date.
     *
     * @param date the date in {@code YYYYMMDD}.
     * @return the date; {@code null} if {@code date} is {@code null} or blank.
     */
    public static java.sql.Date date(final String date) {
        if (date == null || date.isBlank()) {
            return null;
        }
        return java.sql.Date.valueOf(LocalDate.parse(date.strip(), DateTimeFormatter.BASIC_ISO_DATE));
    }

    /**
     * Inserts a new row into the {@code feed} table.
     *
     * @param connection a connection.
     * @param sourceUrl  a value for the {@code source_url} column; may be {@code null}.
     * @return the generated {@code feed_id}.
     * @throws SQLException if a database error occurs.
     */
    public static long insertFeed(final Connection connection, final String sourceUrl) throws SQLException {
        try (PreparedStatement statement = connection.prepareStatement(
                "insert into feed (source_url) values (?)", new String[] {"feed_id"})) {
            statement.setString(1, sourceUrl);
            statement.executeUpdate();
            try (ResultSet keys = statement.getGeneratedKeys()) {
                if (!keys.next()) {
                    throw new SQLException("no generated key");
                }
                return keys.getLong(1);
            }
        }
    }

    /**
     * Loads the files of the specified zip, which have tables in the schema, into the specified feed.
     *
     * @param connection a connection.
     * @param feedId     the feed.
     * @param zip        the zip.
     * @throws IOException  if an I/O error occurs.
     * @throws SQLException if a database error occurs.
     */
    public static void load(final Connection connection, final long feedId, final ZipFile zip)
            throws IOException, SQLException {
        final List<Calendar> calendars = read(zip, Calendar.class);
        final List<CalendarDate> calendarDates = read(zip, CalendarDate.class);
        final Set<String> serviceIds = new LinkedHashSet<>();
        calendars.forEach(c -> serviceIds.add(c.getServiceId()));
        calendarDates.forEach(d -> serviceIds.add(d.getServiceId()));
        insert(connection, feedId, FeedInfo.class, read(zip, FeedInfo.class));
        insert(connection, feedId, Agency.class, read(zip, Agency.class));
        insert(connection, feedId, Level.class, read(zip, Level.class));
        try (PreparedStatement statement = connection.prepareStatement(
                "insert into service (feed_id, service_id) values (?, ?)")) {
            for (final String serviceId : serviceIds) {
                statement.setLong(1, feedId);
                statement.setString(2, serviceId);
                statement.executeUpdate();
            }
        }
        insert(connection, feedId, Calendar.class, calendars);
        insert(connection, feedId, CalendarDate.class, calendarDates);
        // parent stations may appear after their children; insert without, then update
        final List<Stop> stops = read(zip, Stop.class);
        final List<String> parents = new ArrayList<>(stops.size());
        for (final Stop stop : stops) {
            parents.add(stop.getParentStation());
            stop.setParentStation(null);
        }
        insert(connection, feedId, Stop.class, stops);
        try (PreparedStatement statement = connection.prepareStatement(
                "update stop set parent_station = ? where feed_id = ? and stop_id = ?")) {
            for (int i = 0; i < stops.size(); i++) {
                if (parents.get(i) == null) {
                    continue;
                }
                statement.setString(1, parents.get(i));
                statement.setLong(2, feedId);
                statement.setString(3, stops.get(i).getStopId());
                statement.executeUpdate();
            }
        }
        for (final Class<?> type : AFTER_STOPS) {
            insertAll(connection, feedId, zip, type);
        }
    }

    /**
     * Counts the rows of the specified feed in the specified table.
     *
     * @param connection a connection.
     * @param feedId     the feed.
     * @param table      the table.
     * @return the number of rows.
     * @throws SQLException if a database error occurs.
     */
    public static long count(final Connection connection, final long feedId, final String table)
            throws SQLException {
        try (PreparedStatement statement = connection.prepareStatement(
                "select count(*) from " + table + " where feed_id = ?")) {
            statement.setLong(1, feedId);
            try (ResultSet results = statement.executeQuery()) {
                results.next();
                return results.getLong(1);
            }
        }
    }

    /**
     * Reads all rows of the specified file.
     *
     * @param zip  the zip.
     * @param type the binding class of the file.
     * @param <T>  binding type parameter
     * @return a list of rows; empty if the file is absent.
     * @throws IOException if an I/O error occurs.
     */
    public static <T> List<T> read(final ZipFile zip, final Class<T> type) throws IOException {
        if (!GtfsZip.contains(zip, type)) {
            return Collections.emptyList();
        }
        try (Stream<T> stream = GtfsZip.read(zip, type)) {
            return stream.toList();
        }
    }

    private static <T> void insertAll(final Connection connection, final long feedId, final ZipFile zip,
                                      final Class<T> type)
            throws IOException, SQLException {
        insert(connection, feedId, type, read(zip, type));
    }

    @SuppressWarnings("unchecked")
    private static List<String> columns(final Class<?> type) {
        try {
            return (List<String>) type.getField("COLUMN_NAMES").get(null);
        } catch (final ReflectiveOperationException roe) {
            throw new IllegalArgumentException(type.toString(), roe);
        }
    }

    private static String getter(final String column) {
        final StringBuilder builder = new StringBuilder("get");
        for (final String part : column.split("_")) {
            builder.append(Character.toUpperCase(part.charAt(0))).append(part, 1, part.length());
        }
        return builder.toString();
    }

    private static <T> void insert(final Connection connection, final long feedId, final Class<T> type,
                                   final List<? extends T> rows)
            throws SQLException {
        final List<String> columns = columns(type);
        final String sql = "insert into " + table(type) + " (feed_id, " + String.join(", ", columns) + ") values (?"
                           + ", ?".repeat(columns.size()) + ")";
        try (PreparedStatement statement = connection.prepareStatement(sql)) {
            for (final T row : rows) {
                statement.setLong(1, feedId);
                for (int i = 0; i < columns.size(); i++) {
                    final String column = columns.get(i);
                    final Method getter;
                    final Object value;
                    try {
                        getter = type.getMethod(getter(column));
                        value = getter.invoke(row);
                    } catch (final ReflectiveOperationException roe) {
                        throw new IllegalStateException(column, roe);
                    }
                    set(statement, i + 2, column, getter.getReturnType(), value);
                }
                statement.executeUpdate();
            }
        }
    }

    private static void set(final PreparedStatement statement, final int index, final String column,
                            final Class<?> type, final Object value)
            throws SQLException {
        final Object converted;
        final int sqlType;
        if (DATE_COLUMNS.contains(column)) {
            converted = date((String) value);
            sqlType = Types.DATE;
        } else if (TIME_COLUMNS.contains(column)) {
            converted = seconds((String) value);
            sqlType = Types.INTEGER;
        } else if (type == Integer.class) {
            converted = value;
            sqlType = Types.INTEGER;
        } else if (type == Double.class) {
            converted = value;
            sqlType = Types.DOUBLE;
        } else if (type == BigDecimal.class) {
            converted = value;
            sqlType = Types.NUMERIC;
        } else if (type == String.class) {
            converted = value == null || ((String) value).isEmpty() ? null : value;
            sqlType = Types.VARCHAR;
        } else {
            throw new IllegalArgumentException("unsupported type: " + type + " of " + column);
        }
        if (converted == null) {
            statement.setNull(index, sqlType);
        } else {
            statement.setObject(index, converted, sqlType);
        }
    }

    /**
     * Returns the names of all schema tables, in an order satisfying the foreign keys.
     *
     * @return a list of table names.
     */
    public static List<String> tables() {
        return Stream.concat(Stream.of("feed", "service"), TYPES.stream().map(FeedLoader::table))
                .collect(Collectors.toList());
    }

    private FeedLoader() {
        throw new AssertionError("instantiation is not allowed");
    }
}
