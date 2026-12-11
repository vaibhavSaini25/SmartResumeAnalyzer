public class MultithreadingDemo {

    static class ResumeProcessingThread extends Thread {

        @Override
        public void run() {
            System.out.println("Resume processing started.");

            for (int i = 1; i <= 5; i++) {
                System.out.println("Processing resume " + i);

                try {
                    Thread.sleep(500);
                } catch (InterruptedException e) {
                    System.out.println("Resume processing interrupted.");
                    Thread.currentThread().interrupt();
                    return;
                }
            }

            System.out.println("Resume processing completed.");
        }
    }

    static class JobMatchingThread extends Thread {

        @Override
        public void run() {
            System.out.println("Job matching started.");

            for (int i = 1; i <= 5; i++) {
                System.out.println("Matching job " + i);

                try {
                    Thread.sleep(500);
                } catch (InterruptedException e) {
                    System.out.println("Job matching interrupted.");
                    Thread.currentThread().interrupt();
                    return;
                }
            }

            System.out.println("Job matching completed.");
        }
    }

    public static void main(String[] args) {

        ResumeProcessingThread resumeThread =
                new ResumeProcessingThread();

        JobMatchingThread jobThread =
                new JobMatchingThread();

        resumeThread.start();
        jobThread.start();

        try {
            resumeThread.join();
            jobThread.join();
        } catch (InterruptedException e) {
            System.out.println("Main thread interrupted.");
            Thread.currentThread().interrupt();
        }

        System.out.println("All tasks completed.");
    }
}