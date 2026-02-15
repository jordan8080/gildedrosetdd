package com.gildedrose.auction;

/**
 * Interface représentant les actions possibles sur le module d'enchères.
 * Implémentée par l'interactor pour la Clean Architecture.
 */
public interface AuctionInputBoundary {

    /**
     * Démarre une enchère pour un article existant.
     *
     * @param itemType    Type de l'article (nom de la classe)
     * @param itemQuality Qualité de l'article
     * @param startingBid Prix de départ
     * @throws IllegalArgumentException si l'article n'existe pas ou prix invalide
     */
    void startAuction(String itemType, int itemQuality, float startingBid);

    /**
     * Place une offre sur une enchère existante.
     *
     * @param itemType    Type de l'article (nom de la classe)
     * @param itemQuality Qualité de l'article
     * @param amount      Montant de l'offre
     * @throws IllegalArgumentException si aucune enchère n'existe ou offre insuffisante
     */
    void placeBid(String itemType, int itemQuality, float amount);
}
