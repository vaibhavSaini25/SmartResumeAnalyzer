package database;

import java.sql.Connection;
import java.sql.SQLException;
import java.sql.Statement;

public class DatabaseTableDemo {

    public static void main(String[] args) {

        String createCandidateTable =
                "CREATE TABLE IF NOT EXISTS candidates (" +
                "id INT PRIMARY KEY AUTO_INCREMENT, " +
                "name VARCHAR(100) NOT NULL, " +
                "email VARCHAR(100) UNIQUE NOT NULL, " +
                "skills TEXT)";

        String createJobTable =
                "CREATE TABLE IF NOT EXISTS jobs (" +
                "id INT PRIMARY KEY AUTO_INCREMENT, " +
                "job_title VARCHAR(100) NOT NULL, " +
                "required_skills TEXT, " +
                "salary DOUBLE)";

        Connection connection = JDBCConnection.getConnection();

        if (connection == null) {
            System.out.println("Database connection unavailable.");
            return;
        }

        try (
                connection;
                Statement statement = connection.createStatement()
        ) {

            statement.executeUpdate(createCandidateTable);
            System.out.println("Candidates table created successfully.");

            statement.executeUpdate(createJobTable);
            System.out.println("Jobs table created successfully.");

        } catch (SQLException e) {

            System.out.println(
                    "Database Error: " + e.getMessage()
            );
        }
    }
}