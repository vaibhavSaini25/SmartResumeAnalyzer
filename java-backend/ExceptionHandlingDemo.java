public class ExceptionHandlingDemo {

    // Checked Exception
    public void validateResume(Resume resume)
            throws InvalidResumeException {

        if (resume == null) {
            throw new InvalidResumeException(
                "Resume cannot be null."
            );
        }

        if (resume.getName() == null ||
            resume.getName().trim().isEmpty()) {

            throw new InvalidResumeException(
                "Candidate name is required."
            );
        }

        if (resume.getEmail() == null ||
            !resume.getEmail().contains("@")) {

            throw new InvalidResumeException(
                "Invalid email address."
            );
        }

        System.out.println("Resume is valid.");
    }

    // Checked Exception
    public void validateJob(Job job)
            throws InvalidJobException {

        if (job == null) {
            throw new InvalidJobException(
                "Job cannot be null."
            );
        }

        if (job.getJobTitle() == null ||
            job.getJobTitle().trim().isEmpty()) {

            throw new InvalidJobException(
                "Job title is required."
            );
        }

        System.out.println("Job is valid.");
    }

    // Exception propagation
    public void processCandidate(Resume resume)
            throws InvalidResumeException {

        validateResume(resume);

        System.out.println("Candidate processing completed.");
    }

    // Unchecked Exception
    public void checkMatchPercentage(double percentage) {

        if (percentage < 0 || percentage > 100) {

            throw new IllegalArgumentException(
                "Match percentage must be between 0 and 100."
            );
        }

        System.out.println("Match Percentage: " + percentage);
    }

    // Try, Catch, Finally and Multi-catch
    public void demonstrateExceptionHandling() {

        try {

            int experience = Integer.parseInt("2");

            int result = 100 / experience;

            System.out.println("Result: " + result);

        } catch (NumberFormatException |
                 ArithmeticException exception) {

            System.out.println(
                "Error: " + exception.getMessage()
            );

        } finally {

            System.out.println(
                "Exception handling completed."
            );
        }
    }

    // Main method
    public static void main(String[] args) {

        ExceptionHandlingDemo demo =
            new ExceptionHandlingDemo();

        Resume resume = new Resume(
            "Vaibhav",
            "vaibhav@gmail.com",
            "Java, Python, SQL"
        );

        Job job = new Job(
            "Java Developer",
            "Java, SQL"
        );

        try {

            demo.validateResume(resume);

            demo.validateJob(job);

            demo.processCandidate(resume);

            demo.checkMatchPercentage(85.5);

        } catch (InvalidResumeException |
                 InvalidJobException |
                 IllegalArgumentException exception) {

            System.out.println(
                "Error: " + exception.getMessage()
            );

        } finally {

            System.out.println(
                "Validation process finished."
            );
        }

        demo.demonstrateExceptionHandling();
    }
}