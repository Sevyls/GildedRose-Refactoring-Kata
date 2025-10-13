package com.gildedrose.strategies;

import com.gildedrose.GildedRose;

public class StrategyFactory {

    public static QualityUpdateStrategy create(String itemName) {
        if (GildedRose.AGED_BRIE.equals(itemName)
            || GildedRose.BACKSTAGE_PASSES_TO_A_TAFKAL_80_ETC_CONCERT.equals(itemName)) {
            return new IncrementQualityAndSpecialItemsStrategy();
        }
        return new StandardItemStrategy();
    }
}
