package io.github.jinahya.gtfs.schedule.binding.csv;

import io.github.jinahya.gtfs.schedule.binding.GtfsFiles;
import org.junit.jupiter.api.io.TempDir;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;

import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.io.UncheckedIOException;
import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.StandardCopyOption;
import java.time.Duration;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;
import java.util.Properties;
import java.util.stream.Stream;
import java.util.zip.ZipEntry;
import java.util.zip.ZipFile;
import java.util.zip.ZipOutputStream;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

/**
 * Reads, writes, and re-reads real-world feeds listed in {@code real-feeds.properties}.
 * <p>
 * Run with {@code mvn verify -Preal-feeds}. Feeds are downloaded once into the {@code realFeedsDirectory}, and reused
 * until {@code mvn clean}.
 */
class RealFeedsIT {

    private static final String FEEDS = "/real-feeds.properties";

    static Stream<Arguments> feeds() throws IOException {
        final Properties properties = new Properties();
        try (InputStream is = Objects.requireNonNull(RealFeedsIT.class.getResourceAsStream(FEEDS), FEEDS)) {
            properties.load(is);
        }
        return properties.stringPropertyNames().stream().sorted()
                .map(n -> Arguments.of(n, URI.create(properties.getProperty(n).strip())));
    }

    private static Path download(final String name, final URI uri) throws IOException, InterruptedException {
        final Path directory = Path.of(System.getProperty("realFeedsDirectory", "target/real-feeds"));
        Files.createDirectories(directory);
        final Path path = directory.resolve(name + ".zip");
        if (Files.isRegularFile(path) && Files.size(path) > 0L) {
            return path;
        }
        final Path temp = Files.createTempFile(directory, name, ".part");
        try (HttpClient client = HttpClient.newBuilder()
                .followRedirects(HttpClient.Redirect.NORMAL)
                .connectTimeout(Duration.ofSeconds(30))
                .build()) {
            final HttpRequest request = HttpRequest.newBuilder(uri)
                    .header("User-Agent", "gtfs-schedule-binding-tests")
                    .timeout(Duration.ofMinutes(5))
                    .build();
            final HttpResponse<Path> response = client.send(
                    request, HttpResponse.BodyHandlers.ofFile(temp));
            assertEquals(200, response.statusCode(), () -> "status of " + uri);
        }
        return Files.move(temp, path, StandardCopyOption.REPLACE_EXISTING);
    }

    @MethodSource("feeds")
    @ParameterizedTest(name = "{0}")
    void readWriteRead(final String name, final URI uri, @TempDir final Path dir) throws Exception {
        final Path feed = download(name, uri);
        final Path copy = dir.resolve(name + "-copy.zip");
        final List<String> report = new ArrayList<>();
        final List<String> unknown = new ArrayList<>();
        try (ZipFile zip = new ZipFile(feed.toFile())) {
            for (final ZipEntry entry : Collections.list(zip.entries())) {
                if (!entry.isDirectory() && GtfsFiles.typeOf(entry.getName()).isEmpty()) {
                    unknown.add(entry.getName());
                }
            }
            // write every known file to a copy
            try (OutputStream os = Files.newOutputStream(copy);
                 ZipOutputStream zos = new ZipOutputStream(os)) {
                for (final Class<?> type : GtfsFiles.TYPES.values()) {
                    if (GtfsZip.contains(zip, type)) {
                        copy(zip, zos, type);
                    }
                }
            }
            // compare the original and the copy, record by record
            try (ZipFile written = new ZipFile(copy.toFile())) {
                for (final Class<?> type : GtfsFiles.TYPES.values()) {
                    if (!GtfsZip.contains(zip, type)) {
                        continue;
                    }
                    final long started = System.nanoTime();
                    final long count = compare(zip, written, type);
                    report.add(String.format("  %-28s %,12d records %,8d ms",
                                             GtfsCsvMapper.of(type).getFileName(), count,
                                             Duration.ofNanos(System.nanoTime() - started).toMillis()));
                }
            }
        }
        System.out.printf("%s (%,d bytes)%n%s%n  unknown files: %s%n",
                          name, Files.size(feed), String.join(System.lineSeparator(), report), unknown);
        assertFalse(report.isEmpty(), "no dataset files in " + name);
    }

    private static <T> void copy(final ZipFile zip, final ZipOutputStream zos, final Class<T> type)
            throws IOException {
        try (Stream<T> stream = GtfsZip.read(zip, type)) {
            GtfsZip.write(zos, type, stream);
        }
    }

    private static <T> long compare(final ZipFile expected, final ZipFile actual, final Class<T> type)
            throws IOException {
        long count = 0L;
        try (Stream<T> e = GtfsZip.read(expected, type);
             Stream<T> a = GtfsZip.read(actual, type)) {
            final Iterator<T> ei = e.iterator();
            final Iterator<T> ai = a.iterator();
            while (ei.hasNext()) {
                assertTrue(ai.hasNext(), "fewer records in the copy");
                final long n = ++count;
                assertEquals(ei.next(), ai.next(), () -> type.getSimpleName() + " record " + n);
            }
            assertFalse(ai.hasNext(), "more records in the copy");
        } catch (final UncheckedIOException uioe) {
            throw uioe.getCause();
        }
        return count;
    }
}
