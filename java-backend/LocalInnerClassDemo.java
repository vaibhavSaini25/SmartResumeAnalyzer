public class LocalInnerClassDemo {

    public static void main(String[] args) {

        String candidateName = "Vaibhav";

        class ResumeReport {

            void generateReport() {

                System.out.println("RESUME ANALYSIS REPORT");
                System.out.println("----------------------");
                System.out.println("Candidate: " + candidateName);
                System.out.println("Skills: Java, SQL, React");
                System.out.println("Match Score: 90%");
                System.out.println("Status: Shortlisted");
            }
        }

        ResumeReport report = new ResumeReport();

        report.generateReport();
    }
}