package fr.rvander.swingy.models;

import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;

public class RarityDeck {
    private ArrayList<ItemRarity> deck;
    private HashMap<ItemRarity, Integer> counts;

    public RarityDeck() {
        this.deck = new ArrayList<>();
        for (ItemRarity rarity: ItemRarity.values()) {
            this.counts.put(rarity, 0);
        }
    }

    public void setCount(ItemRarity rarity, int value) {
        this.counts.put(rarity, Integer.valueOf(value));
    }

    private void initDeck() {
        this.deck.clear();
        for (ItemRarity rarity: ItemRarity.values()) {
            for (int i = 0; i < this.counts.get(rarity); i++) {
                this.deck.add(rarity);
            }
        }
        Collections.shuffle(this.deck);
    }

    public ItemRarity draw() {
        if (this.deck.size() == 0) {
            this.initDeck();
        }
        if (this.deck.size() == 0) {
            return ItemRarity.NONE;
        }
        return this.deck.removeLast();
    }
}
