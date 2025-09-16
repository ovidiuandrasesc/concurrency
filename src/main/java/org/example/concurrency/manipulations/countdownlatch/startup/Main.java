package org.example.concurrency.manipulations.countdownlatch.startup;

import java.util.concurrent.CountDownLatch;

public class Main {
    public static void main(String[] args) throws InterruptedException {
        int nrOfWorkers = 3;
        CountDownLatch countDownLatch = new CountDownLatch(nrOfWorkers);

        System.out.println("System starting...");

        new Thread(() -> {
            startDatabase();
            countDownLatch.countDown();
        }).start();

        new Thread(() -> {
            loadCache();
            countDownLatch.countDown();
        }).start();

        new Thread(() -> {
            startMessageQueue();
            countDownLatch.countDown();
        }).start();

        System.out.println("Waiting for services to start...");
        countDownLatch.await();
        System.out.println("System ready to accept requests...");
    }

    public static void startDatabase() {
        System.out.println("Database load starting...");
        sleep(3);
        System.out.println("Database  finished loading...");
    }

    public static void loadCache() {
        System.out.println("Cache loading starting...");
        sleep(2);
        System.out.println("Cache finished load...");
    }

    public static void startMessageQueue()  {
        System.out.println("Message queue loading...");
        sleep(4);
        System.out.println("Message queue finished loading...");
    }

    public static void sleep(int seconds) {
        try {
            Thread.sleep(seconds * 1000);
        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        }
    }
}
