
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class ResumeDAO {

    // Save a new resume
    public int saveResume(
            int userId,
            String name,
            String email,
            String education,
            String experience,
            String skills) throws SQLException {

        String sql = "INSERT INTO resumes "
                + "(user_id, name, email, education, experience, skills) "
                + "VALUES (?, ?, ?, ?, ?, ?)";

        try (Connection connection = DBConnection.getConnection();
             PreparedStatement statement =
                     connection.prepareStatement(
                             sql,
                             PreparedStatement.RETURN_GENERATED_KEYS)) {

            statement.setInt(1, userId);
            statement.setString(2, name);
            statement.setString(3, email);
            statement.setString(4, education);
            statement.setString(5, experience);
            statement.setString(6, skills);

            int rowsInserted = statement.executeUpdate();

            if (rowsInserted == 1) {
                try (ResultSet result = statement.getGeneratedKeys()) {
                    if (result.next()) {
                        return result.getInt(1);
                    }
                }
            }

            return -1;
        }
    }

    // Retrieve the latest resume ID for a user
    public int getLatestResumeId(int userId) throws SQLException {

        String sql = "SELECT resume_id FROM resumes "
                + "WHERE user_id = ? "
                + "ORDER BY resume_id DESC LIMIT 1";

        try (Connection connection = DBConnection.getConnection();
             PreparedStatement statement =
                     connection.prepareStatement(sql)) {

            statement.setInt(1, userId);

            try (ResultSet result = statement.executeQuery()) {
                if (result.next()) {
                    return result.getInt("resume_id");
                }
            }
        }

        return -1;
    }

    // Retrieve the skills from the latest saved resume
    public String getLatestResumeSkills(int userId) throws SQLException {

        String sql = "SELECT skills FROM resumes "
                + "WHERE user_id = ? "
                + "ORDER BY resume_id DESC LIMIT 1";

        try (Connection connection = DBConnection.getConnection();
             PreparedStatement statement =
                     connection.prepareStatement(sql)) {

            statement.setInt(1, userId);

            try (ResultSet result = statement.executeQuery()) {
                if (result.next()) {
                    return result.getString("skills");
                }
            }
        }

        return null;
    }
}
