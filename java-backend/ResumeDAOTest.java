
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.Scanner;

public class ResumeDAOTest {

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter registered user's email: ");
        String email = scanner.nextLine();

        try {
            int userId = -1;

            // Find the registered user's ID.
            String sql = "SELECT user_id FROM users WHERE email = ?";

            try (Connection connection = DBConnection.getConnection();
                 PreparedStatement statement =
                         connection.prepareStatement(sql)) {

                statement.setString(1, email);

                try (ResultSet result = statement.executeQuery()) {
                    if (result.next()) {
                        userId = result.getInt("user_id");
                    }
                }
            }

            if (userId == -1) {
                System.out.println("User not found. Register first.");
                return;
            }

            // Save a sample resume.
            ResumeDAO resumeDAO = new ResumeDAO();

            int resumeId = resumeDAO.saveResume(
                    userId,
                    "Test Candidate",
                    email,
                    "BE Computer Science",
                    "Fresher",
                    "Java, HTML, CSS, MySQL"
            );

            if (resumeId != -1) {
                System.out.println("Resume saved successfully!");
                System.out.println("Resume ID: " + resumeId);
            } else {
                System.out.println("Resume could not be saved.");
            }

        } catch (SQLException e) {
            System.out.println("Database operation failed.");
            e.printStackTrace();

        } finally {
            scanner.close();
        }
    }
}
