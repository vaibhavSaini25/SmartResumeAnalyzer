
import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.println("SMART RESUME ANALYZER AND JOB MATCHER");
        System.out.println("--------------------------------------");

        // Get resume details
        System.out.println("Enter your name:");
        String name = sc.nextLine();

        System.out.println("Enter your email:");
        String email = sc.nextLine();

        System.out.println("Enter your skills (comma separated):");
        String skills = sc.nextLine();

        // Create Resume object
        Resume userResume = new Resume(name, email, skills);

        // Get job details
        System.out.println("\nEnter job title:");
        String jobTitle = sc.nextLine();

        System.out.println("Enter required job skills (comma separated):");
        String requiredSkills = sc.nextLine();

        // Create Job object
        Job developerJob = new Job(jobTitle, requiredSkills);

        // Display resume and job details
        userResume.displayResume();

        System.out.println();

        developerJob.displayJob();

        // Compare skills
        SkillMatcher matcher = new SkillMatcher();
        matcher.compareSkills(userResume, developerJob);

        sc.close();
    }
}
