public class SynchronizationDemo {

    static class ApplicationCounter {

        private int count = 0;

        // Only one thread can execute this method at a time.
        public synchronized void increment() {
            count++;
        }

        public synchronized int getCount() {
            return count;
        }
    }

    public static void main(String[] args) {

        ApplicationCounter counter = new ApplicationCounter();

        Runnable task = () -> {

            for (int i = 1; i <= 1000; i++) {
                counter.increment();
            }
        };

        Thread thread1 = new Thread(task, "Thread-1");
        Thread thread2 = new Thread(task, "Thread-2");
        Thread thread3 = new Thread(task, "Thread-3");

        System.out.println("Starting application counting...");

        thread1.start();
        thread2.start();
        thread3.start();

        try {

            thread1.join();
            thread2.join();
            thread3.join();

        } catch (InterruptedException e) {

            Thread.currentThread().interrupt();

            System.out.println(
                    "Main thread interrupted. Counting was not completed."
            );

            return;
        }

        System.out.println("\nAll threads completed.");

        System.out.println(
                "Total Applications: " + counter.getCount()
        );

        System.out.println("Expected Applications: 3000");
    }
}