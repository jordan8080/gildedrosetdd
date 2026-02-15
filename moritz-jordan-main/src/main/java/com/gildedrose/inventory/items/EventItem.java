package com.gildedrose.inventory.items;

import com.gildedrose.inventory.PerishableItem;

import java.util.List;

public class EventItem extends PerishableItem {

    public EventItem(String name, Integer sellIn, Integer quality, Integer basePrice, List<String> attributes) {
        super(name, sellIn, quality, basePrice, attributes);
    }

    @Override
    public void update() {
        this.sellIn--;
        this.quality++;
        
        if (this.sellIn <= 10)
            this.quality++;
        if (this.sellIn <= 5)
            this.quality++;
        if (this.sellIn < 0)
            this.quality = 0;

        this.limitQuality(0, 50);
    }
}