package database;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class JDBCConnection {

    private static final String URL =
            "jdbc:mysql://localhost:3306/smart_resume_analyzer";

    private static final String USER = "root";

    private static final String PASSWORD = "your_password";

    public static Connection getConnection() {

        Connection connection = null;

        try {
            Class.forName("com.mysql.cj.jdbc.Driver");

            connection = DriverManager.getConnection(
                    URL, USER, PASSWORD
            );

            System.out.println("Database connected successfully.");

        } catch (ClassNotFoundException | SQLException e) {
            System.out.println("Database connection failed: "
                    + e.getMessage());
        }

        return connection;
    }

    public static void main(String[] args) {

        try (Connection connection = getConnection()) {

            if (connection != null) {
                System.out.println("Connection is active.");
            }

        } catch (SQLException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }
}