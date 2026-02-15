package com.gildedrose.inventory;

import com.gildedrose.inventory.items.RelicItem;

/**
 * Interface représentant le gateway pour accéder aux articles et reliques.
 * Permet de découpler la source de données (mémoire, fichier, DB) du reste de l'application.
 */
public interface ItemGateway {

    /**
     * Récupère toutes les reliques disponibles dans l'inventaire.
     * 
     * @return tableau de Reliques
     */
    RelicItem[] getRelicItems();

    /**
     * Récupère tous les items disponibles dans l'inventaire.
     * 
     * @return tableau d'Items
     */
    Item[] getInventory();

    /**
     * Sauvegarde l'inventaire complet (items et reliques).
     * 
     * @param items      tableau des items
     * @param relicItems tableau des reliques
     */
    void saveInventory(Item[] items, RelicItem[] relicItems);

    /**
     * Recherche un item dans l'inventaire selon son type et sa qualité.
     * 
     * @param type    nom de la classe de l'item
     * @param quality qualité de l'item
     * @return l'item correspondant, ou null si non trouvé
     */
    Item findItem(String type, int quality);

    /**
     * Supprime un item de l'inventaire.
     * 
     * @param item item à supprimer
     */
    void deleteItem(Item item);
}
