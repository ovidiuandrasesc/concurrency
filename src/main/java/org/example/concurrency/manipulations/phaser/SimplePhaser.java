package org.example.concurrency.manipulations.phaser;

import java.util.concurrent.Phaser;

public class SimplePhaser {
    public static void main(String[] args) {
        Phaser phaser = new Phaser(1); // 1 registered party (main thread)
        phaser.bulkRegister(3);        // register 3 worker parties (total registered now 4)

        for (int i = 0; i < 3; i++) {
            int id = i;
            new Thread(() -> {
                System.out.println("Worker " + id + " phase 0 work");
                phaser.arriveAndAwaitAdvance(); // wait for all parties at phase 0

                System.out.println("Worker " + id + " phase 1 work");
                phaser.arriveAndAwaitAdvance(); // wait for phase 1
                // optionally deregister when finished:
                phaser.arriveAndDeregister(); // leave after phase 1
            }).start();
        }

        // main thread participates too:
        System.out.println("Main doing phase 0 work");
        phaser.arriveAndAwaitAdvance(); // main waits with workers

        System.out.println("Main doing phase 1 work");
        phaser.arriveAndAwaitAdvance();

        // deregister main
        phaser.arriveAndDeregister();
        System.out.println("Main finished; registered parties: " + phaser.getRegisteredParties());
    }
}
