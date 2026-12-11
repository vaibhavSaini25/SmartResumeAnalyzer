import java.util.regex.Pattern;

public class ResumeValidator {

    // Validate candidate name
    public boolean validateName(String name) {

        if (name == null || name.trim().isEmpty()) {
            return false;
        }

        String nameRegex = "^[\\p{L}][\\p{L} .'-]*$";

        return name.trim().matches(nameRegex);
    }

    // Validate email address
    public boolean validateEmail(String email) {

        if (email == null || email.trim().isEmpty()) {
            return false;
        }

        String emailRegex =
                "^[A-Za-z0-9+_.-]+@[A-Za-z0-9.-]+\\.[A-Za-z]{2,}$";

        return Pattern.matches(emailRegex, email.trim());
    }

    // Validate skills
    public boolean validateSkills(String skills) {

        if (skills == null || skills.trim().isEmpty()) {
            return false;
        }

        String[] skillArray = skills.split(",");

        for (String skill : skillArray) {

            if (!skill.trim().isEmpty()) {
                return true;
            }
        }

        return false;
    }

    // Validate complete resume
    public void validateResume(Resume resume) {

        if (resume == null) {
            throw new IllegalArgumentException(
                    "Resume cannot be null."
            );
        }

        if (!validateName(resume.getName())) {
            throw new IllegalArgumentException(
                    "Invalid candidate name."
            );
        }

        if (!validateEmail(resume.getEmail())) {
            throw new IllegalArgumentException(
                    "Invalid email address."
            );
        }

        if (!validateSkills(resume.getSkills())) {
            throw new IllegalArgumentException(
                    "Valid skills are required."
            );
        }

        System.out.println("Resume validation successful.");
    }

    // Main method
    public static void main(String[] args) {

        Resume resume = new Resume(
                "Vaibhav",
                "vaibhav@gmail.com",
                "Java, Python, SQL"
        );

        ResumeValidator validator = new ResumeValidator();

        try {

            validator.validateResume(resume);

        } catch (IllegalArgumentException e) {

            System.out.println(
                    "Validation Error: " + e.getMessage()
            );
        }
    }
}