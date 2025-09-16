package org.example.concurrency.future.simplefuture;

import org.example.concurrency.future.simplefuture.workers.WorkerA;
import org.example.concurrency.future.simplefuture.workers.WorkerB;
import org.example.concurrency.future.simplefuture.workers.WorkerC;

import java.util.List;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;

public class Main {
    public static void main(String[] args) throws InterruptedException, ExecutionException {
        ExecutorService pool = Executors.newFixedThreadPool(3);

        Future<List<Integer>> futureA = pool.submit(() -> new WorkerA().doingWork());
        Future<List<Integer>> futureB = pool.submit(() -> new WorkerB().doingWork());
        Future<List<Integer>> futureC = pool.submit(() -> new WorkerC().doingWork());

        // Collect results
        System.out.println("f1 = " + futureA.get()); // blocks until ready
        System.out.println("f2 = " + futureB.get());
        System.out.println("f3 = " + futureC.get());

        pool.close();
    }
}
