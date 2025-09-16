package org.example.concurrency.moneytransfer.reentranlock;

import java.util.concurrent.locks.ReentrantLock;

public class SimulateWithLockOrdering {
    public static void main(String[] args) {
        Person alice = new Person("Alice", 1000, new ReentrantLock());
        Person bob = new Person("Bob", 1000, new ReentrantLock());

        new Thread(() -> transferMoney(alice, bob, 700)).start();
        new Thread(() -> transferMoney(bob, alice, 500)).start();

    }

    private static void transferMoney(Person from, Person to, double amount) {
        Person firstLock = from.getName().compareTo(to.getName()) < 0 ? from : to;
        Person secondLock = from.getName().compareTo(to.getName()) < 0 ? to : from;

        System.out.println("Attempting to lock " + firstLock.getName() + " then " + secondLock.getName());

        firstLock.getLock().lock();

        System.out.println("Lock acquired on " + firstLock.getName());
        try {
            System.out.println("Lock acquired on " + firstLock.getName());
            secondLock.getLock().lock();
            try {
                if (from.getBalance() >= amount) {
                    from.withdraw(amount);
                    to.deposit(amount);
                    System.out.println("Transferred $" + amount + " from " + from.getName() + " to " + to.getName());
                    System.out.println("Balance of " + from.getName() + ": $" + from.getBalance());

                } else {
                    System.out.println(from.getName() + " has insufficient funds to transfer $" + amount);
                }
            } finally {
                System.out.println("Lock released on " + firstLock.getName());
                secondLock.getLock().unlock();
            }
        } finally {
            firstLock.getLock().unlock();
            System.out.println("Lock released on " + firstLock.getName());
        }
    }
}
