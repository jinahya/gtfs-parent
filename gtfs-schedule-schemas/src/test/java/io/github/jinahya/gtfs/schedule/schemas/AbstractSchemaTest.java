package io.github.jinahya.gtfs.schedule.schemas;

import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.TestInstance;

import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.nio.file.Files;
import java.nio.file.StandardCopyOption;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.Objects;
import java.util.zip.ZipFile;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

/**
 * Tests shared by all schema modules.
 * <p>
 * A subclass provides connections to a database and the class path resource of its schema. The schema is created
 * once; each test works in its own feed, so tests don't interfere with each other.
 */
@TestInstance(TestInstance.Lifecycle.PER_CLASS)
public abstract class AbstractSchemaTest {

    /**
     * The class path resource of the official sample feed.
     */
    public static final String SAMPLE_FEED = "io/github/jinahya/gtfs/schedule/schemas/sample-feed-1.zip";

    /**
     * Creates a new instance.
     */
    protected AbstractSchemaTest() {
        super();
    }

    /**
     * Opens a new connection, in auto-commit mode, to the database under test.
     *
     * @return a new connection.
     * @throws SQLException if a database error occurs.
     */
    protected abstract Connection connect() throws SQLException;

    /**
     * Returns the class path resource of the schema, e.g.
     * {@code io/github/jinahya/gtfs/schedule/schemas/postgresql-schema.sql}.
     *
     * @return the resource name of the schema.
     */
    protected abstract String schema();

    /**
     * Opens the sample feed.
     *
     * @return the sample feed.
     * @throws IOException if an I/O error occurs.
     */
    protected static ZipFile sampleFeed() throws IOException {
        final File file = File.createTempFile("sample-feed-", ".zip");
        file.deleteOnExit();
        try (InputStream stream = Objects.requireNonNull(
                AbstractSchemaTest.class.getClassLoader().getResourceAsStream(SAMPLE_FEED), SAMPLE_FEED)) {
            Files.copy(stream, file.toPath(), StandardCopyOption.REPLACE_EXISTING);
        }
        return new ZipFile(file);
    }

    /**
     * Inserts a new feed and loads the sample feed into it.
     *
     * @param connection a connection.
     * @return the feed id.
     * @throws Exception if failed.
     */
    protected static long loadSampleFeed(final Connection connection) throws Exception {
        final long feedId = FeedLoader.insertFeed(connection, "classpath:" + SAMPLE_FEED);
        try (ZipFile zip = sampleFeed()) {
            FeedLoader.load(connection, feedId, zip);
        }
        return feedId;
    }

    /**
     * Executes the specified statement with the specified parameters.
     *
     * @param connection a connection.
     * @param sql        the statement.
     * @param parameters the parameters.
     * @return the update count.
     * @throws SQLException if a database error occurs.
     */
    protected static int update(final Connection connection, final String sql, final Object... parameters)
            throws SQLException {
        try (PreparedStatement statement = connection.prepareStatement(sql)) {
            for (int i = 0; i < parameters.length; i++) {
                statement.setObject(i + 1, parameters[i]);
            }
            return statement.executeUpdate();
        }
    }

    /**
     * Returns the single integer of the specified query.
     *
     * @param connection a connection.
     * @param sql        the query.
     * @param parameters the parameters.
     * @return the integer.
     * @throws SQLException if a database error occurs.
     */
    protected static long single(final Connection connection, final String sql, final Object... parameters)
            throws SQLException {
        try (PreparedStatement statement = connection.prepareStatement(sql)) {
            for (int i = 0; i < parameters.length; i++) {
                statement.setObject(i + 1, parameters[i]);
            }
            try (ResultSet results = statement.executeQuery()) {
                if (!results.next()) {
                    throw new SQLException("no row: " + sql);
                }
                return results.getLong(1);
            }
        }
    }

    /**
     * Inserts a level, two stops on it, a pathway, a transfer, and a shape into the specified feed.
     *
     * @param connection a connection.
     * @param feedId     the feed.
     * @throws SQLException if a database error occurs.
     */
    protected static void insertStationRows(final Connection connection, final long feedId) throws SQLException {
        update(connection, "insert into level (feed_id, level_id, level_index) values (?, 'L0', 0)", feedId);
        final String stop = "insert into stop (feed_id, stop_id, stop_name, stop_lat, stop_lon, level_id)"
                            + " values (?, ?, 'name', 0, 0, 'L0')";
        update(connection, stop, feedId, "A");
        update(connection, stop, feedId, "B");
        update(connection, "insert into pathway (feed_id, pathway_id, from_stop_id, to_stop_id, pathway_mode,"
                           + " is_bidirectional) values (?, 'P', 'A', 'B', 1, 1)", feedId);
        update(connection, "insert into transfer (feed_id, from_stop_id, to_stop_id, transfer_type,"
                           + " min_transfer_time) values (?, 'A', 'B', 2, 120)", feedId);
        final String shape = "insert into shape (feed_id, shape_id, shape_pt_lat, shape_pt_lon, shape_pt_sequence)"
                             + " values (?, 'S', ?, ?, ?)";
        update(connection, shape, feedId, 0, 0, 0);
        update(connection, shape, feedId, 1, 1, 1);
    }

    /**
     * Executes the specified insert and returns the generated key of the specified column.
     *
     * @param connection a connection.
     * @param sql        the insert.
     * @param column     the column of the generated key.
     * @param parameters the parameters.
     * @return the generated key.
     * @throws SQLException if a database error occurs.
     */
    protected static long insert(final Connection connection, final String sql, final String column,
                                 final Object... parameters)
            throws SQLException {
        try (PreparedStatement statement = connection.prepareStatement(sql, new String[] {column})) {
            for (int i = 0; i < parameters.length; i++) {
                statement.setObject(i + 1, parameters[i]);
            }
            statement.executeUpdate();
            try (ResultSet keys = statement.getGeneratedKeys()) {
                if (!keys.next()) {
                    throw new SQLException("no generated key: " + sql);
                }
                return keys.getLong(1);
            }
        }
    }

    /**
     * Inserts a new feed source.
     *
     * @param connection a connection.
     * @param name       the name of the source.
     * @return the generated {@code feed_source_id}.
     * @throws SQLException if a database error occurs.
     */
    protected static long insertFeedSource(final Connection connection, final String name) throws SQLException {
        return insert(connection, "insert into feed_source (name) values (?)", "feed_source_id", name);
    }

    /**
     * Inserts a new feed of the specified source, with the specified content hash.
     *
     * @param connection   a connection.
     * @param feedSourceId the source.
     * @param sha256       the content hash; may be {@code null}.
     * @return the generated {@code feed_id}.
     * @throws SQLException if a database error occurs.
     */
    protected static long insertFeed(final Connection connection, final long feedSourceId, final String sha256)
            throws SQLException {
        return insert(connection, "insert into feed (feed_source_id, sha256) values (?, ?)", "feed_id",
                      feedSourceId, sha256);
    }

    private static final String SHA256_A = "a".repeat(64);

    private static final String SHA256_B = "b".repeat(64);

    @BeforeAll
    void createSchema() throws SQLException {
        try (Connection connection = connect()) {
            SqlScripts.run(connection, schema());
        }
    }

    // ------------------------------------------------------------------------------------------- feed identity

    @Test
    void feed_sha256_mustBeLowerCaseHex() throws SQLException {
        try (Connection connection = connect()) {
            final long source = insertFeedSource(connection, "sha256");
            insertFeed(connection, source, SHA256_A);
            assertThrows(SQLException.class, () -> insertFeed(connection, source, "A".repeat(64)));
            assertThrows(SQLException.class, () -> insertFeed(connection, source, "a".repeat(63)));
        }
    }

    @Test
    void feed_sameContentOncePerSource() throws SQLException {
        try (Connection connection = connect()) {
            final long first = insertFeedSource(connection, "first");
            final long second = insertFeedSource(connection, "second");
            insertFeed(connection, first, SHA256_A);
            insertFeed(connection, first, SHA256_B);
            insertFeed(connection, second, SHA256_A); // the same zip from another source
            assertThrows(SQLException.class, () -> insertFeed(connection, first, SHA256_A));
        }
    }

    @Test
    void feedSource_currentFeed_isClearedWhenDeleted() throws SQLException {
        try (Connection connection = connect()) {
            final long source = insertFeedSource(connection, "current");
            final long old = insertFeed(connection, source, SHA256_A);
            final long current = insertFeed(connection, source, SHA256_B);
            update(connection, "update feed_source set current_feed_id = ? where feed_source_id = ?", old, source);
            update(connection, "delete from feed where feed_id = ?", old);
            assertEquals(0, single(connection, "select count(current_feed_id) from feed_source"
                                               + " where feed_source_id = ?", source));
            update(connection, "update feed_source set current_feed_id = ? where feed_source_id = ?", current,
                   source);
            assertEquals(current, single(connection, "select current_feed_id from feed_source"
                                                     + " where feed_source_id = ?", source));
        }
    }

    @Test
    void deletingFeedSource_cascades() throws Exception {
        try (Connection connection = connect()) {
            final long source = insertFeedSource(connection, "cascade");
            final long feedId = insertFeed(connection, source, SHA256_A);
            try (ZipFile zip = sampleFeed()) {
                FeedLoader.load(connection, feedId, zip);
            }
            update(connection, "update feed_source set current_feed_id = ? where feed_source_id = ?", feedId,
                   source);
            update(connection, "delete from feed_source where feed_source_id = ?", source);
            assertEquals(0, FeedLoader.count(connection, feedId, "feed"));
            assertEquals(0, FeedLoader.count(connection, feedId, "stop_time"));
        }
    }

    // ------------------------------------------------------------------------------------------------- sample feed

    @Test
    void sampleFeed_loads() throws Exception {
        try (Connection connection = connect();
             ZipFile zip = sampleFeed()) {
            final long feedId = loadSampleFeed(connection);
            for (final Class<?> type : FeedLoader.TYPES) {
                assertEquals(FeedLoader.read(zip, type).size(),
                             FeedLoader.count(connection, feedId, FeedLoader.table(type)),
                             type::getSimpleName);
            }
            assertEquals(11, FeedLoader.count(connection, feedId, "frequency"));
            assertEquals(4, FeedLoader.count(connection, feedId, "fare_rule"));
        }
    }

    @Test
    void sampleFeed_storesTimesAsSeconds() throws Exception {
        try (Connection connection = connect()) {
            final long feedId = loadSampleFeed(connection);
            assertEquals(6 * 3600, single(connection, "select arrival_time from stop_time"
                                                      + " where feed_id = ? and trip_id = 'STBA' and stop_sequence = 1",
                                          feedId)); // 6:00:00
            assertEquals(22 * 3600, single(connection, "select end_time from frequency"
                                                       + " where feed_id = ? and trip_id = 'STBA'",
                                           feedId)); // 22:00:00
        }
    }

    // ---------------------------------------------------------------------------------------------- keys and feeds

    @Test
    void sameIds_inTwoFeeds() throws Exception {
        try (Connection connection = connect()) {
            final long first = loadSampleFeed(connection);
            final long second = loadSampleFeed(connection);
            assertEquals(FeedLoader.count(connection, first, "stop_time"),
                         FeedLoader.count(connection, second, "stop_time"));
        }
    }

    @Test
    void ids_areCaseSensitive() throws SQLException {
        try (Connection connection = connect()) {
            final long feedId = FeedLoader.insertFeed(connection, null);
            final String sql = "insert into stop (feed_id, stop_id, stop_name, stop_lat, stop_lon)"
                               + " values (?, ?, 'name', 0, 0)";
            update(connection, sql, feedId, "a1");
            update(connection, sql, feedId, "A1");
            assertEquals(2, FeedLoader.count(connection, feedId, "stop"));
            assertThrows(SQLException.class, () -> update(connection, sql, feedId, "a1"));
        }
    }

    @Test
    void shape_rejectsDuplicateSequence() throws SQLException {
        try (Connection connection = connect()) {
            final long feedId = FeedLoader.insertFeed(connection, null);
            insertStationRows(connection, feedId);
            assertThrows(SQLException.class, () -> update(
                    connection, "insert into shape (feed_id, shape_id, shape_pt_lat, shape_pt_lon, shape_pt_sequence)"
                                + " values (?, 'S', 1, 1, 1)", feedId));
        }
    }

    // --------------------------------------------------------------------------------------------------- references

    @Test
    void foreignKey_rejectsUnknownRoute() throws SQLException {
        try (Connection connection = connect()) {
            final long feedId = FeedLoader.insertFeed(connection, null);
            update(connection, "insert into service (feed_id, service_id) values (?, 'S')", feedId);
            assertThrows(SQLException.class, () -> update(
                    connection,
                    "insert into trip (feed_id, route_id, service_id, trip_id) values (?, 'unknown', 'S', 'T')",
                    feedId));
        }
    }

    @Test
    void foreignKey_isScopedToFeed() throws Exception {
        try (Connection connection = connect()) {
            loadSampleFeed(connection); // has route 'AB'
            final long feedId = FeedLoader.insertFeed(connection, null);
            update(connection, "insert into service (feed_id, service_id) values (?, 'S')", feedId);
            assertThrows(SQLException.class, () -> update(
                    connection,
                    "insert into trip (feed_id, route_id, service_id, trip_id) values (?, 'AB', 'S', 'T')",
                    feedId));
        }
    }

    @Test
    void foreignKey_rejectsUnknownLevel() throws SQLException {
        try (Connection connection = connect()) {
            final long feedId = FeedLoader.insertFeed(connection, null);
            assertThrows(SQLException.class, () -> update(
                    connection, "insert into stop (feed_id, stop_id, stop_name, stop_lat, stop_lon, level_id)"
                                + " values (?, 'A', 'name', 0, 0, 'unknown')", feedId));
        }
    }

    @Test
    void foreignKey_rejectsUnknownFare() throws Exception {
        try (Connection connection = connect()) {
            final long feedId = loadSampleFeed(connection);
            assertThrows(SQLException.class, () -> update(
                    connection, "insert into fare_rule (feed_id, fare_id, route_id) values (?, 'unknown', 'AB')",
                    feedId));
        }
    }

    // ------------------------------------------------------------------------------------------------------- checks

    @Test
    void check_rejectsInvalidEnum() throws SQLException {
        try (Connection connection = connect()) {
            final long feedId = FeedLoader.insertFeed(connection, null);
            assertThrows(SQLException.class, () -> update(
                    connection, "insert into route (feed_id, route_id, route_short_name, route_type)"
                                + " values (?, 'R', 'r', -1)",
                    feedId));
            assertThrows(SQLException.class, () -> update(
                    connection, "insert into route (feed_id, route_id, route_short_name, route_type, route_color)"
                                + " values (?, 'R', 'r', 3, 'red')",
                    feedId));
        }
    }

    @Test
    void check_rejectsRouteWithoutNames() throws SQLException {
        try (Connection connection = connect()) {
            final long feedId = FeedLoader.insertFeed(connection, null);
            assertThrows(SQLException.class, () -> update(
                    connection, "insert into route (feed_id, route_id, route_type) values (?, 'R', 3)", feedId));
        }
    }

    @Test
    void check_timedTransferNeedsMinimumTime() throws SQLException {
        try (Connection connection = connect()) {
            final long feedId = FeedLoader.insertFeed(connection, null);
            insertStationRows(connection, feedId);
            assertThrows(SQLException.class, () -> update(
                    connection, "insert into transfer (feed_id, from_stop_id, to_stop_id, transfer_type)"
                                + " values (?, 'B', 'A', 2)", feedId));
        }
    }

    @Test
    void transfer_emptyTypeMeansRecommended() throws SQLException {
        try (Connection connection = connect()) {
            final long feedId = FeedLoader.insertFeed(connection, null);
            insertStationRows(connection, feedId);
            // transfer_type is Required, but empty means 0
            update(connection, "insert into transfer (feed_id, from_stop_id, to_stop_id, transfer_type)"
                               + " values (?, 'B', 'A', null)", feedId);
        }
    }

    @Test
    void check_rejectsZeroStairCount() throws SQLException {
        try (Connection connection = connect()) {
            final long feedId = FeedLoader.insertFeed(connection, null);
            insertStationRows(connection, feedId);
            assertThrows(SQLException.class, () -> update(
                    connection, "insert into pathway (feed_id, pathway_id, from_stop_id, to_stop_id, pathway_mode,"
                                + " is_bidirectional, stair_count) values (?, 'P2', 'A', 'B', 2, 1, 0)", feedId));
        }
    }

    @Test
    void check_frequencyEndsAfterStart() throws Exception {
        try (Connection connection = connect()) {
            final long feedId = loadSampleFeed(connection);
            assertThrows(SQLException.class, () -> update(
                    connection, "insert into frequency (feed_id, trip_id, start_time, end_time, headway_secs)"
                                + " values (?, 'AB1', 3600, 3600, 600)", feedId));
        }
    }

    @Test
    void fareAttribute_unlimitedTransfersAndCurrencyCode() throws SQLException {
        try (Connection connection = connect()) {
            final long feedId = FeedLoader.insertFeed(connection, null);
            final String sql = "insert into fare_attribute (feed_id, fare_id, price, currency_type, payment_method,"
                               + " transfers) values (?, ?, 1.5, ?, 0, null)";
            update(connection, sql, feedId, "F1", "EUR"); // empty transfers means unlimited
            assertThrows(SQLException.class, () -> update(connection, sql, feedId, "F2", "eur"));
            assertThrows(SQLException.class, () -> update(connection, sql, feedId, "F3", "EU"));
        }
    }

    // ------------------------------------------------------------------------------------------------------ deletes

    @Test
    void deletingFeed_cascades() throws Exception {
        try (Connection connection = connect()) {
            final long feedId = loadSampleFeed(connection);
            insertStationRows(connection, feedId);
            update(connection, "delete from feed where feed_id = ?", feedId);
            for (final String table : FeedLoader.tables()) {
                assertEquals(0, FeedLoader.count(connection, feedId, table), table);
            }
        }
    }
}
