package io.github.jinahya.gtfs.schedule.binding.csv;

import org.junit.jupiter.api.Test;

import java.io.IOException;
import java.io.StringReader;
import java.io.StringWriter;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

class GtfsCsvReaderTest {

    private static List<List<String>> records(final String csv) throws IOException {
        try (var reader = new GtfsCsvReader(new StringReader(csv))) {
            final List<List<String>> records = new ArrayList<>();
            records.add(reader.getHeader());
            for (List<String> r; (r = reader.readRecord()) != null; ) {
                records.add(r);
            }
            return records;
        }
    }

    @Test
    void bomAndLineEndings() throws IOException {
        assertEquals(List.of(List.of("a", "b"), List.of("1", "2"), List.of("3", "4"), List.of("5", "6")),
                     records("﻿a,b\r\n1,2\n3,4\r5,6"));
    }

    @Test
    void headerNamesAreStripped() throws IOException {
        assertEquals(List.of("stop_id", "stop_name"), records(" stop_id , stop_name\n").getFirst());
    }

    @Test
    void quoted() throws IOException {
        assertEquals(List.of("a,b", "say \"hi\"", "line\nbreak", ""),
                     records("h1,h2,h3,h4\n\"a,b\",\"say \"\"hi\"\"\",\"line\nbreak\",\"\"\n").get(1));
    }

    @Test
    void quoteInsideUnquotedFieldIsLiteral() throws IOException {
        assertEquals(List.of("12\" pipe"), records("h\n12\" pipe\n").get(1));
    }

    @Test
    void emptyFieldsAndBlankLines() throws IOException {
        assertEquals(List.of(List.of("a", "b", "c"), List.of("", "", ""), List.of("1", "", "3")),
                     records("a,b,c\n\n,,\n\n1,,3\n\n"));
    }

    @Test
    void unclosedQuote() {
        assertThrows(IOException.class, () -> records("h\n\"abc\n"));
    }

    @Test
    void noHeader() {
        assertThrows(IOException.class, () -> records(""));
    }

    @Test
    void writerRoundTrip() throws IOException {
        final List<String> header = List.of("a", "b", "c");
        final List<String> values = Arrays.asList("x,y", "say \"hi\"", null);
        final StringWriter sw = new StringWriter();
        try (var writer = new GtfsCsvWriter(sw, header)) {
            writer.writeRecord(values);
        }
        assertEquals("a,b,c\r\n\"x,y\",\"say \"\"hi\"\"\",\r\n", sw.toString());
        assertEquals(List.of(header, List.of("x,y", "say \"hi\"", "")), records(sw.toString()));
    }

    @Test
    void writerRejectsLineBreaksAndTabs() throws IOException {
        try (var writer = new GtfsCsvWriter(new StringWriter(), List.of("a"))) {
            assertThrows(IllegalArgumentException.class, () -> writer.writeRecord(List.of("x\ny")));
            assertThrows(IllegalArgumentException.class, () -> writer.writeRecord(List.of("x\ty")));
            assertThrows(IllegalArgumentException.class, () -> writer.writeRecord(List.of("1", "2")));
        }
    }
}
