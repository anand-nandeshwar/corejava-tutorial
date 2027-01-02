package threads;

public class ThreadClass extends Thread{

    public static void main(String[] args) throws InterruptedException {
        ThreadClass threadClass = new ThreadClass();
        ThreadClass thread1 = new ThreadClass();
        threadClass.start(); // if you call start method thread run method will be automatically called
        /**
         * Blocks the calling thread until the target thread finishes execution (or the timeout expires).
         * Commonly used to wait for worker threads to complete before aggregating results.
         */
        thread1.start();
        Thread.yield();// hint to the scheduler that the current thread is willing to yield its current use of a processor
        threadClass.join(1000); // wait for 1 second for thread1 to finish
    }

    @Override
    public void start() {
        try {
            Thread.sleep(10000);
            System.out.println("Sleep");
        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        }
        super.start();
    }

    @Override
    public void run() {
        super.run();
        System.out.println("Run method");
    }

    private void test() {
        new Thread(new Runnable() {
            @Override
            public void run() {
                System.out.println("Anonymous Runnable");
            }
        });
    }
}
