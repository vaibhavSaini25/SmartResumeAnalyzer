import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class MatchResultDAO {

    // Save match result
    public int saveMatchResult(
            int resumeId,
            int jobId,
            String matchedSkills,
            String missingSkills,
            double percentage) throws SQLException {

        // Validate resume ID
        if (resumeId <= 0) {
            throw new IllegalArgumentException(
                    "Resume ID must be positive."
            );
        }

        // Validate job ID
        if (jobId <= 0) {
            throw new IllegalArgumentException(
                    "Job ID must be positive."
            );
        }

        // Validate match percentage
        if (!Double.isFinite(percentage)
                || percentage < 0
                || percentage > 100) {

            throw new IllegalArgumentException(
                    "Match percentage must be between 0 and 100."
            );
        }

        String sql = "INSERT INTO match_results "
                + "(resume_id, job_id, matched_skills, "
                + "missing_skills, percentage) "
                + "VALUES (?, ?, ?, ?, ?)";

        try (
                Connection connection = DBConnection.getConnection();
                PreparedStatement statement =
                        connection.prepareStatement(
                                sql,
                                PreparedStatement.RETURN_GENERATED_KEYS
                        )
        ) {

            statement.setInt(1, resumeId);
            statement.setInt(2, jobId);

            statement.setString(
                    3,
                    matchedSkills == null ? "" : matchedSkills.trim()
            );

            statement.setString(
                    4,
                    missingSkills == null ? "" : missingSkills.trim()
            );

            statement.setDouble(5, percentage);

            int rowsInserted = statement.executeUpdate();

            if (rowsInserted != 1) {
                return -1;
            }

            // Retrieve generated result ID
            try (ResultSet result = statement.getGeneratedKeys()) {

                if (result.next()) {
                    return result.getInt(1);
                }
            }

            return -1;

        }
    }
}