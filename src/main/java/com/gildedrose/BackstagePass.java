package com.gildedrose;

class BackstagePass extends ShelfItem {
        BackstagePass(Item item) {super(item);}
        protected void updateQuality() {updateBackstagePass();}
    }