package com.gildedrose.inventory;

import com.gildedrose.inventory.items.RelicItem;
import com.gildedrose.sales.BalanceGateway;

public class InventoryInteractor implements InventoryInputBoundary {

    private static final float RELIC_DAILY_VALUE = 100f;

    private final ItemGateway itemGateway;
    private final InventoryOutputBoundary view;
    private final BalanceGateway balanceGateway;

    public InventoryInteractor(InventoryOutputBoundary view,
                               ItemGateway itemGateway,
                               BalanceGateway balanceGateway) {
        this.view = view;
        this.itemGateway = itemGateway;
        this.balanceGateway = balanceGateway;
    }

    @Override
    public void updateInventory() {

        Item[] items = safeItems(itemGateway.getInventory());
        RelicItem[] relicItems = safeRelics(itemGateway.getRelicItems());

        updatePerishableItems(items);
        processRelics(relicItems);

        itemGateway.saveInventory(items, relicItems);
    }

    @Override
    public void displayInventory() {

        Item[] items = safeItems(itemGateway.getInventory());
        RelicItem[] relics = safeRelics(itemGateway.getRelicItems());

        ItemResponse[] itemResponses = mapToItemResponses(items);
        RelicResponse[] relicResponses = mapToRelicResponses(relics);

        view.displayInventory(itemResponses, relicResponses);
    }

    /* ==================== MÉTHODES PRIVÉES ==================== */

    private void updatePerishableItems(Item[] items) {
        for (Item item : items) {
            if (item instanceof PerishableItem perishableItem) {
                perishableItem.update();
            }
        }
    }

    private void processRelics(RelicItem[] relicItems) {
        for (RelicItem relic : relicItems) {
            if (relic != null) {
                balanceGateway.addToBalance(RELIC_DAILY_VALUE);
            }
        }
    }

    private ItemResponse[] mapToItemResponses(Item[] items) {

        ItemResponse[] responses = new ItemResponse[items.length];

        for (int i = 0; i < items.length; i++) {

            Item current = items[i];

            ItemResponse response = new ItemResponse(
                    current.name,
                    current.quality,
                    current.basePrice,
                    current.attributes
            );

            if (current instanceof PerishableItem perishableItem) {
                response.sellIn = perishableItem.sellIn;
            }

            responses[i] = response;
        }

        return responses;
    }

    private RelicResponse[] mapToRelicResponses(RelicItem[] relicItems) {

        RelicResponse[] responses = new RelicResponse[relicItems.length];

        for (int i = 0; i < relicItems.length; i++) {
            responses[i] = new RelicResponse(relicItems[i].name);
        }

        return responses;
    }

    private Item[] safeItems(Item[] items) {
        return items != null ? items : new Item[0];
    }

    private RelicItem[] safeRelics(RelicItem[] relics) {
        return relics != null ? relics : new RelicItem[0];
    }
}
