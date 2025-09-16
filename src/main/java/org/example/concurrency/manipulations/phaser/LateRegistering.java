package org.example.concurrency.manipulations.phaser;

import java.util.concurrent.Phaser;

public class LateRegistering {
    public static void main(String [] args){
        Phaser phaser = new Phaser(1); // main thread

        new Thread(() -> {
            phaser.register();
            System.out.println("Late worker registered during phase " + phaser.getPhase());
            sleep(3);
            System.out.println("Late worker arrives.");
            phaser.arriveAndAwaitAdvance(); // must join current phase
        }).start();

        System.out.println("Main waiting...");
        sleep(1); // give the late worker time to register
        phaser.arriveAndAwaitAdvance(); // main waits
        System.out.println("Phase completed!");
    }

    private static void sleep(int seconds) {
        try {
            Thread.sleep(seconds * 1000L);
        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        }
    }
}
