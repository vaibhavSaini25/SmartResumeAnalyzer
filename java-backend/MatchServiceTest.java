
public class MatchServiceTest {

    public static void main(String[] args) {

        try {
            // Sample resume
            Resume resume = new Resume(
                    "Test Student",
                    "test@example.com",
                    "Java, HTML, CSS, MySQL"
            );

            // Sample job
            Job job = new Job(
        "Java Developer",
        "Java, Python, HTML, MySQL"
);
            // IDs must already exist in your database
            int resumeId = 1;
            int jobId = 1;

            MatchService matchService = new MatchService();

            int resultId = matchService.matchAndSave(
                    resumeId,
                    jobId,
                    resume,
                    job
            );

            if (resultId != -1) {
                System.out.println(
                        "Test completed successfully!"
                );
            }

        } catch (Exception e) {
            System.out.println("Test failed!");
            e.printStackTrace();
        }
    }
}
