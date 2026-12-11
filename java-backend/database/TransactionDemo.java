package database;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;

public class TransactionDemo {

    public void transferApplication(int candidateId, int jobId) {

        String sql = "INSERT INTO applications (candidate_id, job_id) VALUES (?, ?)";

        Connection connection = JDBCConnection.getConnection();

        if (connection == null) {
            System.out.println("Database connection unavailable.");
            return;
        }

        try (connection) {

            connection.setAutoCommit(false);

            try (PreparedStatement statement =
                         connection.prepareStatement(sql)) {

                statement.setInt(1, candidateId);
                statement.setInt(2, jobId);

                statement.executeUpdate();

                connection.commit();

                System.out.println("Application submitted successfully.");

            } catch (SQLException e) {

                connection.rollback();

                System.out.println("Transaction rolled back.");
                System.out.println("Error: " + e.getMessage());
            }

        } catch (SQLException e) {
            System.out.println("Database Error: " + e.getMessage());
        }
    }

    public static void main(String[] args) {

        TransactionDemo demo = new TransactionDemo();

        demo.transferApplication(101, 1);
    }
}