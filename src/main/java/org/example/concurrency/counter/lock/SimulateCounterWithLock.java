package org.example.concurrency.counter.lock;

public class SimulateCounterWithLock {
    public static void main(String[] args) throws InterruptedException {
        Thread thread1 = new Thread(() -> {
            for (int i = 0; i < 10000; i++) {
                CounterWithReentrantLock.increment();
            }
        });

        Thread thread2 = new Thread(() -> {
            for (int i = 0; i < 10000; i++) {
                CounterWithReentrantLock.increment();
            }
        });

        thread1.start();
        thread2.start();

        thread1.join();
        thread2.join();

        System.out.println("Final count: " + CounterWithReentrantLock.getCount());
    }
}
