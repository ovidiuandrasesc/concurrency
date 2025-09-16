package org.example.concurrency.moneytransfer.syncronize;

public class SimulateMoneyTransfer {

    public static void main(String[] args) throws InterruptedException {

        Person alice = new Person("Alice", 1000);
        Person bob = new Person("Bob", 1000);
        transferMoney(
                () -> transferMoneySynchronized(alice, bob, 100),
                () -> transferMoneySynchronized(bob, alice, 200)
        );
        System.out.println(alice.getName() + " has $" + alice.getMoney());
        System.out.println(bob.getName() + " has $" + bob.getMoney());


        Person charlie = new Person("Charlie", 1000);
        Person dave = new Person("Dave", 1000);
        transferMoney(
                () -> transferMoneySynchronizedCausingDeadlock(charlie, dave, 100),
                () -> transferMoneySynchronizedCausingDeadlock(dave, charlie, 200)
        );

        System.out.println(charlie.getName() + " has $" + charlie.getMoney());
        System.out.println(dave.getName() + " has $" + dave.getMoney());
    }

    private static void transferMoney(Runnable task1, Runnable task2) throws InterruptedException {
        Thread t1 = new Thread(task1);
        Thread t2 = new Thread(task2);

        t1.start();
        t2.start();

        t1.join();
        t2.join();
    }

    public static void transferMoneySynchronized(Person from, Person to, double amount) {
        synchronized (from) {
            synchronized (to) {
                if (from.getMoney() >= amount) {
                    from.setMoney(from.getMoney() - amount);
                    to.setMoney(to.getMoney() + amount);
                    System.out.println("Transferred $" + amount + " from " + from.getName() + " to " + to.getName());
                } else {
                    System.out.println(from.getName() + " has insufficient funds to transfer $" + amount);
                }
            }
        }
    }

    public static void transferMoneySynchronizedCausingDeadlock(Person from, Person to, double amount) {
        synchronized (from) {
            try { Thread.sleep(100);} catch (InterruptedException _) {};
            synchronized (to) {
                if (from.getMoney() >= amount) {
                    from.setMoney(from.getMoney() - amount);
                    to.setMoney(to.getMoney() + amount);
                    System.out.println("Transferred $" + amount + " from " + from.getName() + " to " + to.getName());
                } else {
                    System.out.println(from.getName() + " has insufficient funds to transfer $" + amount);
                }
            }
        }
    }
}
