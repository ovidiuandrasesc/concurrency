package org.example.concurrency.future.simplefuture.workers;

import java.util.List;

public interface Worker {
    List<Integer> doingWork() throws InterruptedException;
}
