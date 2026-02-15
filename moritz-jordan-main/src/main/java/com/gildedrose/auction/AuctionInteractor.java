package com.gildedrose.auction;

import com.gildedrose.inventory.Item;
import com.gildedrose.inventory.ItemGateway;
import com.gildedrose.sales.BalanceGateway;
import com.gildedrose.sales.communication.NotificationGateway;

import java.util.ArrayList;
import java.util.List;

public class AuctionInteractor implements AuctionInputBoundary, Auction.AuctionCallback {

    private final ItemGateway itemGateway;
    private final BalanceGateway balanceGateway;
    private final NotificationGateway notificationGateway;
    private final List<Auction> activeAuctions = new ArrayList<>();

    public AuctionInteractor(ItemGateway itemGateway,
                             BalanceGateway balanceGateway,
                             NotificationGateway notificationGateway) {

        if (itemGateway == null || balanceGateway == null || notificationGateway == null) {
            throw new IllegalArgumentException("Tous les paramètres sont requis");
        }

        this.itemGateway = itemGateway;
        this.balanceGateway = balanceGateway;
        this.notificationGateway = notificationGateway;
    }

    /* ===================== MÉTHODES DU BOUNDARY ===================== */

    @Override
    public void startAuction(String itemType, int itemQuality, float startingBid) {

        Item item = itemGateway.findItem(itemType, itemQuality);

        if (item == null) {
            throw new IllegalArgumentException("Article non trouvé");
        }

        itemGateway.deleteItem(item);

        Auction auction = new Auction(item, startingBid, this);
        activeAuctions.add(auction);

        notificationGateway.sendNotification("Enchère démarrée : " + item.getName());
    }

    @Override
    public void placeBid(String itemType, int itemQuality, float amount) {

        Auction auction = findActiveAuction(itemType, itemQuality);

        if (auction == null) {
            throw new IllegalArgumentException("Aucune enchère pour cet article");
        }

        auction.receiveBid(amount);
    }

    /* ===================== CALLBACK DU DOMAINE ===================== */

    @Override
    public void finishAuction(Auction auction, float winningBid) {

        balanceGateway.addToBalance(winningBid);
        activeAuctions.remove(auction);

        notificationGateway.sendNotification(
                "Enchère terminée : " + auction.getItem().getName() + " vendu " + winningBid
        );
    }

    /* ===================== MÉTHODES PRIVÉES ===================== */

    private Auction findActiveAuction(String itemType, int itemQuality) {
        for (Auction auction : activeAuctions) {
            Item i = auction.getItem();
            if (i.getClass().getSimpleName().equalsIgnoreCase(itemType)
                    && i.getQuality() == itemQuality) {
                return auction;
            }
        }
        return null;
    }
}
