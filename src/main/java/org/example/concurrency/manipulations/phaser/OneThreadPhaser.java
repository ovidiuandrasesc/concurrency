package org.example.concurrency.manipulations.phaser;

import java.util.concurrent.Phaser;

public class OneThreadPhaser {
    public static void main(String [] args) {

        Phaser phaser = new Phaser(1);
        DataWorker dataWorker = new DataWorker("worker-1", phaser);

        new Thread(dataWorker::doingWork).start();

        System.out.println("Registered parties main1: " + phaser.getRegisteredParties());
        System.out.println("Main thread waiting for phase 0 to complete...");
        phaser.arriveAndAwaitAdvance();

        System.out.println("Registered parties main2: " + phaser.getRegisteredParties());
        System.out.println("All phases completed. Main thread proceeding...");
    }
}
