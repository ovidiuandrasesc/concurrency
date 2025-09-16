package org.example.concurrency.manipulations.worker;

public class SimulateThreadManipulations {
    public static void main(String[] args) {
        WorkerClass workerClass = new WorkerClass();

        new Thread(workerClass::doWork).start();
        new Thread(() -> stopAfter(workerClass, 3)).start();
        new Thread(() -> startAfter(workerClass, 5)).start();
        new Thread(() -> terminateAfter(workerClass, 10)).start();
    }

    public static void stopAfter(WorkerClass workerClass, int seconds) {
        try {
            Thread.sleep(seconds * 1000);

        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        }
        System.out.println("Executing pause worker");
        workerClass.stop();
    }

    public static void startAfter(WorkerClass workerClass, int seconds) {
        try {
            Thread.sleep(seconds * 1000);

        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        }
        System.out.println("Executing start worker");
        workerClass.start();
    }

    public static void terminateAfter(WorkerClass workerClass, int seconds) {
        try {
            Thread.sleep(seconds * 1000);

        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        }
        System.out.println("Executing stopping worker");
        workerClass.terminate();
    }


}
