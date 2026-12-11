
import java.sql.SQLException;

public class MatchService {

    private final SkillMatcher skillMatcher;
    private final MatchResultDAO matchResultDAO;

    public MatchService() {
        skillMatcher = new SkillMatcher();
        matchResultDAO = new MatchResultDAO();
    }

    public int matchAndSave(
            int resumeId,
            int jobId,
            Resume resume,
            Job job
    ) throws SQLException {

        // Compare resume skills with job requirements
        SkillMatcher.MatchResult result =
                skillMatcher.compareSkills(resume, job);

        // Convert matched and missing skills into text
        String matchedSkills =
                String.join(", ", result.getMatchedSkills());

        String missingSkills =
                String.join(", ", result.getMissingSkills());

        // Save result in MySQL
        int resultId = matchResultDAO.saveMatchResult(
                resumeId,
                jobId,
                matchedSkills,
                missingSkills,
                result.getPercentage()
        );

        if (resultId != -1) {
            System.out.println(
                    "Match result saved successfully!"
            );
            System.out.println("Result ID: " + resultId);
        } else {
            System.out.println(
                    "Failed to save match result."
            );
        }

        return resultId;
    }
}
