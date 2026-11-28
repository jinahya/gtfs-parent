package io.github.jinahya.gtfs.schedule.schemas;

import org.junit.jupiter.api.Test;
import org.testcontainers.junit.jupiter.Container;
import org.testcontainers.junit.jupiter.Testcontainers;
import org.testcontainers.mysql.MySQLContainer;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

import static org.junit.jupiter.api.Assertions.assertEquals;

@Testcontainers(disabledWithoutDocker = true)
class MysqlSchemaIT extends AbstractSchemaTest {

    @Container
    private static final MySQLContainer CONTAINER = new MySQLContainer(
            System.getProperty("mysql.image", "mysql:8.4"));

    private static String nearestStop(final Connection connection, final long feedId, final double lat,
                                      final double lon)
            throws SQLException {
        try (PreparedStatement statement = connection.prepareStatement(
                "select stop_id from stop where feed_id = ? and stop_point is not null"
                + " order by st_distance_sphere(stop_point, st_srid(point(?, ?), 4326)) limit 1")) {
            statement.setLong(1, feedId);
            statement.setDouble(2, lon); // point(x, y) takes the longitude first
            statement.setDouble(3, lat);
            try (ResultSet results = statement.executeQuery()) {
                results.next();
                return results.getString(1);
            }
        }
    }

    @Test
    void spatial_stopPointMatchesLatLon() throws Exception {
        try (Connection connection = connect()) {
            final long feedId = loadSampleFeed(connection);
            assertEquals(0, single(connection, "select count(*) from stop where feed_id = ?"
                                               + " and (abs(st_latitude(stop_point) - stop_lat) > 1e-9"
                                               + " or abs(st_longitude(stop_point) - stop_lon) > 1e-9)",
                                    feedId)); // geometry conversion may differ in the last bits
            assertEquals(FeedLoader.count(connection, feedId, "stop"),
                         single(connection, "select count(stop_point) from stop where feed_id = ?", feedId));
        }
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
                               + " and st_distance_sphere(stop_point, st_srid(point(-116.7846, 36.8684), 4326)) <= ?";
            assertEquals(1, single(connection, sql, feedId, 100));
            assertEquals(0, single(connection, sql, feedId, 2));
        }
    }

    @Override
    protected Connection connect() throws SQLException {
        return DriverManager.getConnection(CONTAINER.getJdbcUrl(), CONTAINER.getUsername(), CONTAINER.getPassword());
    }

    @Override
    protected String schema() {
        return "io/github/jinahya/gtfs/schedule/schemas/mysql-schema.sql";
    }
}
