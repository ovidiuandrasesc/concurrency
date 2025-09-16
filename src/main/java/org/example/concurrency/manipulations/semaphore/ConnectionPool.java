package org.example.concurrency.manipulations.semaphore;

import java.util.concurrent.Semaphore;

public class ConnectionPool {
    public static void main(String[] args) throws InterruptedException {
        final Semaphore semaphore = new Semaphore(2); // max 3 connections
        int connections = 10;

        for (int i = 0; i < connections; i++) {
            final int connectionId = i;
            new Thread(() -> connect(semaphore, connectionId)).start();
        }

        Thread.sleep(15000); // wait for all connections to finish
        System.out.println("All connection requests submitted.");
    }

    private static void connect(Semaphore semaphore, int connectionId) {
        try {
            System.out.println("Connecting " + connectionId + " to db ... ");
            semaphore.acquire();
            System.out.println("Connection " + connectionId + " succeeded ... ");
            Thread.sleep(2000); // simulate work
            System.out.println("Disconnecting " + connectionId + " from db ... ");
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        } finally {
            semaphore.release();
        }
    }
}
