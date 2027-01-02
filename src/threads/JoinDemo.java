package threads;

/**
 * Thread.join() means "wait for this thread to finish its work before moving on."
 */
public class JoinDemo {
    public static void main(String[] args) throws InterruptedException {
        Thread worker = new Thread(() -> {
            System.out.println("Worker: Downloading file...");
            try {
                Thread.sleep(2000); // Simulates a 2-second task
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
            System.out.println("Worker: Download complete!");
        });

        worker.start(); // Starts the worker thread

        // Main thread pauses here and waits for 'worker' to finish
        worker.join();

        // This line will NOT run until the worker thread is completely done
        System.out.println("Main: Now opening the downloaded file.");
    }
}

