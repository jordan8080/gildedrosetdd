package com.gildedrose.sales;

public class InMemoryBalanceGateway implements BalanceGateway {
    private float balance;

    public InMemoryBalanceGateway(float initialBalance) {
        this.balance = initialBalance;
    }

    public InMemoryBalanceGateway() {
        this(0f);
    }

    @Override
    public float getBalance() {
        return balance;
    }

    @Override
    public void addToBalance(float amount) {
        if (amount < 0) throw new IllegalArgumentException("Le montant ne peut pas être négatif");
        balance += amount;
    }
}
