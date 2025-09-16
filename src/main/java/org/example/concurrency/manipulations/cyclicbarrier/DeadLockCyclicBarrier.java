package org.example.concurrency.manipulations.cyclicbarrier;

import java.util.concurrent.CyclicBarrier;

public class DeadLockCyclicBarrier {
    public static void main(String[] args) {
        CyclicBarrier cyclicBarrier = new CyclicBarrier(2, () -> System.out.println("Continue after barrier"));

        new Thread(() -> {
            try {
                doWork();
                cyclicBarrier.await();
                doingAnotherWork();
                cyclicBarrier.await();
                doingLastWork();
                cyclicBarrier.await();
            }catch (Exception e){
                System.out.println("Exception happened");

            }
        }).start();

        new Thread(() -> {
            try {
                doWork();
                cyclicBarrier.await();
                doingAnotherWork();
                cyclicBarrier.await();
                doingLastWork();
                cyclicBarrier.await();
            }catch (Exception e){
                System.out.println("Exception happened");

            }
        }).start();


    }

    static void doWork() {
        System.out.println("Doing work");
    }

    static void doingAnotherWork() {
        System.out.println("Doing another work");
    }

    static void doingLastWork() {
        System.out.println("Doing last work");
    }

}
