package io.github.jinahya.gtfs.schedule.schemas;

import org.junit.jupiter.api.Test;
import org.testcontainers.junit.jupiter.Container;
import org.testcontainers.junit.jupiter.Testcontainers;
import org.testcontainers.postgresql.PostgreSQLContainer;
import org.testcontainers.utility.DockerImageName;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

@Testcontainers(disabledWithoutDocker = true)
class PostgresqlSchemaIT extends AbstractSchemaTest {

    // imresamu/postgis is multi-arch (amd64, arm64); the official postgis/postgis images are amd64 only
    @Container
    private static final PostgreSQLContainer CONTAINER = new PostgreSQLContainer(
            DockerImageName.parse(System.getProperty("postgresql.image", "imresamu/postgis:18-3.6"))
                    .asCompatibleSubstituteFor("postgres"));

    private static String nearestStop(final Connection connection, final long feedId, final double lat,
                                      final double lon)
            throws SQLException {
        try (PreparedStatement statement = connection.prepareStatement(
                "select stop_id from stop where feed_id = ? and stop_point is not null"
                + " order by stop_point <-> st_setsrid(st_makepoint(?, ?), 4326)::geography limit 1")) {
            statement.setLong(1, feedId);
            statement.setDouble(2, lon);
            statement.setDouble(3, lat);
            try (ResultSet results = statement.executeQuery()) {
                results.next();
                return results.getString(1);
            }
        }
    }


    @Override
    protected Connection connect() throws SQLException {
        return DriverManager.getConnection(CONTAINER.getJdbcUrl(), CONTAINER.getUsername(), CONTAINER.getPassword());
    }

    @Override
    protected String schema() {
        return "io/github/jinahya/gtfs/schedule/schemas/postgresql-schema.sql";
    }

    @Test
    void spatial_nearestStop() throws Exception {
        try (Connection connection = connect()) {
            final long feedId = loadSampleFeed(connection);
            assertEquals("BEATTY_AIRPORT", nearestStop(connection, feedId, 36.8684, -116.7846));
            assertEquals("FUR_CREEK_RES", nearestStop(connection, feedId, 36.4253, -117.1332));
        }
    }

    @Test
    void spatial_stopsWithinMeters() throws Exception {
        try (Connection connection = connect()) {
            final long feedId = loadSampleFeed(connection);
            // BEATTY_AIRPORT is about 5 m away
            final String sql = "select count(*) from stop where feed_id = ?"
                               + " and st_dwithin(stop_point, st_setsrid(st_makepoint(-116.7846, 36.8684), 4326)"
                               + "::geography, ?)";
            assertEquals(1, single(connection, sql, feedId, 100));
            assertEquals(0, single(connection, sql, feedId, 2));
        }
    }

    @Test
    void spatial_shapeLine() throws SQLException {
        try (Connection connection = connect()) {
            final long feedId = FeedLoader.insertFeed(connection, null);
            insertStationRows(connection, feedId); // shape 'S' with points (0, 0) and (1, 1)
            assertEquals(2, single(connection, "select st_npoints(geom) from shape_line"
                                               + " where feed_id = ? and shape_id = 'S'", feedId));
            assertEquals(1, single(connection, "select st_y(st_endpoint(geom)) from shape_line"
                                               + " where feed_id = ? and shape_id = 'S'", feedId));
        }
    }

    @Test
    void check_stopTimeNeedsExactlyOneLocation() throws Exception {
        try (Connection connection = connect()) {
            final long feedId = loadSampleFeed(connection);
            assertThrows(SQLException.class, () -> update(
                    connection, "insert into stop_time (feed_id, trip_id, stop_sequence) values (?, 'STBA', 99)",
                    feedId));
        }
    }

    @Test
    void check_inSeatTransferNeedsTrips() throws SQLException {
        try (Connection connection = connect()) {
            final long feedId = FeedLoader.insertFeed(connection, null);
            insertStationRows(connection, feedId);
            assertThrows(SQLException.class, () -> update(
                    connection, "insert into transfer (feed_id, from_stop_id, to_stop_id, transfer_type)"
                                + " values (?, 'B', 'A', 4)", feedId));
        }
    }

    @Test
    void check_recommendedTransferNeedsStops() throws Exception {
        try (Connection connection = connect()) {
            final long feedId = loadSampleFeed(connection);
            for (final Object type : new Object[] {0, null}) {
                assertThrows(SQLException.class, () -> update(
                        connection, "insert into transfer (feed_id, from_route_id, to_route_id, transfer_type)"
                                    + " values (?, 'AB', 'BFC', ?)", feedId, type));
            }
        }
    }

    @Test
    void unique_rejectsDuplicateTransfer() throws SQLException {
        try (Connection connection = connect()) {
            final long feedId = FeedLoader.insertFeed(connection, null);
            insertStationRows(connection, feedId); // has a transfer from 'A' to 'B'
            assertThrows(SQLException.class, () -> update(
                    connection, "insert into transfer (feed_id, from_stop_id, to_stop_id, transfer_type)"
                                + " values (?, 'A', 'B', 0)", feedId));
        }
    }

    @Test
    void check_onlyOneAgencyWithoutId() throws SQLException {
        try (Connection connection = connect()) {
            final long feedId = FeedLoader.insertFeed(connection, null);
            final String sql = "insert into agency (feed_id, agency_name, agency_url, agency_timezone)"
                               + " values (?, 'a', 'https://example.com', 'UTC')";
            update(connection, sql, feedId);
            assertThrows(SQLException.class, () -> update(connection, sql, feedId));
        }
    }
}
