package database;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.sql.Statement;

public class DatabaseSetup {

    private static final String URL =
            System.getenv().getOrDefault(
                    "DB_SERVER_URL",
                    "jdbc:mysql://localhost:3306/"
            );

    private static final String USER =
            System.getenv().getOrDefault("DB_USER", "root");

    private static final String PASSWORD =
            System.getenv().getOrDefault("DB_PASSWORD", "");

    public static void main(String[] args) {

        String sql =
                "CREATE DATABASE IF NOT EXISTS smart_resume_analyzer";

        try (
                Connection connection =
                        DriverManager.getConnection(URL, USER, PASSWORD);

                Statement statement = connection.createStatement()
        ) {

            statement.executeUpdate(sql);

            System.out.println(
                    "Smart Resume Analyzer database created successfully."
            );

        } catch (SQLException e) {

            System.out.println("Database Setup Failed.");
            System.out.println("Reason: " + e.getMessage());
        }
    }
}