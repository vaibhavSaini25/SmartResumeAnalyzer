
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class MatchResultDAO {

    public int saveMatchResult(
            int resumeId,
            int jobId,
            String matchedSkills,
            String missingSkills,
            double percentage) throws SQLException {

        String sql = "INSERT INTO match_results "
                + "(resume_id, job_id, matched_skills, "
                + "missing_skills, percentage) "
                + "VALUES (?, ?, ?, ?, ?)";

        try (Connection connection = DBConnection.getConnection();
             PreparedStatement statement =
                     connection.prepareStatement(
                             sql,
                             PreparedStatement.RETURN_GENERATED_KEYS)) {

            statement.setInt(1, resumeId);
            statement.setInt(2, jobId);
            statement.setString(3, matchedSkills);
            statement.setString(4, missingSkills);
            statement.setDouble(5, percentage);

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
}
