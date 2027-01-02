package threads;

import java.util.concurrent.Callable;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.FutureTask;

public class CallableFutureTaskExample {
    public static void main(String[] args) {
        // 1. Define the Callable
        Callable<String> messageTask = () -> {
            Thread.sleep(500);
            return "Hello from " + Thread.currentThread().getName();
        };

        // 2. Wrap Callable in a FutureTask
        FutureTask<String> futureTask = new FutureTask<>(messageTask);

        // 3. Pass FutureTask to a standard Thread and start it
        Thread thread = new Thread(futureTask, "Worker-1");
        thread.start();

        try {
            // 4. Get the result
            System.out.println(futureTask.get());
        } catch (InterruptedException | ExecutionException e) {
            e.printStackTrace();
        }
    }
}
