package io.github.jinahya.gtfs.schedule.binding.csv;

import java.io.Closeable;
import java.io.Flushable;
import java.io.IOException;
import java.io.Writer;
import java.util.List;
import java.util.Objects;

/**
 * A strict writer for GTFS dataset files.
 * <ul>
 *   <li>Records are separated by {@code CRLF}.</li>
 *   <li>No byte order mark is written.</li>
 *   <li>A value is enclosed in double quotes only when it contains a comma or a double quote; double quotes are
 *   doubled.</li>
 *   <li>A value containing a tab, a carriage return, or a line feed is rejected.</li>
 *   <li>A {@code null} value is written as an empty field.</li>
 * </ul>
 *
 * @see <a href="https://gtfs.org/documentation/schedule/reference/#file-requirements">File Requirements</a>
 */
public final class GtfsCsvWriter implements Closeable, Flushable {

    private static final String LINE_SEPARATOR = "\r\n";

    /**
     * Creates a new instance on top of specified writer, and writes the header record.
     *
     * @param writer the writer to which records are written; should encode {@code UTF-8}.
     * @param header the column names.
     * @throws IOException if an I/O error occurs.
     */
    public GtfsCsvWriter(final Writer writer, final List<String> header) throws IOException {
        super();
        this.writer = Objects.requireNonNull(writer, "writer is null");
        Objects.requireNonNull(header, "header is null");
        if (header.isEmpty()) {
            throw new IllegalArgumentException("empty header");
        }
        size = header.size();
        writeRecord(header);
    }

    @Override
    public void flush() throws IOException {
        writer.flush();
    }

    @Override
    public void close() throws IOException {
        writer.close();
    }

    /**
     * Writes specified record.
     *
     * @param values the field values; must be as many as the header.
     * @throws IOException if an I/O error occurs.
     */
    public void writeRecord(final List<String> values) throws IOException {
        Objects.requireNonNull(values, "values is null");
        if (values.size() != size) {
            throw new IllegalArgumentException(
                    "values.size(" + values.size() + ") != header.size(" + size + ")");
        }
        for (int i = 0; i < size; i++) {
            if (i > 0) {
                writer.write(',');
            }
            writeValue(values.get(i));
        }
        writer.write(LINE_SEPARATOR);
    }

    private void writeValue(final String value) throws IOException {
        if (value == null || value.isEmpty()) {
            return;
        }
        if (value.indexOf('\t') >= 0 || value.indexOf('\r') >= 0 || value.indexOf('\n') >= 0) {
            throw new IllegalArgumentException("value contains a tab, a carriage return, or a line feed: " + value);
        }
        if (value.indexOf(',') >= 0 || value.indexOf('"') >= 0) {
            writer.write('"');
            writer.write(value.replace("\"", "\"\""));
            writer.write('"');
            return;
        }
        writer.write(value);
    }

    private final Writer writer;

    private final int size;
}
