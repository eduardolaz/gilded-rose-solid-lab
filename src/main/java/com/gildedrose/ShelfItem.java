package com.gildedrose;

public abstract class ShelfItem{
    public static ShelfItem of(Item item){
        if(item.name.equals(CONJURED)){
            return new ConjuredItem(item);
        } else if (item.name.equals(AGED_BRIE)){
            return new AgedBrieItem(item);
        }
    }

    protected final Item item;
    private static final int MIN_QUALITY = 0;
    private static final int MAX_QUALITY = 50;
    ShelfItem(Item item) {this.item = item;}
    void endOfDay() {
        updateQuality();
        item.sellIn=item.sellIn-1;
    }

    private void increaseQuality(int amount) {
        this.item.quality = Math.min(MAX_QUALITY, item.quality + amount);
    }

    private void decreaseQuality(int amount) {
        this.item.quality = Math.max(MIN_QUALITY, item.quality - amount);
    }

        protected boolean hasPassedSellByDate() {
        return this.item.sellIn <= 0;
        }

        //he metido el else
        protected abstract void updateQuality(){decreaseQuality(hasPassedSellByDate() ? 2 : 1);}

        //increaseQuality, decreaseQuality and hasPassedSellByDate move here
        
    }

     //in GildedRose, the brie branch becoms: newAge(item).updateQuality()
    
    class Conjured extends ShelfItem {
        Conjured(Item item) {super(item);}
        protected void updateQuality() {decreaseQuality(hasPassedSellByDate() ? 4 : 2);}
    }


