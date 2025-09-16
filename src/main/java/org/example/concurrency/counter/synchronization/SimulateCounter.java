package org.example.concurrency.counter.synchronization;

public class SimulateCounter {
    public static void main(String[] args) throws InterruptedException {

        runStaticCounter();
        runStaticSynchronizedCounter();

        System.out.println("Static Counter value "+ StaticCounter.getCount());
        System.out.println("Static Synchronized Counter value "+ StaticSynchronizedCounter.getCount());
    }

    public static void runStaticCounter() throws InterruptedException {
        Thread t1 = new Thread(() -> {
            for (int i = 0; i < 1000; i++) {
                StaticCounter.increment();
            }
        });
        Thread t2 = new Thread(() -> {
            for (int i=0; i< 1000; i++) {
                StaticCounter.increment();
            }
        });

        t1.start();t2.start();
        t1.join();t2.join();
    }

    public static void runStaticSynchronizedCounter() throws InterruptedException {
        Thread t1 = new Thread(() -> {
            for (int i = 0; i < 1000; i++) {
                StaticSynchronizedCounter.increment();
            }
        });
        Thread t2 = new Thread(() -> {
            for (int i=0; i< 1000; i++) {
                StaticSynchronizedCounter.increment();
            }
        });

        t1.start();t2.start();
        t1.join();t2.join();
    }
}