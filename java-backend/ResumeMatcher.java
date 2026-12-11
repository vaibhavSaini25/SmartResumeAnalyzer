import java.util.HashSet;
import java.util.Locale;
import java.util.Set;

public class ResumeMatcher implements Matchable {

    private Resume resume;
    private String requiredSkills;
    private double matchPercentage;

    // Constructor
    public ResumeMatcher(Resume resume, String requiredSkills) {
        this.resume = resume;
        this.requiredSkills = requiredSkills;
        this.matchPercentage = 0.0;
    }

    // Convert skills into a clean, unique set
    private Set<String> getSkillSet(String skills) {

        Set<String> skillSet = new HashSet<>();

        if (skills == null || skills.trim().isEmpty()) {
            return skillSet;
        }

        String[] skillArray = skills.split(",");

        for (String skill : skillArray) {

            String cleanedSkill = skill.trim().toLowerCase(Locale.ROOT);

            if (!cleanedSkill.isEmpty()) {
                skillSet.add(cleanedSkill);
            }
        }

        return skillSet;
    }

    // Check whether skills match
    @Override
    public boolean matches(String requiredSkills) {

        return calculateMatchPercentage(requiredSkills) > 0;
    }

    // Calculate skill matching percentage
    @Override
    public double calculateMatchPercentage(String requiredSkills) {

        if (resume == null || resume.getSkills() == null) {
            matchPercentage = 0.0;
            return matchPercentage;
        }

        Set<String> candidateSkills = getSkillSet(resume.getSkills());
        Set<String> jobSkills = getSkillSet(requiredSkills);

        if (jobSkills.isEmpty()) {
            matchPercentage = 0.0;
            return matchPercentage;
        }

        int matchedSkills = 0;

        for (String skill : jobSkills) {

            if (candidateSkills.contains(skill)) {
                matchedSkills++;
            }
        }

        matchPercentage =
                (matchedSkills * 100.0) / jobSkills.size();

        return matchPercentage;
    }

    // Display matching result
    @Override
    public void displayMatchResult() {

        System.out.println("\n----- RESUME MATCH RESULT -----");

        if (resume == null) {
            System.out.println("No resume available.");
            return;
        }

        System.out.println("Candidate: " + resume.getName());

        System.out.println("Required Skills: " + requiredSkills);

        System.out.println("Match Percentage: "
                + String.format(Locale.ROOT, "%.2f", matchPercentage) + "%");

        if (matchPercentage >= 70) {
            System.out.println("Result: Excellent Match");
        } else if (matchPercentage >= 40) {
            System.out.println("Result: Average Match");
        } else {
            System.out.println("Result: Low Match");
        }
    }
}