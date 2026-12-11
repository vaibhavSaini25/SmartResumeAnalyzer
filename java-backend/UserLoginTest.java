import java.sql.SQLException;
import java.util.Arrays;
import java.util.Scanner;
import java.io.Console;

public class UserLoginTest {

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);
        char[] password = null;

        try {

            System.out.print("Enter registered email: ");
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
                    + "Run this program in a regular terminal."
                );
                return;
            }

            password = console.readPassword("Enter password: ");

            if (password == null || password.length == 0) {
                System.out.println("Password cannot be empty.");
                return;
            }

            UserDAO userDAO = new UserDAO();

            boolean loginSuccessful =
                    userDAO.loginUser(email, password);

            if (loginSuccessful) {
                System.out.println("Login Successful!");
            } else {
                System.out.println("Invalid email or password.");
            }

        } catch (SQLException e) {

            System.out.println(
                "Login failed due to a database error."
            );

        } catch (Exception e) {

            System.out.println(
                "An unexpected error occurred: " + e.getMessage()
            );

        } finally {

            if (password != null) {
                Arrays.fill(password, '\0');
            }

            scanner.close();
        }
    }
}