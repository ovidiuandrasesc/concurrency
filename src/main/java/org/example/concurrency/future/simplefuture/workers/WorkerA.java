package org.example.concurrency.future.simplefuture.workers;

import java.util.List;

public class WorkerA implements Worker {

    @Override
    public List<Integer> doingWork() throws InterruptedException {
        System.out.print("Worker A started...");
        Thread.sleep(1200);
        System.out.print("Worker A 20% done...");
        Thread.sleep(1200);
        System.out.print("Worker A 60% done...");
        Thread.sleep(1200);
        System.out.print("Worker A 80% done...");
        Thread.sleep(1200);
        System.out.print("Worker A 100% done...");
        System.out.print("Worker A finished.\n");
        return List.of(1, 2, 3, 4, 5);
    }
}
