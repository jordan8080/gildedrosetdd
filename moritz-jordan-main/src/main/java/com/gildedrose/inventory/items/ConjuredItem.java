package com.gildedrose.inventory.items;

import com.gildedrose.inventory.PerishableItem;
import java.util.List;

public class ConjuredItem extends PerishableItem {

    public ConjuredItem(String name, Integer sellIn, Integer quality, Integer basePrice, List<String> attributes) {
        super(name, sellIn, quality, basePrice, attributes);
    }

    @Override
    public void update() {
        this.sellIn--;

        if (this.attributes.contains("REVERSE_DECAY")) {
            this.quality++;
            this.limitQuality(0, 50);
            return;
        }

        int degradation = 2;
        if (this.sellIn < 0) {
            degradation = 4;
        }

        this.quality -= degradation;
        this.limitQuality(0, 50);
    }
}