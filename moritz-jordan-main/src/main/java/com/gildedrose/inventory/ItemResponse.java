package com.gildedrose.inventory;

import java.util.Collections;
import java.util.List;

public class ItemResponse {

    private final String name;
    private final Integer sellIn; // peut être null si non périssable
    private final int quality;
    private final int basePrice;
    private final List<String> attributes;

    public ItemResponse(String name,
                        Integer sellIn,
                        int quality,
                        int basePrice,
                        List<String> attributes) {

        if (name == null || name.isBlank()) {
            throw new IllegalArgumentException("Le nom ne peut pas être vide");
        }

        this.name = name;
        this.sellIn = sellIn;
        this.quality = quality;
        this.basePrice = basePrice;
        this.attributes = attributes != null
                ? List.copyOf(attributes)
                : Collections.emptyList();
    }

    public ItemResponse(String name,
                        int quality,
                        int basePrice,
                        List<String> attributes) {
        this(name, null, quality, basePrice, attributes);
    }

    /* ==================== GETTERS ==================== */

    public String getName() {
        return name;
    }

    public Integer getSellIn() {
        return sellIn;
    }

    public int getQuality() {
        return quality;
    }

    public int getBasePrice() {
        return basePrice;
    }

    public List<String> getAttributes() {
        return attributes;
    }
}
