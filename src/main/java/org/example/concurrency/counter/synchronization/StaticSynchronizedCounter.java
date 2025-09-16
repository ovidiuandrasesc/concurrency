package org.example.concurrency.counter.synchronization;

public class StaticSynchronizedCounter {
    private static int count = 0;

    public static synchronized void increment() {
        count++;
    }

    public static synchronized int getCount() {
        return count;
    }
}
