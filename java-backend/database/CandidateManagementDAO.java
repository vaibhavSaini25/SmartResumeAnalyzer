package database;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class CandidateManagementDAO {

    public void updateCandidate(int id, String name, String email, String skills) {

        String sql = "UPDATE candidates SET name=?, email=?, skills=? WHERE id=?";

        Connection connection = JDBCConnection.getConnection();

        if (connection == null) {
            System.out.println("Database connection unavailable.");
            return;
        }

        try (
            connection;
            PreparedStatement statement = connection.prepareStatement(sql)
        ) {

            statement.setString(1, name);
            statement.setString(2, email);
            statement.setString(3, skills);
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

    public void deleteCandidate(int id) {

        String sql = "DELETE FROM candidates WHERE id=?";

        Connection connection = JDBCConnection.getConnection();

        if (connection == null) {
            System.out.println("Database connection unavailable.");
            return;
        }

        try (
            connection;
            PreparedStatement statement = connection.prepareStatement(sql)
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

    public void searchCandidate(int id) {

        String sql = "SELECT * FROM candidates WHERE id=?";

        Connection connection = JDBCConnection.getConnection();

        if (connection == null) {
            System.out.println("Database connection unavailable.");
            return;
        }

        try (
            connection;
            PreparedStatement statement = connection.prepareStatement(sql)
        ) {

            statement.setInt(1, id);

            try (ResultSet result = statement.executeQuery()) {

                if (result.next()) {
                    System.out.println("Candidate ID: " + result.getInt("id"));
                    System.out.println("Name: " + result.getString("name"));
                    System.out.println("Email: " + result.getString("email"));
                    System.out.println("Skills: " + result.getString("skills"));
                } else {
                    System.out.println("Candidate not found.");
                }
            }

        } catch (SQLException e) {
            System.out.println("Search Error: " + e.getMessage());
        }
    }

    public static void main(String[] args) {

        CandidateManagementDAO manager = new CandidateManagementDAO();

        manager.searchCandidate(101);

        manager.updateCandidate(
            101,
            "Vaibhav",
            "vaibhav@gmail.com",
            "Java, Python, SQL, JDBC"
        );

        manager.searchCandidate(101);

        // Uncomment to delete a candidate:
        // manager.deleteCandidate(101);
    }
}