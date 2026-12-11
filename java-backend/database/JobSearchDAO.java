package database;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class JobSearchDAO {

    // Search jobs by required skill
    public void searchJobsBySkill(String skill) {

        if (skill == null || skill.trim().isEmpty()) {
            System.out.println("Please enter a valid skill.");
            return;
        }

        String searchSkill = skill.trim();

        String sql =
                "SELECT * FROM jobs "
                + "WHERE LOWER(required_skills) LIKE LOWER(?) "
                + "ORDER BY id ASC";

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

            statement.setString(1, "%" + searchSkill + "%");

            try (ResultSet result = statement.executeQuery()) {

                boolean found = false;

                System.out.println("\n===== JOB SEARCH RESULTS =====");

                while (result.next()) {

                    found = true;

                    System.out.println(
                            "\nJob ID: " + result.getInt("id")
                    );

                    System.out.println(
                            "Title: " + result.getString("job_title")
                    );

                    System.out.println(
                            "Required Skills: "
                            + result.getString("required_skills")
                    );

                    System.out.println(
                            "Salary: " + result.getDouble("salary")
                    );
                }

                if (!found) {
                    System.out.println("No matching jobs found.");
                }
            }

        } catch (SQLException e) {

            System.out.println(
                    "Search Error: " + e.getMessage()
            );
        }
    }
}