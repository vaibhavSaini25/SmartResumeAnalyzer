import java.sql.SQLException;
import java.util.Arrays;
import java.util.Scanner;
import java.io.Console;

public class UserDAOTest {

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);
        char[] password = null;

        try {

            System.out.print("Enter full name: ");
            String name = scanner.nextLine().trim();

            if (name.isEmpty()) {
                System.out.println("Name cannot be empty.");
                return;
            }

            System.out.print("Enter email: ");
            String email = scanner.nextLine().trim();

            if (email.isEmpty()
                    || !email.matches("^[^\\s@]+@[^\\s@]+\\.[^\\s@]+$")) {

                System.out.println("Enter a valid email address.");
                return;
            }

            Console console = System.console();

            if (console == null) {
                System.out.println(
                    "Hidden password input is unavailable. "
                    + "Run this program directly in the terminal."
                );
                return;
            }

            password = console.readPassword("Enter password: ");

            if (password == null || password.length == 0) {
                System.out.println("Password cannot be empty.");
                return;
            }

            UserDAO userDAO = new UserDAO();

            boolean registered =
                    userDAO.registerUser(name, email, password);

            if (registered) {
                System.out.println(
                    "User registered successfully!"
                );
            } else {
                System.out.println(
                    "Registration was not completed."
                );
            }

        } catch (SQLException e) {

            System.out.println(
                "Registration failed. Please check your "
                + "email or database connection."
            );

        } catch (Exception e) {

            System.out.println(
                "An unexpected error occurred: " + e.getMessage()
            );

        } finally {

            // Clear password from the character array.
            if (password != null) {
                Arrays.fill(password, '\0');
            }

            scanner.close();
        }
    }
}