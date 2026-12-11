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
                    "pending",
                    "accepted",
                    "rejected",
                    "interview"
            ));

    // Apply for a job.
    public void applyForJob(int candidateId, int jobId) {

        if (candidateId <= 0 || jobId <= 0) {
            System.out.println("Invalid candidate ID or job ID.");
            return;
        }

        String sql =
                "INSERT INTO applications (candidate_id, job_id) "
                + "VALUES (?, ?)";

        try (Connection connection = JDBCConnection.getConnection()) {

            if (connection == null) {
                System.out.println("Database connection unavailable.");
                return;
            }

            try (PreparedStatement statement =
                    connection.prepareStatement(sql)) {

                statement.setInt(1, candidateId);
                statement.setInt(2, jobId);

                int rows = statement.executeUpdate();

                if (rows > 0) {
                    System.out.println(
                            "Job application submitted successfully."
                    );
                }
            }

        } catch (SQLException e) {
            System.out.println("Application Error: " + e.getMessage());
        }
    }

    // Display all applications.
    public void displayApplications() {

        String sql =
                "SELECT a.id, c.name, j.job_title, "
                + "a.application_date, a.status "
                + "FROM applications a "
                + "JOIN candidates c ON a.candidate_id = c.id "
                + "JOIN jobs j ON a.job_id = j.id "
                + "ORDER BY a.application_date DESC";

        try (Connection connection = JDBCConnection.getConnection()) {

            if (connection == null) {
                System.out.println("Database connection unavailable.");
                return;
            }

            try (PreparedStatement statement =
                    connection.prepareStatement(sql);
                 ResultSet result = statement.executeQuery()) {

                boolean found = false;

                while (result.next()) {

                    found = true;

                    System.out.println("\nApplication ID: "
                            + result.getInt("id"));

                    System.out.println("Candidate: "
                            + result.getString("name"));

                    System.out.println("Job: "
                            + result.getString("job_title"));

                    System.out.println("Date: "
                            + result.getTimestamp("application_date"));

                    System.out.println("Status: "
                            + result.getString("status"));
                }

                if (!found) {
                    System.out.println("No applications found.");
                }
            }

        } catch (SQLException e) {
            System.out.println("Display Error: " + e.getMessage());
        }
    }

    // Update application status.
    public void updateApplicationStatus(
            int applicationId,
            String status) {

        if (applicationId <= 0) {
            System.out.println("Invalid application ID.");
            return;
        }

        if (status == null || status.trim().isEmpty()) {
            System.out.println("Application status cannot be empty.");
            return;
        }

        String normalizedStatus =
                status.trim().toLowerCase(Locale.ROOT);

        if (!VALID_STATUSES.contains(normalizedStatus)) {
            System.out.println(
                    "Invalid status. Use Pending, Accepted, "
                    + "Rejected, or Interview."
            );
            return;
        }

        normalizedStatus =
                normalizedStatus.substring(0, 1).toUpperCase(Locale.ROOT)
                + normalizedStatus.substring(1);

        String sql =
                "UPDATE applications SET status = ? WHERE id = ?";

        try (Connection connection = JDBCConnection.getConnection()) {

            if (connection == null) {
                System.out.println("Database connection unavailable.");
                return;
            }

            try (PreparedStatement statement =
                    connection.prepareStatement(sql)) {

                statement.setString(1, normalizedStatus);
                statement.setInt(2, applicationId);

                int rows = statement.executeUpdate();

                if (rows > 0) {
                    System.out.println(
                            "Application status updated successfully."
                    );
                } else {
                    System.out.println("Application not found.");
                }
            }

        } catch (SQLException e) {
            System.out.println("Update Error: " + e.getMessage());
        }
    }
}