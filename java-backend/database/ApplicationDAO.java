package database;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.Arrays;
import java.util.HashSet;
import java.util.Locale;
import java.util.Set;

public class ApplicationDAO {

    private static final Set<String> VALID_STATUSES =
            new HashSet<>(Arrays.asList(
                    "PENDING",
                    "UNDER_REVIEW",
                    "SHORTLISTED",
                    "ACCEPTED",
                    "REJECTED"
            ));

    // Validate candidate and job IDs
    private void validateIds(int candidateId, int jobId) {

        if (candidateId <= 0 || jobId <= 0) {
            throw new IllegalArgumentException(
                    "Candidate ID and Job ID must be positive."
            );
        }
    }

    // Validate application status
    private String validateStatus(String status) {

        if (status == null || status.trim().isEmpty()) {
            throw new IllegalArgumentException(
                    "Application status cannot be empty."
            );
        }

        String normalizedStatus =
                status.trim().toUpperCase(Locale.ROOT);

        if (!VALID_STATUSES.contains(normalizedStatus)) {
            throw new IllegalArgumentException(
                    "Invalid status. Allowed statuses: "
                    + VALID_STATUSES
            );
        }

        return normalizedStatus;
    }

    // Apply for a job
    public void applyForJob(int candidateId, int jobId) {

        validateIds(candidateId, jobId);

        String sql =
                "INSERT INTO applications (candidate_id, job_id) "
                + "VALUES (?, ?)";

        Connection connection = JDBCConnection.getConnection();

        if (connection == null) {
            System.out.println("Database connection unavailable.");
            return;
        }

        try (
                connection;
                PreparedStatement statement =
                        connection.prepareStatement(sql)
        ) {

            statement.setInt(1, candidateId);
            statement.setInt(2, jobId);

            int rows = statement.executeUpdate();

            if (rows > 0) {
                System.out.println(
                        "Job application submitted successfully."
                );
            }

        } catch (SQLException e) {

            System.out.println(
                    "Application Error: " + e.getMessage()
            );
        }
    }

    // Display all applications
    public void displayApplications() {

        String sql =
                "SELECT a.id, c.name, j.job_title, "
                + "a.application_date, a.status "
                + "FROM applications a "
                + "JOIN candidates c ON a.candidate_id = c.id "
                + "JOIN jobs j ON a.job_id = j.id "
                + "ORDER BY a.application_date DESC";

        Connection connection = JDBCConnection.getConnection();

        if (connection == null) {
            System.out.println("Database connection unavailable.");
            return;
        }

        try (
                connection;
                PreparedStatement statement =
                        connection.prepareStatement(sql);
                ResultSet result = statement.executeQuery()
        ) {

            boolean found = false;

            System.out.println("\n===== JOB APPLICATIONS =====");

            while (result.next()) {

                found = true;

                System.out.println(
                        "\nApplication ID: "
                        + result.getInt("id")
                );

                System.out.println(
                        "Candidate: "
                        + result.getString("name")
                );

                System.out.println(
                        "Job: "
                        + result.getString("job_title")
                );

                System.out.println(
                        "Date: "
                        + result.getTimestamp("application_date")
                );

                System.out.println(
                        "Status: "
                        + result.getString("status")
                );
            }

            if (!found) {
                System.out.println("No applications found.");
            }

        } catch (SQLException e) {

            System.out.println(
                    "Display Error: " + e.getMessage()
            );
        }
    }

    // Update application status
    public void updateApplicationStatus(
            int applicationId,
            String status) {

        if (applicationId <= 0) {
            throw new IllegalArgumentException(
                    "Application ID must be positive."
            );
        }

        String validStatus = validateStatus(status);

        String sql =
                "UPDATE applications SET status = ? WHERE id = ?";

        Connection connection = JDBCConnection.getConnection();

        if (connection == null) {
            System.out.println("Database connection unavailable.");
            return;
        }

        try (
                connection;
                PreparedStatement statement =
                        connection.prepareStatement(sql)
        ) {

            statement.setString(1, validStatus);
            statement.setInt(2, applicationId);

            int rows = statement.executeUpdate();

            if (rows > 0) {
                System.out.println(
                        "Application status updated successfully."
                );
            } else {
                System.out.println("Application not found.");
            }

        } catch (SQLException e) {

            System.out.println(
                    "Update Error: " + e.getMessage()
            );
        }
    }
}