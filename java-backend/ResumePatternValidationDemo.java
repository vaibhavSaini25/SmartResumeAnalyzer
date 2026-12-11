import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class ResumePatternValidationDemo {

    public static void main(String[] args) {

        String email = "vaibhav@example.com";
        String phone = "9876543210";
        String candidateName = "Vaibhav Kumar";

        // Email Validation
        String emailRegex =
            "^[A-Za-z0-9+_.-]+@[A-Za-z0-9.-]+$";

        Pattern emailPattern = Pattern.compile(emailRegex);
        Matcher emailMatcher = emailPattern.matcher(email);

        System.out.println(
            "Valid Email: " + emailMatcher.matches()
        );

        // Phone Validation
        String phoneRegex = "^[0-9]{10}$";

        Pattern phonePattern = Pattern.compile(phoneRegex);
        Matcher phoneMatcher = phonePattern.matcher(phone);

        System.out.println(
            "Valid Phone: " + phoneMatcher.matches()
        );

        // Name Validation
        String nameRegex = "^[A-Za-z ]+$";

        Pattern namePattern = Pattern.compile(nameRegex);
        Matcher nameMatcher = namePattern.matcher(candidateName);

        System.out.println(
            "Valid Name: " + nameMatcher.matches()
        );

        // Extract Skills
        String resumeText =
            "Skills: Java, Python, SQL, React";

        Pattern skillPattern =
            Pattern.compile("Java|Python|SQL|React");

        Matcher skillMatcher =
            skillPattern.matcher(resumeText);

        System.out.println("\nExtracted Skills:");

        while (skillMatcher.find()) {
            System.out.println(skillMatcher.group());
        }
    }
}