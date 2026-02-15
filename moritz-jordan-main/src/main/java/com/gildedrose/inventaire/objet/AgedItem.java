package com.gildedrose.inventory.items;

import com.gildedrose.inventory.PerishableItem;

import java.util.List;

public class AgedItem extends PerishableItem {

    public AgedItem(String name, Integer sellIn, Integer quality, Integer basePrice, List<String> attributes) {
        super(name, sellIn, quality, basePrice, attributes);
    }

    @Override
    public void update() {
        this.sellIn--;
        this.quality++;
        this.limitQuality(0, 50);
    }
    
}
