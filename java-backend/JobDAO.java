
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class JobDAO {

    // Save a new job
    public int saveJob(
            String jobTitle,
            String companyName,
            String requiredSkills) throws SQLException {

        String sql = "INSERT INTO jobs "
                + "(job_title, company_name, required_skills) "
                + "VALUES (?, ?, ?)";

        try (Connection connection = DBConnection.getConnection();
             PreparedStatement statement =
                     connection.prepareStatement(
                             sql,
                             PreparedStatement.RETURN_GENERATED_KEYS)) {

            statement.setString(1, jobTitle);
            statement.setString(2, companyName);
            statement.setString(3, requiredSkills);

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

    // Retrieve all saved jobs
    public List<String[]> getAllJobs() throws SQLException {

        List<String[]> jobs = new ArrayList<>();

        String sql = "SELECT job_id, job_title, company_name, "
                + "required_skills FROM jobs ORDER BY job_id DESC";

        try (Connection connection = DBConnection.getConnection();
             PreparedStatement statement =
                     connection.prepareStatement(sql);
             ResultSet result = statement.executeQuery()) {

            while (result.next()) {

                String[] job = {
                    String.valueOf(result.getInt("job_id")),
                    result.getString("job_title"),
                    result.getString("company_name"),
                    result.getString("required_skills")
                };

                jobs.add(job);
            }
        }

        return jobs;
    }
}
