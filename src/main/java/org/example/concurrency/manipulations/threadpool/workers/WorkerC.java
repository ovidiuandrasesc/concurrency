package org.example.concurrency.manipulations.threadpool.workers;

import org.example.concurrency.manipulations.threadpool.Worker;

public class WorkerC implements Worker {

    @Override
    public void doingWork() throws InterruptedException {
        System.out.print("Worker C started...");
        Thread.sleep(150);
        System.out.print("Worker C 25% done...");
        Thread.sleep(1150);
        System.out.print("Worker C 45% done...");
        Thread.sleep(1170);
        System.out.print("Worker C 99% done...");
        System.out.print("Worker C finished...\n");
    }
}
