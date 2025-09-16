package org.example.concurrency.manipulations.phaser;

import java.util.Random;
import java.util.concurrent.Phaser;

public class MultiplePhases {
    public static void main(String []args) {
        Phaser phaser = new Phaser();

        phaser.register(); // main thread registering itself

        System.out.println("Starting phase 1");

        Thread phase1Worker1 = registerNewPhase(phaser, "phase 1");
        Thread phase1Worker2 = registerNewPhase(phaser, "phase 1");
        phase1Worker1.start();
        phase1Worker2.start();

        phaser.arriveAndAwaitAdvance(); // main thread waiting for phase 1 to complete
        System.out.println("Phase 1 completed");

        System.out.println("Starting phase 2");
        Thread phase2Worker1 = registerNewPhase(phaser, "phase 2");
        Thread phase2Worker2 = registerNewPhase(phaser, "phase 2");
        Thread phase2Worker3 = registerNewPhase(phaser, "phase 2");
        phase2Worker1.start();
        phase2Worker2.start();
        phase2Worker3.start();

        phaser.arriveAndAwaitAdvance(); // main thread waiting for phase 2 to complete
        System.out.println("Phase 2 completed");
    }

    private static Thread registerNewPhase(Phaser phaser, String phaseName) {
        phaser.register();
        return new Thread(() -> {
            try {

                // try randomly register a new phase
                registerNewRandomPhase(phaser);

                System.out.println("Phase " + phaseName + " started by " + Thread.currentThread().getName());
                System.out.println("Doing work... on - " + Thread.currentThread().getName());

                sleep(new Random().nextInt(0, 5)); // simulating work

                System.out.println("Phase " + phaseName +" Finalize doing work... on - " + Thread.currentThread().getName());
            }
            finally {
                phaser.arriveAndDeregister();
            }
        });
    }

    private static void registerNewRandomPhase(Phaser phaser) {
        int random = new Random().nextInt(0, 3);
        if( random == 2 ) {
            System.out.println("Registering a RANDOM Phase, like a logger..");
            registerNewPhase(phaser, "RANDOM").start();
        }

    }

    private static void sleep(int seconds) {
        try {
            Thread.sleep(seconds * 1000L);
        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        }
    }
}
