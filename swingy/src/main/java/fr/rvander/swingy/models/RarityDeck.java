package fr.rvander.swingy.models;

import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;

public class RarityDeck {
    private ArrayList<Rarity> deck;
    private HashMap<Rarity, Integer> counts;

    public RarityDeck() {
        this.deck = new ArrayList<>();
        for (Rarity rarity: Rarity.values()) {
            this.counts.put(rarity, 0);
        }
    }

    public void setRarityCount(Rarity rarity, int value) {
        this.counts.put(rarity, Integer.valueOf(value));
    }

    private void initDeck() {
        this.deck.clear();
        for (Rarity rarity: Rarity.values()) {
            for (int i = 0; i < this.counts.get(rarity); i++) {
                this.deck.add(rarity);
            }
        }
        Collections.shuffle(this.deck);
    }

    public Rarity draw() {
        if (this.deck.size() == 0) {
            this.initDeck();
        }
        if (this.deck.size() == 0) {
            return Rarity.NONE;
        }
        return this.deck.removeLast();
    }
}
