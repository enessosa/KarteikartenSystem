package helper;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class DatabaseManager {

    private static String url;
    private static Connection connection;

    public static Connection getConnection() throws SQLException {
        if (connection == null || connection.isClosed()) {
            if (url == null) {
                url = DbPaths.sqliteUrl("KarteikartenSystem", "karteikarten.db");
            }
            connection = DriverManager.getConnection(url);
        }
        return connection;
    }

    /**
     * Wechselt auf eine andere Datenbank, damit Tests nie die echten Karten anfassen.
     *
     * @param newUrl JDBC-URL, z. B. "jdbc:sqlite::memory:"
     */
    public static void useDatabase(String newUrl) throws SQLException {
        close();
        url = newUrl;
    }

    public static void close() throws SQLException {
        if (connection != null && !connection.isClosed()) {
            connection.close();
        }
    }
}
