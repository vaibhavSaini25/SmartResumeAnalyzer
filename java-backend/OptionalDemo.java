import java.util.Optional;

public class OptionalDemo {

    public static void main(String[] args) {

        String candidateEmail = "vaibhav@example.com";

        Optional<String> email =
            Optional.ofNullable(candidateEmail);

        // Checking Value
        if (email.isPresent()) {
            System.out.println("Email: " + email.get());
        }

        // Default Value
        String defaultEmail =
            email.orElse("Email Not Available");

        System.out.println("Default Email: " + defaultEmail);

        // Empty Optional
        Optional<String> emptyEmail = Optional.empty();

        System.out.println(
            "Email Available: " + emptyEmail.isPresent()
        );

        // If Present
        emptyEmail.ifPresent(
            value -> System.out.println("Email: " + value)
        );

        // Using orElse
        String result =
            emptyEmail.orElse("No Email Found");

        System.out.println("Result: " + result);
    }
}