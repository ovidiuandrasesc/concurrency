package org.example.concurrency.manipulations.cyclicbarrier;

import java.util.concurrent.CyclicBarrier;

public class FraudWorker implements Runnable {
    private final int id;
    private final CyclicBarrier barrier;

    FraudWorker(int id, CyclicBarrier barrier) {
        this.id = id;
        this.barrier = barrier;
    }

    @Override
    public void run() {
        try {
            // Phase 1
            System.out.println("Worker " + id + " loading transactions...");
            Thread.sleep(500 * id);
            barrier.await();

            // Phase 2
            System.out.println("Worker " + id + " analyzing...");
            Thread.sleep(400 * id);
            barrier.await();

            // Phase 3
            System.out.println("Worker " + id + " aggregating...");
            Thread.sleep(300 * id);
            barrier.await();

        } catch (Exception e) {
            Thread.currentThread().interrupt();
        }
    }
}
