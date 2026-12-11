package database;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class CandidateManagementDAO {

    // Validate candidate ID
    private void validateId(int id) {
        if (id <= 0) {
            throw new IllegalArgumentException(
                    "Candidate ID must be positive."
            );
        }
    }

    // Validate candidate details
    private void validateCandidate(
            String name,
            String email,
            String skills) {

        if (name == null || name.trim().isEmpty()) {
            throw new IllegalArgumentException(
                    "Candidate name cannot be empty."
            );
        }

        if (email == null ||
                !email.trim().matches(
                        "^[A-Za-z0-9+_.-]+@[A-Za-z0-9.-]+\\.[A-Za-z]{2,}$")) {

            throw new IllegalArgumentException(
                    "Please enter a valid email address."
            );
        }

        if (skills == null || skills.trim().isEmpty()) {
            throw new IllegalArgumentException(
                    "Candidate skills cannot be empty."
            );
        }
    }

    // Update candidate
    public void updateCandidate(
            int id,
            String name,
            String email,
            String skills) {

        validateId(id);
        validateCandidate(name, email, skills);

        String sql =
                "UPDATE candidates SET name=?, email=?, skills=? WHERE id=?";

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

            statement.setString(1, name.trim());
            statement.setString(2, email.trim());
            statement.setString(3, skills.trim());
            statement.setInt(4, id);

            int rows = statement.executeUpdate();

            if (rows > 0) {
                System.out.println("Candidate updated successfully.");
            } else {
                System.out.println("Candidate not found.");
            }

        } catch (SQLException e) {
            System.out.println("Update Error: " + e.getMessage());
        }
    }

    // Delete candidate
    public void deleteCandidate(int id) {

        validateId(id);

        String sql = "DELETE FROM candidates WHERE id=?";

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

            statement.setInt(1, id);

            int rows = statement.executeUpdate();

            if (rows > 0) {
                System.out.println("Candidate deleted successfully.");
            } else {
                System.out.println("Candidate not found.");
            }

        } catch (SQLException e) {
            System.out.println("Delete Error: " + e.getMessage());
        }
    }

    // Search candidate
    public void searchCandidate(int id) {

        validateId(id);

        String sql = "SELECT * FROM candidates WHERE id=?";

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

            statement.setInt(1, id);

            try (ResultSet result = statement.executeQuery()) {

                if (result.next()) {

                    System.out.println("\n===== CANDIDATE DETAILS =====");

                    System.out.println(
                            "Candidate ID: " + result.getInt("id")
                    );

                    System.out.println(
                            "Name: " + result.getString("name")
                    );

                    System.out.println(
                            "Email: " + result.getString("email")
                    );

                    System.out.println(
                            "Skills: " + result.getString("skills")
                    );

                } else {
                    System.out.println("Candidate not found.");
                }
            }

        } catch (SQLException e) {
            System.out.println("Search Error: " + e.getMessage());
        }
    }

    public static void main(String[] args) {

        System.out.println(
                "Candidate Management DAO is ready."
        );

        System.out.println(
                "Available operations: Update, Delete and Search."
        );
    }
}