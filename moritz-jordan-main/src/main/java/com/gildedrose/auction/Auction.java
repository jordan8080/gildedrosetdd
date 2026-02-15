package com.gildedrose.auction;

import com.gildedrose.inventory.Item;

public class Auction {

    private final Item item;
    private float currentBid;
    private int bidCount;
    private final AuctionCallback callback;

    private static final int MAX_BIDS = 3;
    private static final float MIN_INCREMENT = 0.10f; // 10 %

    public Auction(Item item, float startingPrice, AuctionCallback callback) {
        if (item == null) throw new IllegalArgumentException("Item ne peut pas être null");
        if (startingPrice < 0) throw new IllegalArgumentException("Prix de départ invalide");
        if (callback == null) throw new IllegalArgumentException("Callback requis");

        this.item = item;
        this.currentBid = startingPrice;
        this.bidCount = 0;
        this.callback = callback;
    }

    public Item getItem() {
        return item;
    }

    public float getCurrentBid() {
        return currentBid;
    }

    public int getBidCount() {
        return bidCount;
    }

    /**
     * Reçoit une offre pour l'enchère.
     * @param amount Montant proposé
     * @throws IllegalArgumentException si offre insuffisante
     */
    public void receiveBid(float amount) {
        if (amount <= 0) {
            throw new IllegalArgumentException("Montant doit être supérieur à 0");
        }

        if (bidCount == 0) {
            if (amount < currentBid) {
                throw new IllegalArgumentException("Offre insuffisante pour démarrer l'enchère");
            }
        } else {
            float minRequired = currentBid * (1 + MIN_INCREMENT);
            if (amount < minRequired) {
                throw new IllegalArgumentException(
                        String.format("Offre insuffisante. Minimum requis : %.2f", minRequired)
                );
            }
        }

        currentBid = amount;
        bidCount++;

        if (bidCount >= MAX_BIDS) {
            callback.finishAuction(this, currentBid);
        }
    }

    /**
     * Interface callback pour notifier la fin de l'enchère.
     */
    public interface AuctionCallback {
        void finishAuction(Auction auction, float finalPrice);
    }
}
