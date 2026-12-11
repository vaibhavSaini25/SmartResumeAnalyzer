
import java.sql.SQLException;
import java.util.Scanner;

public class JobDAOTest {

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter job title: ");
        String title = scanner.nextLine();

        System.out.print("Enter company name: ");
        String company = scanner.nextLine();

        System.out.print("Enter required skills (comma-separated): ");
        String skills = scanner.nextLine();

        try {
            JobDAO jobDAO = new JobDAO();

            int jobId = jobDAO.saveJob(
                    title,
                    company,
                    skills
            );

            if (jobId != -1) {
                System.out.println("Job saved successfully!");
                System.out.println("Job ID: " + jobId);
            } else {
                System.out.println("Job could not be saved.");
            }

        } catch (SQLException e) {
            System.out.println("Database operation failed.");
            e.printStackTrace();

        } finally {
            scanner.close();
        }
    }
}
