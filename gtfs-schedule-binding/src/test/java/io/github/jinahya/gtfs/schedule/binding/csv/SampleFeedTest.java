package io.github.jinahya.gtfs.schedule.binding.csv;

import io.github.jinahya.gtfs.schedule.binding.Agency;
import io.github.jinahya.gtfs.schedule.binding.FareAttribute;
import io.github.jinahya.gtfs.schedule.binding.Frequency;
import io.github.jinahya.gtfs.schedule.binding.GtfsFiles;
import io.github.jinahya.gtfs.schedule.binding.Stop;
import io.github.jinahya.gtfs.schedule.binding.StopTime;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.io.TempDir;

import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.net.URISyntaxException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.stream.Stream;
import java.util.zip.ZipFile;
import java.util.zip.ZipOutputStream;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertTrue;

/**
 * Tests with the official sample feed of the specification.
 *
 * @see <a href="https://gtfs.org/schedule/example-feed">Example GTFS Feed</a>
 */
class SampleFeedTest {

    private static final String RESOURCE = "/google/transit/sample-feed-1.zip";

    private static Path feed;

    @BeforeAll
    static void locate() throws URISyntaxException {
        feed = Path.of(Objects.requireNonNull(SampleFeedTest.class.getResource(RESOURCE), RESOURCE).toURI());
    }

    private static <T> List<T> read(final ZipFile zip, final Class<T> type) throws IOException {
        try (Stream<T> stream = GtfsZip.read(zip, type)) {
            return stream.toList();
        }
    }

    private static Map<Class<?>, List<?>> readAll(final Path path) throws IOException {
        final Map<Class<?>, List<?>> files = new LinkedHashMap<>();
        try (ZipFile zip = new ZipFile(path.toFile())) {
            for (final Class<?> type : GtfsFiles.TYPES.values()) {
                if (GtfsZip.contains(zip, type)) {
                    files.put(type, read(zip, type));
                }
            }
        }
        return files;
    }

    @Test
    void recordCounts() throws IOException {
        final Map<String, Integer> counts = new LinkedHashMap<>();
        readAll(feed).forEach((t, l) -> counts.put(GtfsCsvMapper.of(t).getFileName(), l.size()));
        assertEquals(Map.ofEntries(
                Map.entry("agency.txt", 1),
                Map.entry("stops.txt", 9),
                Map.entry("routes.txt", 5),
                Map.entry("trips.txt", 11),
                Map.entry("stop_times.txt", 28),
                Map.entry("calendar.txt", 2),
                Map.entry("calendar_dates.txt", 1),
                Map.entry("fare_attributes.txt", 2),
                Map.entry("fare_rules.txt", 4),
                Map.entry("shapes.txt", 0), // a header without records
                Map.entry("frequencies.txt", 11)
        ), counts);
    }

    @Test
    void values() throws IOException {
        try (ZipFile zip = new ZipFile(feed.toFile())) {
            final Agency agency = read(zip, Agency.class).getFirst();
            assertEquals("DTA", agency.getAgencyId());
            assertEquals("Demo Transit Authority", agency.getAgencyName());
            assertEquals("America/Los_Angeles", agency.getAgencyTimezone());
            assertNull(agency.getAgencyLang()); // absent column

            final Stop stop = read(zip, Stop.class).getFirst();
            assertEquals("FUR_CREEK_RES", stop.getStopId());
            assertEquals(36.425288d, stop.getStopLat());
            assertEquals(-117.133162d, stop.getStopLon());
            assertNull(stop.getZoneId()); // empty value

            final StopTime stopTime = read(zip, StopTime.class).getFirst();
            assertEquals("6:00:00", stopTime.getArrivalTime()); // H:MM:SS, kept as is
            assertEquals(1, stopTime.getStopSequence());

            final FareAttribute fare = read(zip, FareAttribute.class).getFirst();
            assertEquals(1.25d, fare.getPrice());
            assertEquals("USD", fare.getCurrencyType());
            assertNull(fare.getTransferDuration());

            final Frequency frequency = read(zip, Frequency.class).getFirst();
            assertEquals(1800, frequency.getHeadwaySecs());
        }
    }

    @Test
    void roundTrip(@TempDir final Path dir) throws IOException {
        final Map<Class<?>, List<?>> expected = readAll(feed);
        final Path copy = dir.resolve("copy.zip");
        try (OutputStream os = Files.newOutputStream(copy);
             ZipOutputStream zos = new ZipOutputStream(os)) {
            for (final Map.Entry<Class<?>, List<?>> e : expected.entrySet()) {
                write(zos, e.getKey(), e.getValue());
            }
        }
        assertEquals(expected, readAll(copy));
    }

    @SuppressWarnings("unchecked")
    private static <T> void write(final ZipOutputStream zos, final Class<T> type, final List<?> instances)
            throws IOException {
        GtfsZip.write(zos, type, (List<T>) instances);
    }

    @Test
    void writtenFilesAreStrict(@TempDir final Path dir) throws IOException {
        final Path copy = dir.resolve("copy.zip");
        try (OutputStream os = Files.newOutputStream(copy);
             ZipOutputStream zos = new ZipOutputStream(os);
             ZipFile zip = new ZipFile(feed.toFile())) {
            GtfsZip.write(zos, Stop.class, read(zip, Stop.class));
        }
        try (ZipFile zip = new ZipFile(copy.toFile());
             InputStream is = zip.getInputStream(zip.getEntry(Stop.FILE_NAME))) {
            final byte[] bytes = is.readAllBytes();
            assertFalse(bytes.length >= 3 && bytes[0] == (byte) 0xEF, "no BOM");
            final String content = new String(bytes, java.nio.charset.StandardCharsets.UTF_8);
            assertTrue(content.endsWith("\r\n"));
            assertFalse(content.replace("\r\n", "").contains("\n"), "only CRLF line endings");
            assertTrue(content.startsWith(String.join(",", Stop.COLUMN_NAMES) + "\r\n"));
        }
    }
}
