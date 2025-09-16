package org.example.concurrency.moneytransfer.reentranlock;


import java.util.concurrent.TimeUnit;
import java.util.concurrent.locks.ReentrantLock;

public class SimulateWaitLoopForDeadlockAvoidance {
    public static void main(String[] args) {
        Person alice = new Person("Alice", 5000, new ReentrantLock());
        Person bob = new Person("Bob", 3000, new ReentrantLock());

        new Thread(() -> transferMoney(bob, alice, 500)).start();
        new Thread(() -> transferMoney(alice, bob, 1000)).start();


    }

    private static void transferMoney(Person from, Person to, int amount) {
        boolean success = false;
        while (true) {

            try {
                if (from.getLock().tryLock(500, TimeUnit.MILLISECONDS)) {
                    System.out.println("Lock acquired on " + from.getName());
                    try {
                        if (to.getLock().tryLock(500, TimeUnit.MILLISECONDS)) {
                            System.out.println("Lock acquired on " + to.getName());
                            try {
                                if (from.getBalance() >= amount) {

                                    from.withdraw(amount);
                                    to.deposit(amount);
                                    System.out.println("Transferred $" + amount + " from " + from.getName() + " to " + to.getName());
                                } else {
                                    System.out.println(from.getName() + " has insufficient funds to transfer $" + amount);
                                }

                                success = true; // transfer successful, exit loop
                            } finally {
                                to.getLock().unlock();
                                System.out.println("Lock released on " + to.getName());
                            }
                        }
                    } finally {
                        from.getLock().unlock();
                        System.out.println("Lock released on " + from.getName());
                    }
                }
                if (success) break;
                Thread.sleep(100); // wait a bit before retrying

            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
            }
        }
    }
}
