package database;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;

public class TransactionDemo {

    // Submit an application using a transaction
    public void transferApplication(int candidateId, int jobId) {

        if (candidateId <= 0 || jobId <= 0) {
            throw new IllegalArgumentException(
                    "Candidate ID and Job ID must be positive."
            );
        }

        String sql =
                "INSERT INTO applications (candidate_id, job_id) "
                + "VALUES (?, ?)";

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

                int rows = statement.executeUpdate();

                if (rows > 0) {

                    connection.commit();

                    System.out.println(
                            "Application submitted successfully."
                    );
                } else {
                    connection.rollback();

                    System.out.println(
                            "Application could not be submitted."
                    );
                }

            } catch (SQLException e) {

                try {
                    connection.rollback();

                    System.out.println(
                            "Transaction rolled back."
                    );

                } catch (SQLException rollbackError) {
                    e.addSuppressed(rollbackError);
                }

                throw e;
            }

        } catch (SQLException e) {

            System.out.println(
                    "Transaction Error: " + e.getMessage()
            );
        }
    }

    public static void main(String[] args) {

        System.out.println(
                "Transaction Demo is ready."
        );

        System.out.println(
                "Call transferApplication(candidateId, jobId) "
                + "to demonstrate transaction handling."
        );
    }
}