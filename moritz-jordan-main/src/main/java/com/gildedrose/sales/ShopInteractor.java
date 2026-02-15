package com.gildedrose.sales;

import com.gildedrose.inventory.Item;
import com.gildedrose.inventory.ItemGateway;
import com.gildedrose.sales.communication.NotificationGateway;

public class ShopInteractor implements SalesInputBoundary {

    private final ItemGateway itemGateway;
    private final ShopOutputBoundary view;
    private final BalanceGateway balanceGateway;
    private final NotificationGateway notificationGateway;

    public ShopInteractor(ShopOutputBoundary view,
                          ItemGateway itemGateway,
                          BalanceGateway balanceGateway,
                          NotificationGateway notificationGateway) {
        this.view = view;
        this.itemGateway = itemGateway;
        this.balanceGateway = balanceGateway;
        this.notificationGateway = notificationGateway;
    }

    @Override
    public void sellItem(SellItemRequest request) throws ItemNotFoundException {

        if (request == null) {
            throw new IllegalArgumentException("La requête ne peut pas être nulle");
        }

        Item item = itemGateway.findItem(request.getType(), request.getQuality());

        if (item == null) {
            throw new ItemNotFoundException("Article non trouvé : "
                    + request.getType() + " (qualité : " + request.getQuality() + ")");
        }

        itemGateway.deleteItem(item);

        balanceGateway.addToBalance(item.getValue());

        notificationGateway.sendNotification(
                "Vente effectuée : " + item.getName()
                        + " | Prix : " + item.getValue()
        );

        displayBalance();
    }

    @Override
    public void displayBalance() {
        view.displayBalance(balanceGateway.getBalance());
    }
}
