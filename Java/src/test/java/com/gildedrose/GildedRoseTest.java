package com.gildedrose;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

class GildedRoseTest {

    public static final String FOO = "foo";

    @Test
    void foo() {
        Item[] items = new Item[] { new Item(FOO, 0, 0) };
        GildedRose app = new GildedRose(items);
        app.updateQuality();
        assertEquals(FOO, app.getItems()[0].getName());
    }

}
