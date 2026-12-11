package database;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class JDBCConnection {

    private static final String URL =
            System.getenv().getOrDefault(
                    "DB_URL",
                    "jdbc:mysql://localhost:3306/smart_resume_analyzer"
            );

    private static final String USER =
            System.getenv().getOrDefault("DB_USER", "root");

    private static final String PASSWORD =
            System.getenv().getOrDefault("DB_PASSWORD", "");

    public static Connection getConnection() {

        try {
            return DriverManager.getConnection(URL, USER, PASSWORD);

        } catch (SQLException e) {
            System.err.println("Database connection failed: "
                    + e.getMessage());
            return null;
        }
    }

    public static void main(String[] args) {

        try (Connection connection = getConnection()) {

            if (connection != null) {
                System.out.println("Database connected successfully!");
                System.out.println("Database: " + connection.getCatalog());
            } else {
                System.out.println("Could not connect to database.");
            }

        } catch (SQLException e) {
            System.err.println(e.getMessage());
        }
    }
}