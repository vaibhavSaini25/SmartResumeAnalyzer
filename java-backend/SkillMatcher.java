import java.util.Set;
import java.util.TreeSet;
import java.util.List;
import java.util.Arrays;
import java.util.Locale;
import java.util.Collections;

public class SkillMatcher {

    // Compare skills using Resume and Job objects
    public MatchResult compareSkills(Resume resume, Job job) {

        if (resume == null || job == null) {
            throw new IllegalArgumentException(
                    "Resume and Job cannot be null."
            );
        }

        List<String> resumeSkillList = Arrays.asList(
                resume.getSkills() == null
                        ? new String[0]
                        : resume.getSkills().split(",")
        );

        List<String> requiredSkillList = Arrays.asList(
                job.getRequiredSkills() == null
                        ? new String[0]
                        : job.getRequiredSkills().split(",")
        );

        MatchResult result = compareSkillLists(
                resumeSkillList,
                requiredSkillList
        );

        displayResult(result);

        return result;
    }

    // Compare two lists of skills
    public MatchResult compareSkillLists(
            List<String> resumeSkillList,
            List<String> requiredSkillList) {

        Set<String> resumeSkills = normalizeSkills(resumeSkillList);
        Set<String> requiredSkills = normalizeSkills(requiredSkillList);

        // Find matched skills
        Set<String> matchedSkills = new TreeSet<>(resumeSkills);
        matchedSkills.retainAll(requiredSkills);

        // Find missing skills
        Set<String> missingSkills = new TreeSet<>(requiredSkills);
        missingSkills.removeAll(resumeSkills);

        // Calculate matching percentage
        int percentage = 0;

        if (!requiredSkills.isEmpty()) {
            percentage = (int) Math.round(
                    (double) matchedSkills.size()
                            / requiredSkills.size() * 100
            );
        }

        return new MatchResult(
                matchedSkills,
                missingSkills,
                percentage
        );
    }

    // Normalize skills for consistent comparison
    private Set<String> normalizeSkills(List<String> skills) {

        Set<String> normalizedSkills = new TreeSet<>();

        if (skills == null) {
            return normalizedSkills;
        }

        for (String skill : skills) {

            if (skill != null && !skill.trim().isEmpty()) {
                normalizedSkills.add(
                        skill.trim().toLowerCase(Locale.ROOT)
                );
            }
        }

        return normalizedSkills;
    }

    // Display matching report
    public void displayResult(MatchResult result) {

        if (result == null) {
            System.out.println("No matching result available.");
            return;
        }

        System.out.println("\n===== SKILL MATCHING REPORT =====");

        System.out.println(
                "Matched Skills: " + result.getMatchedSkills()
        );

        System.out.println(
                "Missing Skills: " + result.getMissingSkills()
        );

        System.out.println(
                "Match Percentage: " + result.getPercentage() + "%"
        );
    }

    // Store the matching result
    public static class MatchResult {

        private final Set<String> matchedSkills;
        private final Set<String> missingSkills;
        private final int percentage;

        public MatchResult(
                Set<String> matchedSkills,
                Set<String> missingSkills,
                int percentage) {

            if (percentage < 0 || percentage > 100) {
                throw new IllegalArgumentException(
                        "Percentage must be between 0 and 100."
                );
            }

            this.matchedSkills = Collections.unmodifiableSet(
                    matchedSkills == null
                            ? new TreeSet<>()
                            : new TreeSet<>(matchedSkills)
            );

            this.missingSkills = Collections.unmodifiableSet(
                    missingSkills == null
                            ? new TreeSet<>()
                            : new TreeSet<>(missingSkills)
            );

            this.percentage = percentage;
        }

        public Set<String> getMatchedSkills() {
            return matchedSkills;
        }

        public Set<String> getMissingSkills() {
            return missingSkills;
        }

        public int getPercentage() {
            return percentage;
        }
    }
}