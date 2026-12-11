public class RunnableDemo {

    // Task for processing resumes
    static class ResumeTask implements Runnable {

        @Override
        public void run() {

            for (int i = 1; i <= 5; i++) {

                System.out.println(
                        Thread.currentThread().getName()
                        + " is processing resume " + i
                );
            }
        }
    }

    // Task for matching jobs
    static class JobTask implements Runnable {

        @Override
        public void run() {

            for (int i = 1; i <= 5; i++) {

                System.out.println(
                        Thread.currentThread().getName()
                        + " is matching job " + i
                );
            }
        }
    }

    public static void main(String[] args) {

        ResumeTask resumeTask = new ResumeTask();
        JobTask jobTask = new JobTask();

        Thread thread1 = new Thread(
                resumeTask,
                "Resume Thread"
        );

        Thread thread2 = new Thread(
                jobTask,
                "Job Thread"
        );

        // Start both threads
        thread1.start();
        thread2.start();

        try {

            // Wait for both threads
            thread1.join();
            thread2.join();

            System.out.println(
                    "All tasks completed successfully."
            );

        } catch (InterruptedException e) {

            Thread.currentThread().interrupt();

            System.out.println(
                    "Main thread was interrupted."
            );
        }
    }
}