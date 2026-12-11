import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.Scanner;

public class ResumeDAOTest {

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter registered user's email: ");
        String email = scanner.nextLine().trim();

        if (email.isEmpty()
                || !email.matches("^[A-Za-z0-9+_.-]+@[A-Za-z0-9.-]+$")) {

            System.out.println("Please enter a valid email address.");
            return;
        }

        try {
            int userId = findUserId(email);

            if (userId == -1) {
                System.out.println(
                        "User not found. Please register first."
                );
                return;
            }

            ResumeDAO resumeDAO = new ResumeDAO();

            int resumeId = resumeDAO.saveResume(
                    userId,
                    "Test Candidate",
                    email,
                    "BE Computer Science",
                    "Fresher",
                    "Java, HTML, CSS, MySQL"
            );

            if (resumeId > 0) {
                System.out.println(
                        "Resume saved successfully!"
                );

                System.out.println(
                        "Generated Resume ID: " + resumeId
                );

            } else {
                System.out.println(
                        "Resume could not be saved."
                );
            }

        } catch (SQLException e) {

            System.out.println(
                    "Database operation failed: " + e.getMessage()
            );

        }
    }

    // Find registered user's ID
    private static int findUserId(String email)
            throws SQLException {

        String sql = "SELECT user_id FROM users WHERE email = ?";

        try (
                Connection connection = DBConnection.getConnection();
                PreparedStatement statement =
                        connection.prepareStatement(sql)
        ) {

            statement.setString(1, email);

            try (ResultSet result = statement.executeQuery()) {

                if (result.next()) {
                    return result.getInt("user_id");
                }
            }
        }

        return -1;
    }
}