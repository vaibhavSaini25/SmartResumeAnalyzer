import java.io.File;
import java.util.Locale;
import java.util.Scanner;

public class ResumeFileSearchDemo {

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        File folder = new File("resumes");

        // Create folder if it does not exist
        if (!folder.exists() && !folder.mkdirs()) {
            System.out.println(
                    "Unable to create resumes folder."
            );
            return;
        }

        if (!folder.isDirectory()) {
            System.out.println(
                    "The resumes path is not a directory."
            );
            return;
        }

        System.out.print("Enter candidate name to search: ");
        String searchName = scanner.nextLine().trim();

        if (searchName.isEmpty()) {
            System.out.println(
                    "Search name cannot be empty."
            );
            return;
        }

        File[] files = folder.listFiles();

        if (files == null) {
            System.out.println(
                    "Unable to access the resumes folder."
            );
            return;
        }

        boolean found = false;

        System.out.println("\nSearch Results:");

        String searchText = searchName.toLowerCase(Locale.ROOT);

        for (File file : files) {

            if (file.isFile()
                    && file.getName()
                           .toLowerCase(Locale.ROOT)
                           .contains(searchText)) {

                System.out.println(file.getName());
                found = true;
            }
        }

        if (!found) {
            System.out.println("No matching resume found.");
        }
    }
}