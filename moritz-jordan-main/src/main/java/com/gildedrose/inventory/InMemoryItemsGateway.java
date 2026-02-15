package com.gildedrose.inventory;

import com.gildedrose.inventory.items.*;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class InMemoryItemsGateway implements ItemGateway {

    private List<Item> items = new ArrayList<>(Arrays.asList(
            new GenericItem("Generic Item 1", 5, 3, 10, List.of()),
            new GenericItem("Generic Item 2", -2, 6, 10, List.of()),
            new GenericItem("Generic Item 3", 6, 0, 10, List.of()),
            new AgedItem("Aged Brie", 5, 6, 20, List.of()),
            new AgedItem("Aged Brie", 5, 50, 20, List.of()),
            new LegendaryItem("Sulfuras", 10, 50, List.of()),
            new EventItem("Backstage passes 1", 12, 10, 10, List.of()),
            new EventItem("Backstage passes 3", 8, 10, 10, List.of()),
            new EventItem("Backstage passes 4", 4, 10, 10, List.of()),
            new EventItem("Backstage passes 6", 0, 10, 10, List.of()),
            new ConjuredItem("Conjured Mana Cake", 5, 6, 10, List.of()),
            new ConjuredItem("Expired Conjured", -3, 12, 10, List.of())
    ));

    private List<RelicItem> relicItems = new ArrayList<>(Arrays.asList(
            new RelicItem("Relic Item 1"),
            new RelicItem("Relic Item 2")
    ));

    /* ===================== LECTURE ===================== */

    @Override
    public RelicItem[] getRelicItems() {
        return relicItems.toArray(new RelicItem[0]);
    }

    @Override
    public Item[] getInventory() {
        return items.toArray(new Item[0]);
    }

    /* ===================== ÉCRITURE ===================== */

    @Override
    public void saveInventory(Item[] newItems, RelicItem[] newRelicItems) {
        items = new ArrayList<>(Arrays.asList(newItems));
        relicItems = new ArrayList<>(Arrays.asList(newRelicItems));
    }

    /* ===================== MÉTIER ===================== */

    @Override
    public Item findItem(String type, int quality) {
        for (Item item : items) {
            if (item.getClass().getSimpleName().equalsIgnoreCase(type)
                    && item.getQuality() == quality) {
                return item;
            }
        }
        return null;
    }

    @Override
    public void deleteItem(Item item) {
        items.removeIf(i -> i.getName().equals(item.getName())
                && i.getQuality() == item.getQuality());
    }
}
