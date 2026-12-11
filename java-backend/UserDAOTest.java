import java.sql.SQLException;
import java.util.Arrays;
import java.util.Scanner;

public class UserDAOTest {

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);
        char[] password = null;

        try {
            System.out.print("Enter full name: ");
            String name = scanner.nextLine().trim();

            System.out.print("Enter email: ");
            String email = scanner.nextLine().trim();

            if (name.isEmpty() || email.isEmpty()) {
                System.out.println("Name and email cannot be empty.");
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

            boolean registered =
                    userDAO.registerUser(name, email, password);

            if (registered) {
                System.out.println("User registered successfully!");
            } else {
                System.out.println("Registration unsuccessful.");
            }

        } catch (SQLException e) {

            System.out.println("Registration failed due to a database error.");
            e.printStackTrace();

        } finally {

            if (password != null) {
                Arrays.fill(password, '\0');
            }

            scanner.close();
        }
    }
}