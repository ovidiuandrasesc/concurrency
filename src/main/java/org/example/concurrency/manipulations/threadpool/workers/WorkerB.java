package org.example.concurrency.manipulations.threadpool.workers;

import org.example.concurrency.manipulations.threadpool.Worker;

public class WorkerB implements Worker {

    @Override
    public void doingWork() throws InterruptedException {
        System.out.print("Worker B started...");
        Thread.sleep(1400);
        System.out.print("Worker B 30% done...");
        Thread.sleep(1150);
        System.out.print("Worker B 45% done...");
        Thread.sleep(1400);
        System.out.print("Worker B 62% done...");
        Thread.sleep(1400);
        System.out.print("Worker B 73% done...");
        Thread.sleep(1150);
        System.out.print("Worker B 86% done...");
        Thread.sleep(250);
        System.out.print("Worker B 100% done...");
        System.out.print("Worker B finished.\n");
    }
}
