package org.example.concurrency.future.simplefuture.workers;

import java.util.List;

public class WorkerC implements Worker {

    @Override
    public List<Integer> doingWork() throws InterruptedException {
        System.out.print("Worker C started...");
        Thread.sleep(150);
        System.out.print("Worker C 25% done...");
        Thread.sleep(1150);
        System.out.print("Worker C 45% done...");
        Thread.sleep(1170);
        System.out.print("Worker C 99% done...");
        System.out.print("Worker C finished...\n");
        return List.of(14, 15);
    }
}
