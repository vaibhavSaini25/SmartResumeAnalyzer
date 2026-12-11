public class ThreadCommunicationDemo {

    static class ResumeQueue {

        private boolean resumeReady = false;

        public synchronized void uploadResume() {

            System.out.println("Uploading resume...");

            resumeReady = true;

            System.out.println("Resume uploaded successfully.");

            notifyAll();
        }

        public synchronized void processResume() {

            while (!resumeReady) {

                try {
                    System.out.println("Waiting for resume...");
                    wait();

                } catch (InterruptedException e) {
                    Thread.currentThread().interrupt();
                    return;
                }
            }

            System.out.println("Processing uploaded resume...");
            System.out.println("Resume processing completed.");
        }
    }

    public static void main(String[] args) {

        ResumeQueue queue = new ResumeQueue();

        Thread processor = new Thread(
                queue::processResume,
                "Resume-Processor"
        );

        Thread uploader = new Thread(() -> {

            try {
                Thread.sleep(1000);
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
                return;
            }

            queue.uploadResume();

        }, "Resume-Uploader");

        processor.start();
        uploader.start();

        try {
            processor.join();
            uploader.join();

            System.out.println("All threads completed.");

        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
            System.out.println("Main thread interrupted.");
        }
    }
}