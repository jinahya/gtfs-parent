package io.github.jinahya.gtfs.schedule.binding.csv;

import java.io.Closeable;
import java.io.IOException;
import java.io.PushbackReader;
import java.io.Reader;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Objects;

/**
 * A lenient reader for GTFS dataset files.
 * <p>
 * This reader accepts what the specification requires, and tolerates some common deviations.
 * <ul>
 *   <li>A leading byte order mark ({@code U+FEFF}) is skipped.</li>
 *   <li>Lines may end with {@code CRLF}, {@code LF}, or a lone {@code CR}.</li>
 *   <li>A field enclosed in double quotes may contain commas, line breaks, and doubled ({@code ""}) quotes.</li>
 *   <li>A double quote in the middle of an unquoted field is taken literally.</li>
 *   <li>Blank lines are skipped.</li>
 *   <li>Leading and trailing spaces of header names are removed.</li>
 * </ul>
 *
 * @see <a href="https://gtfs.org/documentation/schedule/reference/#file-requirements">File Requirements</a>
 */
public final class GtfsCsvReader implements Closeable {

    private static final int BOM = '﻿';

    /**
     * Creates a new instance on top of specified reader and reads the header record.
     *
     * @param reader the reader from which records are read; should decode {@code UTF-8}.
     * @throws IOException if an I/O error occurs, or the header record is missing.
     */
    public GtfsCsvReader(final Reader reader) throws IOException {
        super();
        this.reader = new PushbackReader(Objects.requireNonNull(reader, "reader is null"), 1);
        final int c = this.reader.read();
        if (c != -1 && c != BOM) {
            this.reader.unread(c);
        }
        final List<String> record = readRecord();
        if (record == null) {
            throw new IOException("no header record");
        }
        header = record.stream().map(String::strip).toList();
    }

    @Override
    public void close() throws IOException {
        reader.close();
    }

    /**
     * Returns the header record; the column names.
     *
     * @return an unmodifiable list of column names.
     */
    public List<String> getHeader() {
        return header;
    }

    /**
     * Reads the next non-blank record.
     *
     * @return an unmodifiable list of field values; {@code null} if no more records.
     * @throws IOException if an I/O error occurs, or a quoted field is not closed.
     */
    public List<String> readRecord() throws IOException {
        while (true) {
            final List<String> record = readLine();
            if (record == null) {
                return null;
            }
            if (record.size() == 1 && record.getFirst().isBlank()) {
                continue; // blank line
            }
            return Collections.unmodifiableList(record);
        }
    }

    private List<String> readLine() throws IOException {
        int c = reader.read();
        if (c == -1) {
            return null;
        }
        final List<String> record = new ArrayList<>();
        final StringBuilder field = new StringBuilder();
        boolean quoted = false;   // inside a quoted field
        boolean wasQuoted = false; // the current field started with a quote
        while (true) {
            if (quoted) {
                if (c == -1) {
                    throw new IOException("unclosed quoted field: " + field);
                }
                if (c == '"') {
                    final int n = reader.read();
                    if (n == '"') {
                        field.append('"');
                    } else {
                        quoted = false;
                        if (n != -1) {
                            reader.unread(n);
                        }
                    }
                } else {
                    field.append((char) c);
                }
            } else {
                if (c == -1 || c == '\n' || c == '\r') {
                    if (c == '\r') {
                        final int n = reader.read();
                        if (n != '\n' && n != -1) {
                            reader.unread(n);
                        }
                    }
                    record.add(field.toString());
                    return record;
                }
                if (c == ',') {
                    record.add(field.toString());
                    field.setLength(0);
                    wasQuoted = false;
                } else if (c == '"' && field.isEmpty() && !wasQuoted) {
                    quoted = true;
                    wasQuoted = true;
                } else {
                    field.append((char) c);
                }
            }
            c = reader.read();
        }
    }

    private final PushbackReader reader;

    private final List<String> header;
}
