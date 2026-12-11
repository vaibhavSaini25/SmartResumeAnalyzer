import java.io.BufferedWriter;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.Locale;

public class ResumeReportGenerator {

    private static final String FILE_NAME =
            "resume-analysis-report.txt";

    private static final DateTimeFormatter DATE_FORMAT =
            DateTimeFormatter.ofPattern("dd-MM-yyyy HH:mm:ss");

    public void generateReport(
            Resume resume,
            Job job,
            double matchPercentage) {

        // Validate input
        if (resume == null) {
            System.out.println("Report Error: Resume cannot be null.");
            return;
        }

        if (job == null) {
            System.out.println("Report Error: Job cannot be null.");
            return;
        }

        if (!Double.isFinite(matchPercentage)
                || matchPercentage < 0
                || matchPercentage > 100) {

            System.out.println("Report Error: Invalid match percentage.");
            return;
        }

        Path reportPath = Paths.get(FILE_NAME);

        try (BufferedWriter writer = Files.newBufferedWriter(
                reportPath,
                StandardCharsets.UTF_8)) {

            writer.write("====================================\n");
            writer.write("       SMART RESUME ANALYZER\n");
            writer.write("====================================\n\n");

            // Candidate details
            writer.write("CANDIDATE DETAILS\n");
            writer.write("Name: " + resume.getName() + "\n");
            writer.write("Email: " + resume.getEmail() + "\n");
            writer.write("Skills: " + resume.getSkills() + "\n\n");

            // Job details
            writer.write("JOB DETAILS\n");
            writer.write("Job Title: " + job.getJobTitle() + "\n");
            writer.write("Required Skills: "
                    + job.getRequiredSkills() + "\n");
            writer.write("Salary: " + job.getSalary() + "\n\n");

            // Analysis result
            writer.write("ANALYSIS RESULT\n");

            writer.write("Match Percentage: "
                    + String.format(
                            Locale.ROOT,
                            "%.2f",
                            matchPercentage
                    ) + "%\n");

            if (matchPercentage >= 70) {
                writer.write("Result: Excellent Match\n");

            } else if (matchPercentage >= 40) {
                writer.write("Result: Average Match\n");

            } else {
                writer.write("Result: Low Match\n");
            }

            // Generation date and time
            writer.write("\nGenerated On: "
                    + LocalDateTime.now().format(DATE_FORMAT));

            writer.write("\n====================================\n");

            System.out.println(
                    "Report generated successfully: "
                            + reportPath.toAbsolutePath()
            );

        } catch (IOException e) {

            System.out.println(
                    "Report Error: Unable to generate report."
            );

            System.out.println("Reason: " + e.getMessage());
        }
    }

    public static void main(String[] args) {

        Resume resume = new Resume(
                "Vaibhav",
                "vaibhav@gmail.com",
                "Java, Python, SQL"
        );

        Job job = new Job(
                "Java Developer",
                "Java, SQL, Spring Boot",
                500000,
                "Tech Solutions",
                "Chandigarh"
        );

        ResumeMatcher matcher =
                new ResumeMatcher(
                        resume,
                        job.getRequiredSkills()
                );

        double percentage =
                matcher.calculateMatchPercentage(
                        job.getRequiredSkills()
                );

        ResumeReportGenerator generator =
                new ResumeReportGenerator();

        generator.generateReport(
                resume,
                job,
                percentage
        );
    }
}