interface ResumeTask {

    void execute();
}

public class AnonymousClassDemo {

    public static void main(String[] args) {

        ResumeTask task = new ResumeTask() {

            @Override
            public void execute() {

                System.out.println("Starting Resume Analysis...");

                System.out.println("Extracting Skills...");

                System.out.println("Calculating Match Score...");

                System.out.println("Resume Analysis Completed!");
            }
        };

        task.execute();
    }
}