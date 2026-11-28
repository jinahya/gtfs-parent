package io.github.jinahya.gtfs.schedule.schemas;

import java.io.IOException;
import java.io.InputStream;
import java.io.UncheckedIOException;
import java.nio.charset.StandardCharsets;
import java.sql.Connection;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.Arrays;
import java.util.List;
import java.util.Objects;
import java.util.stream.Collectors;

/**
 * Runs the schema scripts.
 * <p>
 * Handles the simple scripts of this project only: {@code --} line comments, and statements ending with {@code ;} at
 * the end of a line.
 */
public final class SqlScripts {

    /**
     * Splits the specified script into statements.
     *
     * @param script the script.
     * @return a list of statements.
     */
    public static List<String> statements(final String script) {
        final String stripped = script.lines()
                .filter(l -> !l.strip().startsWith("--"))
                .map(l -> l.replaceFirst("\\s+--.*$", ""))
                .collect(Collectors.joining("\n"));
        return Arrays.stream(stripped.split(";\\s*(\\n|$)"))
                .map(String::strip)
                .filter(s -> !s.isEmpty())
                .toList();
    }

    /**
     * Reads the specified class path resource.
     *
     * @param name the name of the resource.
     * @return the content of the resource.
     */
    public static String resource(final String name) {
        try (InputStream stream = SqlScripts.class.getClassLoader().getResourceAsStream(name)) {
            return new String(Objects.requireNonNull(stream, () -> "no resource: " + name).readAllBytes(),
                              StandardCharsets.UTF_8);
        } catch (final IOException ioe) {
            throw new UncheckedIOException(ioe);
        }
    }

    /**
     * Runs all statements of the specified class path resource.
     *
     * @param connection a connection.
     * @param name       the name of the resource.
     * @throws SQLException if a database error occurs.
     */
    public static void run(final Connection connection, final String name) throws SQLException {
        try (Statement statement = connection.createStatement()) {
            for (final String sql : statements(resource(name))) {
                try {
                    statement.execute(sql);
                } catch (final SQLException sqle) {
                    throw new SQLException(sqle.getMessage() + "\n" + sql, sqle.getSQLState(), sqle);
                }
            }
        }
    }

    private SqlScripts() {
        throw new AssertionError("instantiation is not allowed");
    }
}
