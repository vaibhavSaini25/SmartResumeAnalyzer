package database;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class JobSearchDAO {

    public void searchJobsBySkill(String skill) {

        String sql =
            "SELECT * FROM jobs WHERE required_skills LIKE ?";

        Connection connection = JDBCConnection.getConnection();

        if (connection == null) {
            System.out.println("Database connection unavailable.");
            return;
        }

        try (
            connection;
            PreparedStatement statement = connection.prepareStatement(sql)
        ) {

            statement.setString(1, "%" + skill + "%");

            try (ResultSet result = statement.executeQuery()) {

                boolean found = false;

                while (result.next()) {

                    found = true;

                    System.out.println("\nJob ID: " + result.getInt("id"));
                    System.out.println("Title: " + result.getString("job_title"));
                    System.out.println("Required Skills: "
                            + result.getString("required_skills"));
                    System.out.println("Salary: "
                            + result.getDouble("salary"));
                }

                if (!found) {
                    System.out.println("No matching jobs found.");
                }
            }

        } catch (SQLException e) {
            System.out.println("Search Error: " + e.getMessage());
        }
    }

    public static void main(String[] args) {

        JobSearchDAO dao = new JobSearchDAO();

        dao.searchJobsBySkill("Java");
    }
}