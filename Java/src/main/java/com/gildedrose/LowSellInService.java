package com.gildedrose;

import com.gildedrose.strategies.QualityUpdateStrategy;
import com.gildedrose.strategies.StrategyFactory;

public class LowSellInService {

    public void handleLowSellIn(Item item) {
        if (GildedRose.AGED_BRIE.equals(item.getName())) {
            item.incrementQualityBelowThreshold();
            return;
        }

        decreaseQualityForLowSellIn(item);
    }

    private void decreaseQualityForLowSellIn(Item item) {
        if (GildedRose.BACKSTAGE_PASSES_TO_A_TAFKAL_80_ETC_CONCERT.equals(item.getName())) {
            item.setQuality(0);
            return;
        }
        QualityUpdateStrategy strategy = StrategyFactory.create(item.getName());

        strategy.update(item);
    }

}
