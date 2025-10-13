package com.gildedrose;

public class GildedRose {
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

    private final LowSellInService lowSellInService = new LowSellInService();

    public void updateQuality() {
        for (Item item : items) {
            item.updateItemQuality();

            item.reduceSellInExceptSulfurasHandOfRagnaros();

            if (item.getSellIn() >= 0) {
                continue;
            }
            lowSellInService.handleLowSellIn(item);
        }
    }

}
