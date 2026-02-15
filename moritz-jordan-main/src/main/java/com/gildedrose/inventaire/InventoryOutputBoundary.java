package com.gildedrose.inventory;

/**
 * Interface représentant la sortie (output boundary) du module inventaire.
 * Permet d’afficher la liste des articles et reliques disponibles.
 */
public interface InventoryOutputBoundary {

    /**
     * Affiche l’inventaire complet du magasin.
     *
     * @param items  Tableau d’ItemResponse représentant les articles
     * @param relics Tableau de RelicResponse représentant les reliques
     */
    void displayInventory(ItemResponse[] items, RelicResponse[] relics);
}
