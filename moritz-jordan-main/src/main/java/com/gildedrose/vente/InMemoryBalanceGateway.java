package com.gildedrose.sales;

/**
 * Implémentation en mémoire du BalanceGateway.
 * Permet de gérer le solde du magasin.
 */
public class InMemoryBalanceGateway implements BalanceGateway {

    private float balance;

    /**
     * Crée un solde initialisé.
     *
     * @param initialBalance solde de départ (>= 0)
     */
    public InMemoryBalanceGateway(float initialBalance) {
        if (initialBalance < 0) {
            throw new IllegalArgumentException("Le solde initial ne peut pas être négatif");
        }
        this.balance = initialBalance;
    }

    /**
     * Crée un solde initialisé à 0.
     */
    public InMemoryBalanceGateway() {
        this(0f);
    }

    @Override
    public float getBalance() {
        return balance;
    }

    @Override
    public void addToBalance(float amount) {
        if (amount < 0) {
            throw new IllegalArgumentException("Le montant ajouté ne peut pas être négatif");
        }
        this.balance += amount;
    }
}
