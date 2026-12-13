package fr.rvander.swingy.models;

import java.io.Serializable;

public class Item implements Serializable {
    private ItemCategory category;
    private ItemRarity rarity;
    private String name;
    private int level;
    private int baseBuff;

    private Item(Builder builder) {
        setCategory(builder.category);
        setRarity(builder.rarity);
        setName(builder.name);
        setLevel(builder.level);
        setBaseBuff(builder.baseBuff);
    }

    private void setCategory(ItemCategory category) {
        this.category = category;
    }

    private void setRarity(ItemRarity rarity) {
        this.rarity = rarity;
    }

    private void setName(String name) {
        this.name = name;
    }

    private void setLevel(int level) {
        this.level = level;
    }

    private void setBaseBuff(int baseBuff) {
        this.baseBuff = baseBuff;
    }

    public ItemCategory getCategory() {
        return this.category;
    }

    public int getBuff() {
        return (int)(this.baseBuff * Math.pow(1.05, this.level - 1));
    }

    public int getLevel() {
        return this.level;
    }

    public String getName() {
        return this.name;
    }

    public ItemRarity getRarity() {
        return this.rarity;
    }

    public String toString() {
        return String.format(
            """
            item {
                    category: %s
                    name: %s
                    rarity: %s
                    level: %d
                    baseBuff: %d
                    (actual): %d
                }
            """,
            getCategory().toString(),
            getName(),
            getRarity().toString(),
            getLevel(),
            this.baseBuff,
            getBuff()
        );
    }

    public static class Builder {
        private ItemCategory category;
        private ItemRarity rarity;
        private String name;
        private int level;
        private int baseBuff;

        public Builder() {
            this.category = ItemCategory.HELM;
            this.rarity = ItemRarity.COMMON;
            this.name = "default";
            this.level = 1;
            this.baseBuff = 0;
        }

        public Builder category(ItemCategory category) {
            this.category = category;
            return this;
        }

        public Builder rarity(ItemRarity rarity) {
            this.rarity = rarity;
            return this;
        }

        public Builder name(String name) {
            this.name = name;
            return this;
        }

        public Builder level(int level) {
            this.level = level;
            return this;
        }

        public Builder baseBuff(int baseBuff) {
            this.baseBuff = baseBuff;
            return this;
        }

        public Item build() {
            return new Item(this);
        }
    }
}
