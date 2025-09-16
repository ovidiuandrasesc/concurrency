package org.example.concurrency.moneytransfer.syncronize;

public class Person {
    private double money;
    private final String name;

    Person(String name, double money) {
        this.name = name;
        this.money = money;
    }

    public double getMoney() {
        return money;
    }

    public String getName() {
        return name;
    }

    public void setMoney(double money) {
        this.money = money;
    }

}


