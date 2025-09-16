package org.example.concurrency.manipulations.countdownlatch.etl;

import java.util.Random;

public class EtlWorker {
    private final String chunk;
    Random rand = new Random();

    public EtlWorker(String chunk) {
        this.chunk = chunk;
    }

    public void load() {
        System.out.println("Loading chunk: " + chunk);
        sleep(rand.nextInt(7));
        System.out.println("Finished Loading chunk: " + chunk);
    }
    public void transform() {
        System.out.println("Transforming chunk: " + chunk);
        sleep(rand.nextInt(7));
        System.out.println("Finished Transforming chunk: " + chunk);
    }

    public void process()   {
        System.out.println("Processing chunk: " + chunk);
        sleep(rand.nextInt(7));
        System.out.println("Finished Processing chunk: " + chunk);
    }

    private void sleep(int seconds) {
        try {
            Thread.sleep(seconds * 1000L);
        }catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
    }
}
