package org.example.concurrency.manipulations.blockingqueue;

import java.util.Random;
import java.util.concurrent.PriorityBlockingQueue;

public class Main {
    public static void main(String[] args) throws InterruptedException {
        Random random = new Random();
        PriorityBlockingQueue<Worker> queue = new PriorityBlockingQueue<>(3);

        for (int i = 0; i < 10; i++) {
            new Thread(() -> addWorker(random, queue)).start();
        }
        Thread.sleep(2000);
        while (!queue.isEmpty()) {
            Worker worker = queue.poll();
            worker.doWork();
        }
    }

    private static void addWorker(Random rand, PriorityBlockingQueue<Worker> queue) {
        System.out.println("Trying to add new worker..");
        int priority = rand.nextInt(1, 10);
        int id = rand.nextInt(100, 200);
        String name = "Worker-" + id;
        Worker worker = new Worker(priority, name);

        boolean isAdded = queue.offer(worker);
        if (isAdded) {
            System.out.println("Added new worker: " + worker.getName() + " with priority: " + worker.getPriority());
        } else {
            System.out.println("Failed to add new worker: " + worker.getName() + ", will retry later");
        }

        try {
            Thread.sleep(1000L * rand.nextInt(1, 10));
        } catch (InterruptedException e) {
            System.out.println("Interrupted while waiting to retry adding worker");
        }
    }
}
