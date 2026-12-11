import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class ResumePatternValidationDemo {

    public static void main(String[] args) {

        String email = "vaibhav@example.com";
        String phone = "+919876543210";
        String candidateName = "Vaibhav Kumar";

        // Email Validation
        String emailRegex =
                "^[A-Za-z0-9._%+-]+@[A-Za-z0-9.-]+\\.[A-Za-z]{2,}$";

        boolean validEmail = Pattern.compile(emailRegex)
                .matcher(email.trim())
                .matches();

        System.out.println("Valid Email: " + validEmail);

        // Phone Validation
        String phoneRegex = "^\\+?[0-9]{10,15}$";

        boolean validPhone = Pattern.compile(phoneRegex)
                .matcher(phone.replaceAll("[\\s-]", ""))
                .matches();

        System.out.println("Valid Phone: " + validPhone);

        // Name Validation
        String nameRegex =
                "^[A-Za-z]+(?:[ '-][A-Za-z]+)*$";

        boolean validName = Pattern.compile(nameRegex)
                .matcher(candidateName.trim())
                .matches();

        System.out.println("Valid Name: " + validName);

        // Extract Skills
        String resumeText =
                "Skills: Java, Python, SQL, React, JavaScript";

        Pattern skillPattern = Pattern.compile(
                "\\b(JavaScript|Java|Python|SQL|React)\\b",
                Pattern.CASE_INSENSITIVE
        );

        Matcher skillMatcher = skillPattern.matcher(resumeText);

        System.out.println("\nExtracted Skills:");

        while (skillMatcher.find()) {
            System.out.println(skillMatcher.group());
        }
    }
}