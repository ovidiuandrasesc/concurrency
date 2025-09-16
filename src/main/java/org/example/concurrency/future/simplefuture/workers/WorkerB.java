package org.example.concurrency.future.simplefuture.workers;

import java.util.List;

public class WorkerB implements Worker {

    @Override
    public List<Integer> doingWork() throws InterruptedException {
        System.out.print("Worker B started...");
        Thread.sleep(1400);
        System.out.print("Worker B 30% done...");
        Thread.sleep(1400);
        System.out.print("Worker B 62% done...");
        System.out.print("Worker B 86% done...");
        Thread.sleep(250);
        System.out.print("Worker B 100% done...");
        System.out.print("Worker B finished.\n");
        return List.of(6, 7, 8, 9, 10);
    }
}
