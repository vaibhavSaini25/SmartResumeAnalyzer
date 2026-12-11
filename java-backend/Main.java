import java.util.Scanner;

public class Main {

    private static String readNonEmptyInput(
            Scanner scanner,
            String message) {

        String input;

        do {
            System.out.println(message);
            input = scanner.nextLine().trim();

            if (input.isEmpty()) {
                System.out.println("Input cannot be empty. Try again.");
            }

        } while (input.isEmpty());

        return input;
    }

    public static void main(String[] args) {

        try (Scanner sc = new Scanner(System.in)) {

            System.out.println(
                    "SMART RESUME ANALYZER AND JOB MATCHER"
            );

            System.out.println("--------------------------------------");

            // Get resume details
            String name = readNonEmptyInput(
                    sc, "Enter your name:"
            );

            String email = readNonEmptyInput(
                    sc, "Enter your email:"
            );

            String skills = readNonEmptyInput(
                    sc, "Enter your skills (comma separated):"
            );

            // Create Resume object
            Resume userResume = new Resume(name, email, skills);

            // Get job details
            String jobTitle = readNonEmptyInput(
                    sc, "\nEnter job title:"
            );

            String requiredSkills = readNonEmptyInput(
                    sc, "Enter required job skills (comma separated):"
            );

            // Create Job object
            Job developerJob = new Job(jobTitle, requiredSkills);

            // Display resume and job details
            userResume.displayResume();

            System.out.println();

            developerJob.displayJob();

            // Compare skills
            SkillMatcher matcher = new SkillMatcher();

            matcher.compareSkills(userResume, developerJob);

        } catch (IllegalArgumentException e) {

            System.out.println(
                    "Invalid Input: " + e.getMessage()
            );
        }
    }
}