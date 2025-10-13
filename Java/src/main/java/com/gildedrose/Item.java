package com.gildedrose;

import com.gildedrose.strategies.QualityUpdateStrategy;
import com.gildedrose.strategies.StrategyFactory;

public class Item {
    private static final int QUALITY_THRESHOLD = 50;
    private static final int SELLIN_UPPER_LIMIT = 11;
    private static final int SELLIN_LOWER_LIMIT = 6;

    private final String name;

    private int sellIn;

    private int quality;

    private final QualityUpdateStrategy strategy;

    public Item(String name, int sellIn, int quality) {
        this.name = name;
        this.strategy = StrategyFactory.create(name);
        this.sellIn = sellIn;
        this.quality = quality;
    }

    void handleLowSellIn() {
        if (GildedRose.AGED_BRIE.equals(this.getName())) {
            this.incrementQualityBelowThreshold();
            return;
        }

        this.decreaseQualityForLowSellIn();
    }

    private void decreaseQualityForLowSellIn() {
        if (GildedRose.BACKSTAGE_PASSES_TO_A_TAFKAL_80_ETC_CONCERT.equals(this.getName())) {
            this.setQuality(0);
            return;
        }

        strategy.update(this);
    }

    void reduceSellInExceptSulfurasHandOfRagnaros() {
        if (GildedRose.SULFURAS_HAND_OF_RAGNAROS.equals(this.getName())) {
            return;
        }

        this.setSellIn(this.getSellIn() - 1);
    }

    void updateItemQuality() {
        strategy.update(this);
    }

    public void incrementQualityBelowThreshold() {
        if (this.isAboveQualityThreshold()) {
            return;
        }

        this.setQuality(this.getQuality() + 1);
    }

    public String getName() {
        return name;
    }

    public int getSellIn() {
        return sellIn;
    }

    public int getQuality() {
        return quality;
    }

    public void setSellIn(int sellIn) {
        this.sellIn = sellIn;
    }

    public void setQuality(int quality) {
        this.quality = quality;
    }

    public boolean isAboveQualityThreshold() {
        return this.quality >= QUALITY_THRESHOLD;
    }

    public boolean isBelowHighSellIn() {
        return this.sellIn < SELLIN_UPPER_LIMIT;
    }

    public boolean isBelowLowSellIn() {
        return this.sellIn < SELLIN_LOWER_LIMIT;
    }

    @Override
   public String toString() {
        return this.name + ", " + this.sellIn + ", " + this.quality;
    }
}
