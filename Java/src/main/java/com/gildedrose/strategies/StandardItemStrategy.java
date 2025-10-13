package com.gildedrose.strategies;

import com.gildedrose.GildedRose;
import com.gildedrose.Item;

public class StandardItemStrategy implements QualityUpdateStrategy {

    public static void decreaseQuality(Item item) {
        if (item.getQuality() <= 0
            || GildedRose.SULFURAS_HAND_OF_RAGNAROS.equals(item.getName())) {
            return;
        }

        item.setQuality(item.getQuality() - 1);
    }

    @Override
    public void update(Item item) {
        decreaseQuality(item);
    }
}
