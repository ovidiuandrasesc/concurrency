package org.example.concurrency.manipulations.blockingqueue;

import java.util.Random;

public class Worker implements Comparable<Worker> {
    private final Random random;
    private final String name;
    private  final int priority;

    public Worker(int priority, String name) {
        this.random = new Random();
        this.priority = priority;
        this.name = name;
    }

    public void doWork()  {
        try {
            System.out.println("Worker " + name + " with priority " + priority + " is doing work...");
            Thread.sleep(1000L * random.nextInt(1, 10));
            System.out.println("Worker " + name + " with priority " + priority + " finalized work...");
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
            System.out.println("Thread interrupted: " + name);
        }
    }

    public String getName() {
        return name;
    }

    public int getPriority() {
        return priority;
    }

    @Override
    public int compareTo(Worker o) {
        return Integer.compare(o.priority, this.priority);
    }
}
