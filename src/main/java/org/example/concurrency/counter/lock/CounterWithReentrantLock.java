package org.example.concurrency.counter.lock;

import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReentrantLock;

public class CounterWithReentrantLock {

    private static final Lock lock = new ReentrantLock();
    private static int count = 0;


    public static void increment() {
        lock.lock();
        try {
            count++;
        } finally {
            lock.unlock();
        }
    }

    public static int getCount() {
            return count;
    }
}
