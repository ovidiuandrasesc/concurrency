package org.example.concurrency.manipulations.worker;

public class WorkerClass {
    private volatile boolean running = true;
    private volatile boolean terminate = false;

    public void doWork() {
        while (true) {
            // Simulate work
            if(running) {
                System.out.println("Working over here...");
            }
            else{
                System.out.println("Worker is paused.");
            }

            if(terminate) {
                System.out.println("Terminating worker.");
                break;
            }
        }
    }

    public void stop() {
        running = false;
    }

    public void start() {
        running = true;
    }

    public void terminate() {
        terminate = true;
    }
}
