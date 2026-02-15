package com.gildedrose.inventory.items;

import com.gildedrose.inventory.PerishableItem;

import java.util.List;

public class EventItem extends PerishableItem {

    public EventItem(String name, int sellIn, int quality, int basePrice, List<String> attributes) {
        super(name, sellIn, quality, basePrice, attributes);
    }

    @Override
    public void update() {
        // Décrémente le nombre de jours restant
        this.sellIn--;

        // Augmente la qualité en fonction du nombre de jours restants
        this.quality++;

        if (this.sellIn <= 10) this.quality++;
        if (this.sellIn <= 5) this.quality++;
        if (this.sellIn < 0) this.quality = 0;

        // Limite la qualité entre 0 et 50
        this.limitQuality(0, 50);
    }
}
