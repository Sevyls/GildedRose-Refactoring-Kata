package com.gildedrose;

class GildedRose {
    public static final String SULFURAS_HAND_OF_RAGNAROS = "Sulfuras, Hand of Ragnaros";
    public static final String BACKSTAGE_PASSES_TO_A_TAFKAL_80_ETC_CONCERT = "Backstage passes to a TAFKAL80ETC concert";
    public static final String AGED_BRIE = "Aged Brie";

    private final Item[] items;

    public Item[] getItems() {
        return items;
    }

    public GildedRose(Item[] items) {
        this.items = items;
    }

    public void updateQuality() {
        for (Item item : items) {
            updateItemQuality(item);

            reduceSellInExceptSulfurasHandOfRagnaros(item);

            if (item.getSellIn() >= 0) {
                continue;
            }
            handleLowSellIn(item);
        }
    }

    private static void reduceSellInExceptSulfurasHandOfRagnaros(Item item) {
        if (SULFURAS_HAND_OF_RAGNAROS.equals(item.getName())) {
            return;
        }

        item.setSellIn(item.getSellIn() - 1);
    }

    private static void updateItemQuality(Item item) {
        if (AGED_BRIE.equals(item.getName())
            || BACKSTAGE_PASSES_TO_A_TAFKAL_80_ETC_CONCERT.equals(item.getName())) {
            incrementQualityAndHandleSpecialItems(item);
            return;
        }

        decreaseQuality(item);
    }

    private static void decreaseQuality(Item item) {
        if (item.getQuality() <= 0
            || SULFURAS_HAND_OF_RAGNAROS.equals(item.getName())) {
            return;
        }

        item.setQuality(item.getQuality() - 1);
    }

    private static void incrementQualityAndHandleSpecialItems(Item item) {
        if (!item.isBelowQualityThreshold()) {
            return;
        }

        item.setQuality(item.getQuality() + 1);
        incrementQualityForBackstagePassesBySellIn(item);
    }

    private static void incrementQualityForBackstagePassesBySellIn(Item item) {
        if (!BACKSTAGE_PASSES_TO_A_TAFKAL_80_ETC_CONCERT.equals(item.getName())) {
            return;
        }

        if (item.isBelowHighSellIn()) {
            incrementQualityBelowThreshold(item);
        }

        if (item.isBelowLowSellIn()) {
            incrementQualityBelowThreshold(item);
        }
    }

    private static void handleLowSellIn(Item item) {
        if (AGED_BRIE.equals(item.getName())) {
            incrementQualityBelowThreshold(item);
            return;
        }

        decreaseQualityForLowSellIn(item);
    }

    private static void incrementQualityBelowThreshold(Item item) {
        if (!item.isBelowQualityThreshold()) {
            return;
        }

        item.setQuality(item.getQuality() + 1);
    }

    private static void decreaseQualityForLowSellIn(Item item) {
        if (BACKSTAGE_PASSES_TO_A_TAFKAL_80_ETC_CONCERT.equals(item.getName())) {
            item.setQuality(0);
            return;
        }

        decreaseQuality(item);
    }
}
