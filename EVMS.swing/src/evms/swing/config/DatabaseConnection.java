package evms.swing.config;

import java.nio.file.Files;
import java.nio.file.Path;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.sql.Statement;

/** Provides JDBC connections to the local SQLite database with foreign keys enabled. */
public final class DatabaseConnection {
    private static final Path DB_PATH = Path.of("database", "evms.db").toAbsolutePath();

    private DatabaseConnection() {
    }

    public static Connection getConnection() throws SQLException {
        if (!Files.isRegularFile(DB_PATH)) {
            throw new SQLException("Base introuvable : " + DB_PATH);
        }
        Connection connection = DriverManager.getConnection("jdbc:sqlite:" + DB_PATH);
        try (Statement statement = connection.createStatement()) {
            statement.execute("PRAGMA foreign_keys = ON");
        } catch (SQLException e) {
            connection.close();
            throw e;
        }
        return connection;
    }
}
