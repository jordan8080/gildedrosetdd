package com.gildedrose.inventory;

import java.util.List;

public abstract class PerishableItem extends Item {

    private int sellIn;

    protected PerishableItem(String name,
                             int sellIn,
                             int quality,
                             int basePrice,
                             List<String> attributes) {

        super(name, quality, basePrice, attributes);

        if (sellIn < 0) {
            throw new IllegalArgumentException("sellIn ne peut pas être négatif");
        }

        this.sellIn = sellIn;
    }

    public int getSellIn() {
        return sellIn;
    }

    protected void decreaseSellIn() {
        if (sellIn > 0) {
            sellIn--;
        }
    }

    protected boolean isExpired() {
        return sellIn <= 0;
    }

    
    public abstract void update();
}
