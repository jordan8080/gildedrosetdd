package com.gildedrose.inventory;

import java.util.Collections;
import java.util.List;

public abstract class Item {

    private final String name;
    private int quality;
    private final int basePrice;
    private final List<String> attributes;

    protected Item(String name,
                   int quality,
                   int basePrice,
                   List<String> attributes) {

        if (name == null || name.isBlank()) {
            throw new IllegalArgumentException("Le nom ne peut pas être vide");
        }

        if (basePrice < 0) {
            throw new IllegalArgumentException("Le prix de base ne peut pas être négatif");
        }

        this.name = name;
        this.quality = quality;
        this.basePrice = basePrice;
        this.attributes = attributes != null
                ? List.copyOf(attributes)
                : Collections.emptyList();
    }

    /* ==================== GETTERS ==================== */

    public String getName() {
        return name;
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

    /* ==================== MÉTHODES MÉTIER ==================== */

    protected void increaseQuality(int amount) {
        quality += amount;
    }

    protected void decreaseQuality(int amount) {
        quality -= amount;
    }

    protected void limitQuality(int min, int max) {
        if (quality < min) {
            quality = min;
        }
        if (quality > max) {
            quality = max;
        }
    }

    public int getValue() {
        return basePrice + (quality * 10);
    }
}
