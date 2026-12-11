package database;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class CandidateDAO {

    public void addCandidate(String name, String email, String skills) {

        String sql = "INSERT INTO candidates (name, email, skills) VALUES (?, ?, ?)";

        try (
            Connection connection = JDBCConnection.getConnection();
            PreparedStatement statement = connection.prepareStatement(sql)
        ) {

            if (connection == null) {
                System.out.println("Database connection unavailable.");
                return;
            }

            statement.setString(1, name);
            statement.setString(2, email);
            statement.setString(3, skills);

            statement.executeUpdate();

            System.out.println("Candidate added successfully.");

        } catch (SQLException | NullPointerException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }

    public void displayCandidates() {

        String sql = "SELECT * FROM candidates";

        try (
            Connection connection = JDBCConnection.getConnection();
            PreparedStatement statement = connection.prepareStatement(sql)
        ) {

            if (connection == null) {
                System.out.println("Database connection unavailable.");
                return;
            }

            try (ResultSet result = statement.executeQuery()) {

                while (result.next()) {
                    System.out.println("\nCandidate ID: " + result.getInt("id"));
                    System.out.println("Name: " + result.getString("name"));
                    System.out.println("Email: " + result.getString("email"));
                    System.out.println("Skills: " + result.getString("skills"));
                }
            }

        } catch (SQLException | NullPointerException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }

    public static void main(String[] args) {

        CandidateDAO dao = new CandidateDAO();

        dao.addCandidate(
            "Vaibhav",
            "vaibhav@gmail.com",
            "Java, Python, SQL"
        );

        dao.displayCandidates();
    }
}