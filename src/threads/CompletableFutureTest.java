package threads;

import java.util.concurrent.CompletableFuture;

public class CompletableFutureTest {

    public static void main(String[] args) throws Exception{

        // Execute an asynchronous task
        CompletableFuture<String> future = CompletableFuture.supplyAsync(() -> "Hello Java");

        // Transform the result
        CompletableFuture<Integer> transformed = future.thenApply(String::length);

        // Combine two independent futures
        CompletableFuture<String> combined = future.thenCombine(
                CompletableFuture.supplyAsync(() -> "World"),
                (s1, s2) -> s1 + " " + s2
        );

        // Chain a dependent task
        CompletableFuture<Integer> composed = future.thenCompose(n ->
                CompletableFuture.supplyAsync(() -> n.length() * 2));

        System.out.println("thenApply: " + transformed.join());
        System.out.println("thenCombine: " + combined.join());
        System.out.println("thenCompose: " + composed.join());

        System.out.println(future.get());
    }
}
