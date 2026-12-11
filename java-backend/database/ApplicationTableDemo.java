package database;

import java.sql.Connection;
import java.sql.Statement;
import java.sql.SQLException;

public class ApplicationTableDemo {

    public static void main(String[] args) {

        String sql =
            "CREATE TABLE IF NOT EXISTS applications (" +
            "id INT PRIMARY KEY AUTO_INCREMENT, " +
            "candidate_id INT NOT NULL, " +
            "job_id INT NOT NULL, " +
            "application_date TIMESTAMP DEFAULT CURRENT_TIMESTAMP, " +
            "status VARCHAR(50) DEFAULT 'Pending', " +
            "FOREIGN KEY (candidate_id) REFERENCES candidates(id), " +
            "FOREIGN KEY (job_id) REFERENCES jobs(id))";

        Connection connection = JDBCConnection.getConnection();

        if (connection == null) {
            System.out.println("Database connection unavailable.");
            return;
        }

        try (
            connection;
            Statement statement = connection.createStatement()
        ) {

            statement.executeUpdate(sql);

            System.out.println("Applications table created successfully.");

        } catch (SQLException e) {
            System.out.println("Database Error: " + e.getMessage());
        }
    }
}