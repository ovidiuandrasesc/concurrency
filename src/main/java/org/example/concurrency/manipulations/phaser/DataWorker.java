package org.example.concurrency.manipulations.phaser;

import java.util.Random;
import java.util.concurrent.Phaser;

public class DataWorker {
    private  final Phaser phaser;
    private final String name;

    public DataWorker(String name, Phaser phaser) {
        this.name = name;
        this.phaser = phaser;
    }

    public void doingWork() {
        System.out.println(name + " is starting work.");

        System.out.println("Registered partiesx: " + phaser.getRegisteredParties());
        loadData();
        phaser.arriveAndAwaitAdvance();

        System.out.println("Registered partiesy: " + phaser.getRegisteredParties());
        processData();
        phaser.arriveAndAwaitAdvance();

        System.out.println("Registered partiesz: " + phaser.getRegisteredParties());
        saveData();
        phaser.arriveAndDeregister(); // signal completion and deregister

        System.out.println(name + " has finished work.");
    }


    private void loadData() {
        System.out.println(name + " is now loading data.");
        sleep(new Random().nextInt(5) + 1);
    }

    private void saveData() {
        System.out.println(name + " is now saving data.");
        sleep(new Random().nextInt(5) + 1);
    }

    private void processData() {
        System.out.println(name + " is now processing data.");
        sleep(new Random().nextInt(5) + 1);
    }

    private void sleep(int seconds) {
        try {
            Thread.sleep(seconds * 1000L);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
    }
}
