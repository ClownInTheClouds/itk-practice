package itk.practice.javacore.multithread;

import java.util.concurrent.atomic.AtomicLong;

public class BankAccount {

    private static final AtomicLong ID_GENERATOR = new AtomicLong(1);

    private final long id;
    private final AtomicLong balance;

    public BankAccount(long initialBalance) {
        if (initialBalance < 0) {
            throw new IllegalArgumentException("Initial balance must not be negative");
        }
        this.id = ID_GENERATOR.getAndIncrement();
        this.balance = new AtomicLong(initialBalance);
    }

    public long getId() {
        return id;
    }

    public long getBalance() {
        return balance.get();
    }

    public synchronized long deposit(long amount) {
        if (amount <= 0) {
            throw new IllegalArgumentException("Amount must be positive: " + amount);
        }
        return balance.addAndGet(amount);
    }

    public synchronized long withdraw(long amount) {
        if (amount <= 0) {
            throw new IllegalArgumentException("Amount must be positive: " + amount);
        }
        if (balance.get() < amount) {
            throw new InsufficientFundsException("Not enough funds: requested " + amount + ", available " + balance.get());
        }
        return balance.addAndGet(-amount);
    }

    @Override
    public String toString() {
        return "BankAccount{id=" + getId() + ", balance=" + getBalance() + "}";
    }
}