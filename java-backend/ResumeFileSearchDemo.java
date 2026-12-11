import java.io.File;
import java.util.Scanner;

public class ResumeFileSearchDemo {

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        File folder = new File("resumes");

        if (!folder.exists()) {
            folder.mkdir();
        }

        System.out.print("Enter candidate name to search: ");
        String searchName = scanner.nextLine();

        File[] files = folder.listFiles();

        boolean found = false;

        System.out.println("\nSearch Results:");

        if (files != null) {

            for (File file : files) {

                if (file.isFile() &&
                    file.getName().toLowerCase()
                        .contains(searchName.toLowerCase())) {

                    System.out.println(file.getName());
                    found = true;
                }
            }
        }

        if (!found) {
            System.out.println("No matching resume found.");
        }

        scanner.close();
    }
}