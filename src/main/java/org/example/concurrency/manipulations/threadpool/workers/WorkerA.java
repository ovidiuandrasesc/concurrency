package org.example.concurrency.manipulations.threadpool.workers;

import org.example.concurrency.manipulations.threadpool.Worker;

public class WorkerA implements Worker {

    @Override
    public void doingWork() throws InterruptedException {
        System.out.print("Worker A started...");
        Thread.sleep(1200);
        System.out.print("Worker A 20% done...");
        Thread.sleep(1200);
        System.out.print("Worker A 40% done...");
        Thread.sleep(1200);
        System.out.print("Worker A 60% done...");
        Thread.sleep(1200);
        System.out.print("Worker A 80% done...");
        Thread.sleep(1200);
        System.out.print("Worker A 100% done...");
        System.out.print("Worker A finished.\n");
    }
}
