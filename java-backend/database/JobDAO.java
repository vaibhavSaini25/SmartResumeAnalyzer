package database;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class JobDAO {

    // Add a job to the database.
    public void addJob(String title, String skills, double salary) {

        if (title == null || title.trim().isEmpty()
                || skills == null || skills.trim().isEmpty()
                || !Double.isFinite(salary) || salary < 0) {

            System.out.println("Invalid job details.");
            return;
        }

        String sql =
                "INSERT INTO jobs (job_title, required_skills, salary) "
                + "VALUES (?, ?, ?)";

        try (Connection connection = JDBCConnection.getConnection()) {

            if (connection == null) {
                System.out.println("Database connection unavailable.");
                return;
            }

            try (PreparedStatement statement =
                    connection.prepareStatement(sql)) {

                statement.setString(1, title.trim());
                statement.setString(2, skills.trim());
                statement.setDouble(3, salary);

                int rows = statement.executeUpdate();

                if (rows > 0) {
                    System.out.println("Job added successfully.");
                }
            }

        } catch (SQLException e) {
            System.out.println("Error adding job: " + e.getMessage());
        }
    }

    // Display all jobs.
    public void displayJobs() {

        String sql =
                "SELECT id, job_title, required_skills, salary "
                + "FROM jobs ORDER BY id DESC";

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

                    System.out.println("\nJob ID: "
                            + result.getInt("id"));

                    System.out.println("Title: "
                            + result.getString("job_title"));

                    System.out.println("Required Skills: "
                            + result.getString("required_skills"));

                    System.out.println("Salary: "
                            + result.getDouble("salary"));

                    System.out.println("--------------------------------");
                }

                if (!found) {
                    System.out.println("No jobs found.");
                }
            }

        } catch (SQLException e) {
            System.out.println("Error displaying jobs: " + e.getMessage());
        }
    }

    public static void main(String[] args) {

        JobDAO dao = new JobDAO();
        dao.displayJobs();
    }
}