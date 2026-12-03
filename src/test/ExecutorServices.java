package test;

import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

public class ExecutorServices {

    public static void main(String[] args) {

        ExecutorService threadPoolExecutor = Executors.newFixedThreadPool(5);

        for (int i = 0; i < 5; i++) {
            threadPoolExecutor.submit(new Task());
        }
    }
}
