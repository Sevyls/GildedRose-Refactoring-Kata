package com.gildedrose.strategies;

import com.gildedrose.GildedRose;
import com.gildedrose.Item;

public class IncrementQualityAndSpecialItemsStrategy implements QualityUpdateStrategy {

    private void incrementQualityAndHandleSpecialItems(Item item) {
        if (item.isAboveQualityThreshold()) {
            return;
        }

        item.setQuality(item.getQuality() + 1);
        incrementQualityForBackstagePassesBySellIn(item);
    }

    private void incrementQualityForBackstagePassesBySellIn(Item item) {
        if (!GildedRose.BACKSTAGE_PASSES_TO_A_TAFKAL_80_ETC_CONCERT.equals(item.getName())) {
            return;
        }

        if (item.isBelowHighSellIn()) {
            item.incrementQualityBelowThreshold();
        }

        if (item.isBelowLowSellIn()) {
            item.incrementQualityBelowThreshold();
        }
    }

    @Override
    public void update(Item item) {
        incrementQualityAndHandleSpecialItems(item);
    }
}
