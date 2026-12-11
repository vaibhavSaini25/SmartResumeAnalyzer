import java.util.Scanner;

import database.CandidateDAO;
import database.CandidateManagementDAO;
import database.JobDAO;
import database.JobSearchDAO;
import database.ApplicationDAO;

public class SmartResumeAnalyzerApp {

    private static final Scanner sc = new Scanner(System.in);

    // Read a non-empty string
    private static String readNonEmptyString(String message) {

        while (true) {
            System.out.print(message);

            String input = sc.nextLine().trim();

            if (!input.isEmpty()) {
                return input;
            }

            System.out.println("Input cannot be empty. Try again.");
        }
    }

    // Read a positive integer
    private static int readPositiveInt(String message) {

        while (true) {
            System.out.print(message);

            try {
                int value = Integer.parseInt(sc.nextLine().trim());

                if (value > 0) {
                    return value;
                }

                System.out.println("Enter a number greater than zero.");

            } catch (NumberFormatException e) {
                System.out.println("Invalid number. Enter a valid integer.");
            }
        }
    }

    // Read a non-negative double
    private static double readSalary(String message) {

        while (true) {
            System.out.print(message);

            try {
                double salary = Double.parseDouble(sc.nextLine().trim());

                if (Double.isFinite(salary) && salary >= 0) {
                    return salary;
                }

                System.out.println("Salary cannot be negative.");

            } catch (NumberFormatException e) {
                System.out.println("Enter a valid salary.");
            }
        }
    }

    // Read menu choice
    private static int readChoice() {

        while (true) {
            System.out.print("\nEnter your choice: ");

            try {
                return Integer.parseInt(sc.nextLine().trim());

            } catch (NumberFormatException e) {
                System.out.println("Enter a valid menu number.");
            }
        }
    }

    public static void main(String[] args) {

        CandidateDAO candidateDAO = new CandidateDAO();

        CandidateManagementDAO candidateManager =
                new CandidateManagementDAO();

        JobDAO jobDAO = new JobDAO();

        JobSearchDAO jobSearchDAO = new JobSearchDAO();

        ApplicationDAO applicationDAO = new ApplicationDAO();

        int choice;

        do {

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

            choice = readChoice();

            try {

                switch (choice) {

                    case 1: {
                        String name =
                                readNonEmptyString("Enter Name: ");

                        String email =
                                readNonEmptyString("Enter Email: ");

                        String skills =
                                readNonEmptyString("Enter Skills: ");

                        candidateDAO.addCandidate(name, email, skills);
                        break;
                    }

                    case 2:
                        candidateDAO.displayCandidates();
                        break;

                    case 3: {
                        int updateId =
                                readPositiveInt("Enter Candidate ID: ");

                        String newName =
                                readNonEmptyString("Enter New Name: ");

                        String newEmail =
                                readNonEmptyString("Enter New Email: ");

                        String newSkills =
                                readNonEmptyString("Enter New Skills: ");

                        candidateManager.updateCandidate(
                                updateId,
                                newName,
                                newEmail,
                                newSkills
                        );
                        break;
                    }

                    case 4: {
                        int searchId =
                                readPositiveInt("Enter Candidate ID: ");

                        candidateManager.searchCandidate(searchId);
                        break;
                    }

                    case 5: {
                        String title =
                                readNonEmptyString("Enter Job Title: ");

                        String requiredSkills =
                                readNonEmptyString("Enter Required Skills: ");

                        double salary =
                                readSalary("Enter Salary: ");

                        jobDAO.addJob(title, requiredSkills, salary);
                        break;
                    }

                    case 6:
                        jobDAO.displayJobs();
                        break;

                    case 7: {
                        String skill =
                                readNonEmptyString("Enter Skill: ");

                        jobSearchDAO.searchJobsBySkill(skill);
                        break;
                    }

                    case 8: {
                        int candidateId =
                                readPositiveInt("Enter Candidate ID: ");

                        int jobId =
                                readPositiveInt("Enter Job ID: ");

                        applicationDAO.applyForJob(
                                candidateId,
                                jobId
                        );
                        break;
                    }

                    case 9:
                        applicationDAO.displayApplications();
                        break;

                    case 10: {
                        int applicationId =
                                readPositiveInt("Enter Application ID: ");

                        String status =
                                readNonEmptyString("Enter Status: ");

                        applicationDAO.updateApplicationStatus(
                                applicationId,
                                status
                        );
                        break;
                    }

                    case 0:
                        System.out.println(
                                "Thank you for using Smart Resume Analyzer."
                        );
                        break;

                    default:
                        System.out.println(
                                "Invalid choice. Try again."
                        );
                }

            } catch (Exception e) {

                System.out.println(
                        "Operation failed: " + e.getMessage()
                );
            }

        } while (choice != 0);

        sc.close();
    }
}