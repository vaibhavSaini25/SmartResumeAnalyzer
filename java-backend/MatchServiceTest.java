public class MatchServiceTest {

    public static void main(String[] args) {

        // IDs must exist in the database.
        int resumeId = 1;
        int jobId = 1;

        try {
            Resume resume = new Resume(
                    "Test Student",
                    "test@example.com",
                    "Java, HTML, CSS, MySQL"
            );

            Job job = new Job(
                    "Java Developer",
                    "Java, Python, HTML, MySQL"
            );

            MatchService matchService = new MatchService();

            int resultId = matchService.matchAndSave(
                    resumeId,
                    jobId,
                    resume,
                    job
            );

            if (resultId > 0) {
                System.out.println(
                        "Test completed successfully!"
                );
                System.out.println(
                        "Saved Match Result ID: " + resultId
                );
            } else {
                System.out.println(
                        "Test failed: Match result was not saved."
                );
            }

        } catch (IllegalArgumentException e) {
            System.out.println("Invalid test data: " + e.getMessage());

        } catch (Exception e) {
            System.out.println("Test failed: " + e.getMessage());
            e.printStackTrace();
        }
    }
}