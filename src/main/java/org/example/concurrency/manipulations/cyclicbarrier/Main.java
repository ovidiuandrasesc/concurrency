package org.example.concurrency.manipulations.cyclicbarrier;

import java.util.concurrent.CyclicBarrier;

public class Main {
    public static void main(String[] args) {
            int numWorkers = 4;

            CyclicBarrier barrier = new CyclicBarrier(numWorkers,
                    () -> System.out.println("=== All workers completed this phase. Proceeding to next phase ==="));

            for (int i = 1; i <= numWorkers; i++) {
                new Thread(new FraudWorker(i, barrier)).start();
            }
        }
}
