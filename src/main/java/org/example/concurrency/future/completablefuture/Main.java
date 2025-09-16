package org.example.concurrency.future.completablefuture;

import java.util.concurrent.CompletableFuture;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

public class Main {
    public static void main(String[] args) throws InterruptedException, ExecutionException {

        ExecutorService pool = Executors.newFixedThreadPool(2);

        CompletableFuture<String> future = CompletableFuture.supplyAsync(() -> {
                    System.out.println("F1 Step 1: " + Thread.currentThread().getName());
                    return "Hello";
                }, pool)
                .thenApplyAsync(s -> {
                    System.out.println("F1 Step 2: " + Thread.currentThread().getName());
                    return s + " World";
                }, pool)
                .thenApplyAsync(s -> {
                    System.out.println("F1 Step 3: " + Thread.currentThread().getName());
                    return "Final: " + s +"!";
                }, pool);

        CompletableFuture<Integer> future2 = CompletableFuture.supplyAsync(() -> {
                    System.out.println("F2 Step 1: " + Thread.currentThread().getName());
                    return 57;
                }, pool);

        CompletableFuture<String> combined = future.thenCombine(future2, (f1, f2) -> {
            System.out.println(f1 + " " + f2);
            return f1 + " " + f2;
        });

        System.out.println("Combined result:"+combined.get());
        pool.close();
    }
}
