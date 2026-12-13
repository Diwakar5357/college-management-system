package util;

import exception.DAOException;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class DBConnection {

    private static final String URL = getenvOrDefault("DB_URL", "jdbc:mysql://localhost:3306/cms");
    private static final String USER = getenvOrDefault("DB_USER", "root");
    private static final String PASS = System.getenv("DB_PASS");

    private DBConnection() {
    }

    public static Connection getConnection() {
        if (PASS == null) {
            throw new DAOException("Environment variable DB_PASS is not set.");
        }
        try {
            return DriverManager.getConnection(URL, USER, PASS);
        } catch (SQLException e) {
            throw new DAOException("Could not connect to the database: " + e.getMessage(), e);
        }
    }

    private static String getenvOrDefault(String key, String def) {
        String v = System.getenv(key);
        return (v == null || v.isBlank()) ? def : v;
    }
}
