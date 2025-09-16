package org.example.concurrency.manipulations.threadpool;

public interface Worker {
    void doingWork() throws InterruptedException;
}
