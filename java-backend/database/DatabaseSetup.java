package database;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.Statement;
import java.sql.SQLException;

public class DatabaseSetup {

    private static final String URL =
            "jdbc:mysql://localhost:3306/";

    private static final String USER = "root";

    private static final String PASSWORD = "your_password";

    public static void main(String[] args) {

        String sql =
                "CREATE DATABASE IF NOT EXISTS smart_resume_analyzer";

        try {
            Class.forName("com.mysql.cj.jdbc.Driver");

            try (
                Connection connection =
                        DriverManager.getConnection(URL, USER, PASSWORD);
                Statement statement = connection.createStatement()
            ) {

                statement.executeUpdate(sql);

                System.out.println(
                        "Smart Resume Analyzer database created successfully."
                );
            }

        } catch (ClassNotFoundException | SQLException e) {
            System.out.println("Database Setup Error: " + e.getMessage());
        }
    }
}