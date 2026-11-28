package io.github.jinahya.gtfs.schedule.binding.csv;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.OutputStreamWriter;
import java.io.UncheckedIOException;
import java.io.Writer;
import java.nio.charset.StandardCharsets;
import java.util.Objects;
import java.util.stream.Stream;
import java.util.zip.ZipEntry;
import java.util.zip.ZipFile;
import java.util.zip.ZipOutputStream;

/**
 * Reads and writes dataset files in a GTFS Schedule dataset; a ZIP archive whose files are at its root.
 *
 * @see <a href="https://gtfs.org/documentation/schedule/reference/#dataset-publishing-general-practices">Dataset
 * Publishing &amp; General Practices</a>
 */
public final class GtfsZip {

    /**
     * Checks whether specified archive contains the dataset file of specified binding class at its root.
     *
     * @param zip  the archive.
     * @param type the binding class.
     * @return {@code true} if the file exists; {@code false} otherwise.
     */
    public static boolean contains(final ZipFile zip, final Class<?> type) {
        Objects.requireNonNull(zip, "zip is null");
        return zip.getEntry(GtfsCsvMapper.of(type).getFileName()) != null;
    }

    /**
     * Returns a lazily populated stream of instances read from the dataset file, of specified binding class, at the
     * root of specified archive. The stream should be closed.
     *
     * @param zip  the archive.
     * @param type the binding class.
     * @param <T>  binding type
     * @return a stream of instances; empty if the archive does not contain the file.
     * @throws IOException if an I/O error occurs.
     */
    public static <T> Stream<T> read(final ZipFile zip, final Class<T> type) throws IOException {
        Objects.requireNonNull(zip, "zip is null");
        final GtfsCsvMapper<T> mapper = GtfsCsvMapper.of(type);
        final ZipEntry entry = zip.getEntry(mapper.getFileName());
        if (entry == null || entry.isDirectory()) {
            return Stream.empty();
        }
        return mapper.read(new BufferedReader(new InputStreamReader(zip.getInputStream(entry),
                                                                    StandardCharsets.UTF_8)));
    }

    /**
     * Writes specified instances, as the dataset file of specified binding class, to the root of specified archive.
     * The {@code zos} is not closed.
     *
     * @param zos       the archive.
     * @param type      the binding class.
     * @param instances the instances to write.
     * @param <T>       binding type
     * @throws IOException if an I/O error occurs.
     */
    public static <T> void write(final ZipOutputStream zos, final Class<T> type, final Iterable<? extends T> instances)
            throws IOException {
        Objects.requireNonNull(zos, "zos is null");
        final GtfsCsvMapper<T> mapper = GtfsCsvMapper.of(type);
        zos.putNextEntry(new ZipEntry(mapper.getFileName()));
        final Writer writer = new OutputStreamWriter(zos, StandardCharsets.UTF_8); // not closed; it would close zos
        mapper.write(writer, instances);
        zos.closeEntry();
    }

    /**
     * Writes specified stream of instances, as the dataset file of specified binding class, to the root of specified
     * archive. The {@code zos} is not closed.
     *
     * @param zos       the archive.
     * @param type      the binding class.
     * @param instances the stream of instances to write.
     * @param <T>       binding type
     * @throws IOException if an I/O error occurs.
     */
    public static <T> void write(final ZipOutputStream zos, final Class<T> type, final Stream<? extends T> instances)
            throws IOException {
        Objects.requireNonNull(instances, "instances is null");
        try {
            final Stream<T> stream = instances.map(t -> t);
            write(zos, type, (Iterable<T>) stream::iterator);
        } catch (final UncheckedIOException uioe) {
            throw uioe.getCause();
        }
    }

    private GtfsZip() {
        throw new AssertionError("instantiation is not allowed");
    }
}
