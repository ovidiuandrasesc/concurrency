package org.example.concurrency.counter.synchronization;

public class StaticCounter {
    private static int count = 0;

    public static void increment() {
        count++;
    }

    public static int getCount() {
        return count;
    }
}
