import java.util.concurrent.Callable;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;

public class CallableFutureDemo {

    public static void main(String[] args) {

        ExecutorService executor = Executors.newSingleThreadExecutor();

        try {

            Callable<Integer> resumeAnalysis = () -> {

                System.out.println("Analyzing Resume...");

                int totalSkills = 10;
                int matchedSkills = 8;

                return (matchedSkills * 100) / totalSkills;
            };

            Future<Integer> result = executor.submit(resumeAnalysis);

            System.out.println("Waiting for Analysis Result...");

            int matchPercentage = result.get();

            System.out.println("Resume Match Percentage: "
                    + matchPercentage + "%");

            if (matchPercentage >= 70) {
                System.out.println("Candidate Shortlisted.");
            } else {
                System.out.println("Candidate Not Shortlisted.");
            }

        } catch (Exception e) {

            System.out.println("Error: " + e.getMessage());

        } finally {

            executor.shutdown();

        }
    }
}