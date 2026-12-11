import java.sql.SQLException;
import java.util.Arrays;
import java.util.Scanner;

public class UserLoginTest {

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);
        char[] password = null;

        try {
            System.out.print("Enter registered email: ");
            String email = scanner.nextLine().trim();

            if (email.isEmpty()) {
                System.out.println("Email cannot be empty.");
                return;
            }

            if (System.console() != null) {

                password = System.console().readPassword(
                        "Enter password: ");

            } else {

                System.out.print("Enter password: ");
                password = scanner.nextLine().toCharArray();

            }

            if (password.length == 0) {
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

            System.out.println("Login failed due to a database error.");
            e.printStackTrace();

        } finally {

            if (password != null) {
                Arrays.fill(password, '\0');
            }

            scanner.close();
        }
    }
}