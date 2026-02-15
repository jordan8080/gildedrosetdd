package com.gildedrose.inventory.items;

import com.gildedrose.inventory.PerishableItem;

import java.util.List;

public class ConjuredItem extends PerishableItem {

    public ConjuredItem(String name, int sellIn, int quality, int basePrice, List<String> attributes) {
        super(name, sellIn, quality, basePrice, attributes);
    }

    @Override
    public void update() {
        // Décrémente le nombre de jours restant
        this.sellIn--;

        // Si l'attribut REVERSE_DECAY est présent, on augmente la qualité
        if (this.attributes.contains("REVERSE_DECAY")) {
            this.quality++;
            this.limitQuality(0, 50);
            return;
        }

        // Dégradation normale
        int degradation = (this.sellIn < 0) ? 4 : 2;

        this.quality -= degradation;
        this.limitQuality(0, 50);
    }
}
