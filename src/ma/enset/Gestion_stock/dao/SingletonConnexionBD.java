package ma.enset.Gestion_stock.dao;

import java.sql.Connection;
import java.sql.DriverManager;

public class SingletonConnexionBD {
    private static Connection connection;

    static {
        try {
            String jdbcUrl = System.getenv("DB_URL");
            String dbUser = System.getenv("DB_USER");
            String dbPassword = System.getenv("DB_PASSWORD");

            if (jdbcUrl == null || jdbcUrl.isBlank() ||
                dbUser == null || dbUser.isBlank() || dbPassword == null) {
                throw new IllegalStateException(
                    "DB_URL, DB_USER, and DB_PASSWORD must be set in the environment.");
            }

            connection = DriverManager.getConnection(jdbcUrl, dbUser, dbPassword);
        } catch (Exception e) {
            throw new ExceptionInInitializerError(e);
        }
    }

    public static Connection getConnection() {
        return connection;
    }
}
