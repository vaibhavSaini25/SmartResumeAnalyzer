package database;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class JobDAO {

    public void addJob(String title, String skills, double salary) {

        String sql = "INSERT INTO jobs (job_title, required_skills, salary) VALUES (?, ?, ?)";

        Connection connection = JDBCConnection.getConnection();

        if (connection == null) {
            System.out.println("Database connection unavailable.");
            return;
        }

        try (
            connection;
            PreparedStatement statement = connection.prepareStatement(sql)
        ) {

            statement.setString(1, title);
            statement.setString(2, skills);
            statement.setDouble(3, salary);

            statement.executeUpdate();

            System.out.println("Job added successfully.");

        } catch (SQLException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }

    public void displayJobs() {

        String sql = "SELECT * FROM jobs";

        Connection connection = JDBCConnection.getConnection();

        if (connection == null) {
            System.out.println("Database connection unavailable.");
            return;
        }

        try (
            connection;
            PreparedStatement statement = connection.prepareStatement(sql);
            ResultSet result = statement.executeQuery()
        ) {

            while (result.next()) {

                System.out.println("\nJob ID: " + result.getInt("id"));
                System.out.println("Title: " + result.getString("job_title"));
                System.out.println("Required Skills: " + result.getString("required_skills"));
                System.out.println("Salary: " + result.getDouble("salary"));
            }

        } catch (SQLException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }

    public static void main(String[] args) {

        JobDAO dao = new JobDAO();

        dao.addJob(
            "Java Developer",
            "Java, SQL, Spring Boot",
            500000
        );

        dao.displayJobs();
    }
}