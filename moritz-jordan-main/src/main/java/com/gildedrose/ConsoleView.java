package com.gildedrose;

import com.gildedrose.inventory.InventoryOutputBoundary;
import com.gildedrose.inventory.ItemResponse;
import com.gildedrose.inventory.RelicResponse;
import com.gildedrose.sales.ShopOutputBoundary;

import java.util.List;

public class ConsoleView implements ShopOutputBoundary, InventoryOutputBoundary {

    @Override
    public void displayInventory(ItemResponse[] items, RelicResponse[] relics) {

        System.out.println("\n========== INVENTAIRE ==========");

        displayItems(items);
        displayRelics(relics);

        System.out.println("================================\n");
    }

    private void displayItems(ItemResponse[] items) {

        System.out.println("\nArticles en stock :");

        if (items == null || items.length == 0) {
            System.out.println("Aucun article en stock.");
            return;
        }

        for (ItemResponse item : items) {
            displaySingleItem(item);
        }
    }

    private void displaySingleItem(ItemResponse item) {

        if (item == null) return;

        System.out.println("\n- " + item.name);

        if (item.sellIn != null) {
            System.out.println("  Durée restante : " + item.sellIn + " jours");
        }

        System.out.println("  Qualité : " + item.quality);
        System.out.println("  Prix de base : " + formatPrice(item.basePrice));

        displayAttributes(item.attributes);
    }

    private void displayAttributes(List<String> attributes) {

        if (attributes == null || attributes.isEmpty()) {
            System.out.println("  Aucun attribut.");
            return;
        }

        for (int i = 0; i < attributes.size(); i++) {
            System.out.println("  Attribut " + (i + 1) + " : " + attributes.get(i));
        }
    }

    private void displayRelics(RelicResponse[] relics) {

        if (relics == null || relics.length == 0) {
            return;
        }

        System.out.println("\nReliques :");

        for (RelicResponse relic : relics) {
            if (relic != null) {
                System.out.println("- " + relic.name);
            }
        }
    }

    @Override
    public void displayBalance(float balance) {
        System.out.println("\nSolde du magasin : " + formatPrice(balance) + "\n");
    }

    private String formatPrice(float value) {
        return String.format("%.2f pièces d'or", value);
    }
}
