package database;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;

public class BatchProcessingDemo {

    public void insertCandidates() {

        String sql =
            "INSERT INTO candidates (name, email, skills) VALUES (?, ?, ?)";

        Connection connection = JDBCConnection.getConnection();

        if (connection == null) {
            System.out.println("Database connection unavailable.");
            return;
        }

        try (
            connection;
            PreparedStatement statement = connection.prepareStatement(sql)
        ) {

            connection.setAutoCommit(false);

            statement.setString(1, "Candidate One");
            statement.setString(2, "candidate1@example.com");
            statement.setString(3, "Java, SQL");
            statement.addBatch();

            statement.setString(1, "Candidate Two");
            statement.setString(2, "candidate2@example.com");
            statement.setString(3, "Python, HTML");
            statement.addBatch();

            statement.setString(1, "Candidate Three");
            statement.setString(2, "candidate3@example.com");
            statement.setString(3, "Java, Spring Boot");
            statement.addBatch();

            int[] results = statement.executeBatch();

            connection.commit();

            System.out.println("Candidates inserted: " + results.length);

        } catch (SQLException e) {
            System.out.println("Batch Processing Error: " + e.getMessage());
        }
    }

    public static void main(String[] args) {

        BatchProcessingDemo demo = new BatchProcessingDemo();

        demo.insertCandidates();
    }
}