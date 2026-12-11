import java.util.Scanner;

import database.CandidateDAO;
import database.CandidateManagementDAO;
import database.JobDAO;
import database.JobSearchDAO;
import database.ApplicationDAO;

public class SmartResumeAnalyzerApp {

    private static final Scanner sc = new Scanner(System.in);

    private static final CandidateDAO candidateDAO =
            new CandidateDAO();

    private static final CandidateManagementDAO candidateManager =
            new CandidateManagementDAO();

    private static final JobDAO jobDAO = new JobDAO();

    private static final JobSearchDAO jobSearchDAO =
            new JobSearchDAO();

    private static final ApplicationDAO applicationDAO =
            new ApplicationDAO();

    public static void main(String[] args) {

        int choice;

        do {
            displayMenu();

            choice = readInt("Enter your choice: ");

            switch (choice) {

                case 1:
                    addCandidate();
                    break;

                case 2:
                    candidateDAO.displayCandidates();
                    break;

                case 3:
                    updateCandidate();
                    break;

                case 4:
                    searchCandidate();
                    break;

                case 5:
                    addJob();
                    break;

                case 6:
                    jobDAO.displayJobs();
                    break;

                case 7:
                    searchJobs();
                    break;

                case 8:
                    applyForJob();
                    break;

                case 9:
                    applicationDAO.displayApplications();
                    break;

                case 10:
                    updateApplicationStatus();
                    break;

                case 0:
                    System.out.println(
                            "Thank you for using Smart Resume Analyzer."
                    );
                    break;

                default:
                    System.out.println(
                            "Invalid choice. Please select 0-10."
                    );
            }

        } while (choice != 0);

        sc.close();
    }

    // Display application menu
    private static void displayMenu() {

        System.out.println("\n================================");
        System.out.println("     SMART RESUME ANALYZER");
        System.out.println("================================");

        System.out.println("1. Add Candidate");
        System.out.println("2. Display Candidates");
        System.out.println("3. Update Candidate");
        System.out.println("4. Search Candidate");
        System.out.println("5. Add Job");
        System.out.println("6. Display Jobs");
        System.out.println("7. Search Jobs By Skill");
        System.out.println("8. Apply For Job");
        System.out.println("9. Display Applications");
        System.out.println("10. Update Application Status");
        System.out.println("0. Exit");

        System.out.println("================================");
    }

    // Add candidate
    private static void addCandidate() {

        System.out.print("Enter Name: ");
        String name = readNonEmpty("Name");

        String email = readEmail();

        System.out.print("Enter Skills: ");
        String skills = readNonEmpty("Skills");

        candidateDAO.addCandidate(name, email, skills);
    }

    // Update candidate
    private static void updateCandidate() {

        int updateId = readPositiveInt("Enter Candidate ID: ");

        System.out.print("Enter New Name: ");
        String newName = readNonEmpty("Name");

        String newEmail = readEmail();

        System.out.print("Enter New Skills: ");
        String newSkills = readNonEmpty("Skills");

        candidateManager.updateCandidate(
                updateId,
                newName,
                newEmail,
                newSkills
        );
    }

    // Search candidate
    private static void searchCandidate() {

        int searchId = readPositiveInt("Enter Candidate ID: ");

        candidateManager.searchCandidate(searchId);
    }

    // Add job
    private static void addJob() {

        System.out.print("Enter Job Title: ");
        String title = readNonEmpty("Job title");

        System.out.print("Enter Required Skills: ");
        String requiredSkills = readNonEmpty("Required skills");

        double salary = readNonNegativeDouble("Enter Salary: ");

        jobDAO.addJob(title, requiredSkills, salary);
    }

    // Search jobs
    private static void searchJobs() {

        System.out.print("Enter Skill: ");
        String skill = readNonEmpty("Skill");

        jobSearchDAO.searchJobsBySkill(skill);
    }

    // Apply for job
    private static void applyForJob() {

        int candidateId =
                readPositiveInt("Enter Candidate ID: ");

        int jobId =
                readPositiveInt("Enter Job ID: ");

        applicationDAO.applyForJob(candidateId, jobId);
    }

    // Update application status
    private static void updateApplicationStatus() {

        int applicationId =
                readPositiveInt("Enter Application ID: ");

        System.out.print("Enter Status: ");
        String status = readNonEmpty("Status");

        applicationDAO.updateApplicationStatus(
                applicationId,
                status
        );
    }

    // Read integer safely
    private static int readInt(String message) {

        while (true) {

            System.out.print(message);

            try {
                return Integer.parseInt(sc.nextLine().trim());

            } catch (NumberFormatException e) {

                System.out.println(
                        "Invalid input. Please enter a whole number."
                );
            }
        }
    }

    // Read positive integer
    private static int readPositiveInt(String message) {

        while (true) {

            int value = readInt(message);

            if (value > 0) {
                return value;
            }

            System.out.println(
                    "Value must be greater than zero."
            );
        }
    }

    // Read non-negative decimal
    private static double readNonNegativeDouble(String message) {

        while (true) {

            System.out.print(message);

            try {

                double value = Double.parseDouble(
                        sc.nextLine().trim()
                );

                if (Double.isFinite(value) && value >= 0) {
                    return value;
                }

                System.out.println(
                        "Enter a valid non-negative salary."
                );

            } catch (NumberFormatException e) {

                System.out.println(
                        "Invalid salary. Please enter a number."
                );
            }
        }
    }

    // Read non-empty text
    private static String readNonEmpty(String fieldName) {

        while (true) {

            String value = sc.nextLine().trim();

            if (!value.isEmpty()) {
                return value;
            }

            System.out.print(
                    fieldName + " cannot be empty. Enter again: "
            );
        }
    }

    // Read and validate email
    private static String readEmail() {

        while (true) {

            System.out.print("Enter Email: ");

            String email = sc.nextLine().trim();

            String emailRegex =
                    "^[A-Za-z0-9._%+-]+@[A-Za-z0-9.-]+\\.[A-Za-z]{2,}$";

            if (email.matches(emailRegex)) {
                return email;
            }

            System.out.println(
                    "Invalid email address. Please try again."
            );
        }
    }
}