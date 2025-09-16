package org.example.concurrency.counter.lock;

import java.util.concurrent.TimeUnit;
import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReentrantLock;

public class SimulateDeadlockAvoidance {
    private static final Lock lock1 = new ReentrantLock();
    private static final Lock lock2 = new ReentrantLock();

    public  static  void main(String[] args) {
        new Thread(() -> task("thread-1", lock1, lock2)).start();
        new Thread(() -> task("thread-2", lock2, lock1)).start();
    }

    private static void task(String name, Lock first, Lock second) {
        try {
            if(first.tryLock(500, TimeUnit.MILLISECONDS)) {
                System.out.println(name +" got "+ first);
                Thread.sleep(500);

                if(second.tryLock(1500, TimeUnit.MILLISECONDS))
                {
                    try {
                        System.out.println(name + " got " + second + " and is working!");
                    } finally {
                        second.unlock();
                        System.out.println(name + " released " + second);
                    }
                } else {
                    System.out.println(name + " could NOT get " + second + " (timeout).");
                }

                first.unlock();
                System.out.println(name + " released " + first);
            } else {
                System.out.println(name + " could NOT get " + first + " (timeout).");
            }
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }

    }

}
