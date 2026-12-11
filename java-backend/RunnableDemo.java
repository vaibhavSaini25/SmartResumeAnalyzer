public class RunnableDemo {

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

        Thread thread1 = new Thread(resumeTask, "Resume Thread");
        Thread thread2 = new Thread(jobTask, "Job Thread");

        thread1.start();
        thread2.start();
    }
}