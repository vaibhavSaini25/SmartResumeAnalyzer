package database;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;

public class BatchProcessingDemo {

    public void insertCandidates() {

        String sql =
                "INSERT INTO candidates (name, email, skills) "
                + "VALUES (?, ?, ?)";

        try (Connection connection = JDBCConnection.getConnection()) {

            if (connection == null) {
                System.out.println("Database connection unavailable.");
                return;
            }

            connection.setAutoCommit(false);

            try (PreparedStatement statement =
                    connection.prepareStatement(sql)) {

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

                System.out.println(
                        "Batch executed successfully. Inserted: "
                        + results.length
                );

            } catch (SQLException e) {

                try {
                    connection.rollback();
                } catch (SQLException rollbackError) {
                    e.addSuppressed(rollbackError);
                }

                throw e;
            }

        } catch (SQLException e) {

            System.out.println(
                    "Batch Processing Error: " + e.getMessage()
            );
        }
    }

    public static void main(String[] args) {

        BatchProcessingDemo demo = new BatchProcessingDemo();
        demo.insertCandidates();
    }
}