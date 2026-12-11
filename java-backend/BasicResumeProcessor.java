public class BasicResumeProcessor implements ResumeProcessor {

    @Override
    public void processResume(Resume resume) {

        System.out.println("\n===== RESUME PROCESSING =====");

        validateResume(resume);
        extractSkills(resume);

        System.out.println("Resume processing completed.");
    }

    @Override
    public void validateResume(Resume resume) {

        if (resume == null) {
            throw new IllegalArgumentException(
                "Resume cannot be null."
            );
        }

        if (resume.getName() == null ||
            resume.getName().trim().isEmpty()) {

            throw new IllegalArgumentException(
                "Candidate name is required."
            );
        }

        if (resume.getEmail() == null ||
            !resume.getEmail().contains("@")) {

            throw new IllegalArgumentException(
                "Valid email is required."
            );
        }

        System.out.println("Resume validation successful.");
    }

    @Override
    public void extractSkills(Resume resume) {

        String skills = resume.getSkills();

        if (skills == null || skills.trim().isEmpty()) {
            System.out.println("No skills found.");
            return;
        }

        String[] skillList = skills.split(",");

        System.out.println("\nExtracted Skills:");

        for (String skill : skillList) {
            System.out.println("- " + skill.trim());
        }
    }
}