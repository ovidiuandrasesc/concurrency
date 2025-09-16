package org.example.concurrency.moneytransfer.reentranlock;

import java.util.concurrent.locks.Lock;

public class Person {
    private double balance;
    private final String name;
    private final Lock lock;

    Person(String name, double money, Lock lock) {
        this.name = name;
        this.balance = money;
        this.lock = lock;
    }

    public double getBalance() {
        return balance;
    }

    public String getName() {
        return name;
    }

    public void withdraw(double amount) {
        this.balance -= amount;
    }

    public void deposit(double amount) {
        this.balance += amount;
    }

    public Lock getLock() {
        return lock;
    }
}
