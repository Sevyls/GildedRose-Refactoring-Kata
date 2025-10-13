package com.gildedrose;

public class Item {
    private static final int QUALITY_THRESHOLD = 50;
    private static final int SELLIN_UPPER_LIMIT = 11;
    private static final int SELLIN_LOWER_LIMIT = 6;

    private final String name;

    private int sellIn;

    private int quality;

    public Item(String name, int sellIn, int quality) {
        this.name = name;
        this.sellIn = sellIn;
        this.quality = quality;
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
