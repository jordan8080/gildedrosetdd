package com.gildedrose.inventory;

import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.gildedrose.inventory.items.*;

import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

public class FileItemsGateway implements ItemGateway {

    private static final String FILE_PATH = "items.json";
    private final ObjectMapper mapper = new ObjectMapper();

    /* ===================== LECTURE ===================== */

    @Override
    public RelicItem[] getRelicItems() {
        try {
            JsonNode rootNode = readJson();
            List<RelicItem> relics = new ArrayList<>();

            for (JsonNode node : rootNode.path("inventory")) {
                if ("RelicItem".equals(node.path("category").asText())) {
                    String name = node.path("name").asText("Inconnu");
                    relics.add(new RelicItem(name));
                }
            }

            return relics.toArray(new RelicItem[0]);

        } catch (IOException e) {
            throw new RuntimeException("Erreur lecture JSON", e);
        }
    }

    @Override
    public Item[] getInventory() {
        try {
            JsonNode rootNode = readJson();
            List<Item> items = new ArrayList<>();

            for (JsonNode node : rootNode.path("inventory")) {

                String category = node.path("category").asText("GenericItem");

                if ("RelicItem".equals(category)) continue;

                String name = node.path("name").asText("Inconnu");
                int sellIn = node.path("sellIn").asInt(0);
                int quality = node.path("quality").asInt(0);
                int basePrice = node.path("basePrice").asInt(0);

                List<String> attributes = new ArrayList<>();
                if (node.has("attributes") && node.get("attributes").isArray()) {
                    node.get("attributes").forEach(attr -> attributes.add(attr.asText()));
                }

                Item item = createItem(category, name, sellIn, quality, basePrice, attributes);
                items.add(item);
            }

            return items.toArray(new Item[0]);

        } catch (IOException e) {
            throw new RuntimeException("Erreur lecture JSON", e);
        }
    }

    private Item createItem(String category,
                            String name,
                            int sellIn,
                            int quality,
                            int basePrice,
                            List<String> attributes) {

        return switch (category) {
            case "AgedItem" -> new AgedItem(name, sellIn, quality, basePrice, attributes);
            case "LegendaryItem" -> new LegendaryItem(name, quality, basePrice, attributes);
            case "EventItem" -> new EventItem(name, sellIn, quality, basePrice, attributes);
            case "ConjuredItem" -> new ConjuredItem(name, sellIn, quality, basePrice, attributes);
            default -> new GenericItem(name, sellIn, quality, basePrice, attributes);
        };
    }

    private JsonNode readJson() throws IOException {
        File file = new File(FILE_PATH);

        if (!file.exists()) {
            throw new RuntimeException("Fichier JSON introuvable : " + file.getAbsolutePath());
        }

        return mapper.readTree(file);
    }

    /* ===================== MÉTIER ===================== */

    @Override
    public Item findItem(String type, int quality) {
        for (Item item : getInventory()) {
            if (item.getClass().getSimpleName().equalsIgnoreCase(type)
                    && item.getQuality() == quality) {
                return item;
            }
        }
        return null;
    }

    @Override
    public void deleteItem(Item item) {

        List<Item> remaining = new ArrayList<>();

        for (Item i : getInventory()) {
            if (!i.getName().equals(item.getName())) {
                remaining.add(i);
            }
        }

        saveInventory(remaining.toArray(new Item[0]), getRelicItems());
    }

    /* ===================== ÉCRITURE ===================== */

    @Override
    public void saveInventory(Item[] items, RelicItem[] relicItems) {

        try {
            List<Map<String, Object>> inventory = new ArrayList<>();

            for (Item item : items) {

                String category = item.getClass().getSimpleName();

                if (item instanceof LegendaryItem) {

                    inventory.add(Map.of(
                            "name", item.getName(),
                            "quality", item.getQuality(),
                            "basePrice", item.getBasePrice(),
                            "category", category,
                            "attributes", item.getAttributes()
                    ));

                } else if (item instanceof PerishableItem perishable) {

                    inventory.add(Map.of(
                            "name", perishable.getName(),
                            "sellIn", perishable.getSellIn(),
                            "quality", perishable.getQuality(),
                            "basePrice", perishable.getBasePrice(),
                            "category", category,
                            "attributes", perishable.getAttributes()
                    ));
                }
            }

            for (RelicItem relic : relicItems) {
                inventory.add(Map.of(
                        "name", relic.getName(),
                        "category", "RelicItem"
                ));
            }

            Map<String, Object> wrapper = Map.of("inventory", inventory);

            mapper.writerWithDefaultPrettyPrinter()
                    .writeValue(new File(FILE_PATH), wrapper);

        } catch (IOException e) {
            throw new RuntimeException("Erreur sauvegarde JSON", e);
        }
    }
}
