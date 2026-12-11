package database;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class CandidateDAO {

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

    // Add a new candidate
    public void addCandidate(
            String name,
            String email,
            String skills) {

        validateCandidate(name, email, skills);

        String sql =
                "INSERT INTO candidates (name, email, skills) "
                + "VALUES (?, ?, ?)";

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

            int rows = statement.executeUpdate();

            if (rows > 0) {
                System.out.println(
                        "Candidate added successfully."
                );
            }

        } catch (SQLException e) {

            System.out.println(
                    "Candidate Insertion Error: " + e.getMessage()
            );
        }
    }

    // Display all candidates
    public void displayCandidates() {

        String sql =
                "SELECT * FROM candidates ORDER BY id ASC";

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

            System.out.println("\n===== CANDIDATE DETAILS =====");

            while (result.next()) {

                found = true;

                System.out.println(
                        "\nCandidate ID: " + result.getInt("id")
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
            }

            if (!found) {
                System.out.println("No candidates found.");
            }

        } catch (SQLException e) {

            System.out.println(
                    "Candidate Display Error: " + e.getMessage()
            );
        }
    }

    public static void main(String[] args) {

        CandidateDAO dao = new CandidateDAO();

        // Display existing candidates without inserting duplicates.
        dao.displayCandidates();
    }
}