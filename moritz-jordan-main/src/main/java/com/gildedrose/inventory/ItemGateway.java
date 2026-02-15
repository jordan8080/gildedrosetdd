package com.gildedrose.inventory;

import com.gildedrose.inventory.items.RelicItem;

public interface ItemGateway {

    RelicItem[] getRelicItems();

    Item[] getInventory();

    void saveInventory(Item[] items, RelicItem[] relicItems);

    Item findItem(String type, int quality);

    void deleteItem(Item item);
}
