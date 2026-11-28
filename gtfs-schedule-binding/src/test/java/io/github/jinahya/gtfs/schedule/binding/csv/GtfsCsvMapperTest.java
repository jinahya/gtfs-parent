package io.github.jinahya.gtfs.schedule.binding.csv;

import io.github.jinahya.gtfs.schedule.binding.Agency;
import io.github.jinahya.gtfs.schedule.binding.FareProduct;
import io.github.jinahya.gtfs.schedule.binding.GtfsFiles;
import io.github.jinahya.gtfs.schedule.binding.Stop;
import io.github.jinahya.gtfs.schedule.binding.StopTime;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.io.TempDir;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.MethodSource;

import java.io.IOException;
import java.io.OutputStream;
import java.io.StringReader;
import java.io.StringWriter;
import java.math.BigDecimal;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.Collection;
import java.util.List;
import java.util.stream.Stream;
import java.util.zip.ZipFile;
import java.util.zip.ZipOutputStream;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

class GtfsCsvMapperTest {

    static Collection<Class<?>> types() {
        return GtfsFiles.TYPES.values();
    }

    @MethodSource("types")
    @ParameterizedTest
    void mapperExistsForEveryBindingClass(final Class<?> type) {
        final GtfsCsvMapper<?> mapper = GtfsCsvMapper.of(type);
        assertEquals(type, GtfsFiles.typeOf(mapper.getFileName()).orElseThrow());
    }

    @Test
    void notABindingClass() {
        assertThrows(IllegalArgumentException.class, () -> GtfsCsvMapper.of(String.class));
    }

    @Test
    void readLeniently() throws IOException {
        // columns out of order, an unknown column, a missing column, spaces, and an empty value
        final String csv = """
                stop_name,unknown_column,stop_id , stop_lat ,stop_lon,location_type
                Main St,whatever,S1, 37.5665 ,126.978,
                "City Hall, North",,S2,37.5,127.0,1
                """;
        final List<Stop> stops;
        try (Stream<Stop> stream = GtfsCsvMapper.of(Stop.class).read(new StringReader(csv))) {
            stops = stream.toList();
        }
        assertEquals(2, stops.size());
        final Stop s1 = stops.getFirst();
        assertEquals("S1", s1.getStopId());
        assertEquals("Main St", s1.getStopName());
        assertEquals(37.5665d, s1.getStopLat());
        assertEquals(126.978d, s1.getStopLon());
        assertNull(s1.getLocationType());
        assertNull(s1.getStopCode()); // missing column
        assertEquals("City Hall, North", stops.get(1).getStopName());
        assertEquals(1, stops.get(1).getLocationType());
    }

    @Test
    void invalidValueReportsRecord() {
        final String csv = "stop_id,stop_lat\nS1,1.0\nS2,north\n";
        final IllegalArgumentException iae = assertThrows(IllegalArgumentException.class, () -> {
            try (Stream<Stop> stream = GtfsCsvMapper.of(Stop.class).read(new StringReader(csv))) {
                stream.toList();
            }
        });
        assertTrue(iae.getMessage().contains("stops.txt, record 3"), iae.getMessage());
        assertTrue(iae.getMessage().contains("stop_lat"), iae.getMessage());
    }

    @Test
    void writeStrictly() throws IOException {
        final Stop stop = new Stop();
        stop.setStopId("S1");
        stop.setStopName("City Hall, North");
        stop.setStopLat(0.00001d);
        stop.setLocationType(0);
        final StringWriter writer = new StringWriter();
        GtfsCsvMapper.of(Stop.class).write(writer, List.of(stop));
        final String[] lines = writer.toString().split("\r\n");
        assertEquals(String.join(",", Stop.COLUMN_NAMES), lines[0]);
        // all columns, in spec order; plain notation; quoted only when needed
        assertEquals("S1,,\"City Hall, North\",,,0.00001,,,,0,,,,,,", lines[1]);
    }

    @Test
    void currencyAmountKeepsScale() throws IOException {
        final FareProduct product = new FareProduct();
        product.setFareProductId("P1");
        product.setAmount(new BigDecimal("1500.00"));
        product.setCurrency("KRW");
        final StringWriter writer = new StringWriter();
        GtfsCsvMapper.of(FareProduct.class).write(writer, List.of(product));
        assertTrue(writer.toString().contains(",1500.00,KRW"), writer.toString());
    }

    @Test
    void zipRoundTrip(@TempDir final Path dir) throws IOException {
        final Agency agency = new Agency();
        agency.setAgencyId("A");
        agency.setAgencyName("Agency \"A\"");
        agency.setAgencyUrl("https://example.com");
        agency.setAgencyTimezone("Asia/Seoul");
        final StopTime stopTime = new StopTime();
        stopTime.setTripId("T1");
        stopTime.setArrivalTime("25:35:00"); // past midnight
        stopTime.setDepartureTime("25:36:00");
        stopTime.setStopId("S1");
        stopTime.setStopSequence(1);
        stopTime.setShapeDistTraveled(1234.5d);

        final Path path = dir.resolve("feed.zip");
        try (OutputStream os = Files.newOutputStream(path);
             ZipOutputStream zos = new ZipOutputStream(os)) {
            GtfsZip.write(zos, Agency.class, List.of(agency));
            GtfsZip.write(zos, StopTime.class, Stream.of(stopTime));
        }

        try (ZipFile zip = new ZipFile(path.toFile())) {
            assertTrue(GtfsZip.contains(zip, Agency.class));
            assertFalse(GtfsZip.contains(zip, Stop.class));
            try (Stream<Agency> s = GtfsZip.read(zip, Agency.class)) {
                assertEquals(List.of(agency), s.toList());
            }
            try (Stream<StopTime> s = GtfsZip.read(zip, StopTime.class)) {
                assertEquals(List.of(stopTime), s.toList());
            }
            try (Stream<Stop> s = GtfsZip.read(zip, Stop.class)) {
                assertEquals(0L, s.count());
            }
        }
    }
}
