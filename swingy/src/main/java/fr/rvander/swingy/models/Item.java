package fr.rvander.swingy.models;

public class Item {
    private ItemRarity rarity;
    private String name;
    private int level;
    private int baseBuff;

    private Item(Builder builder) {
        setRarity(builder.rarity);
        setName(builder.name);
        setLevel(builder.level);
        setBaseBuff(builder.baseBuff);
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

    public static class Builder {
        private ItemRarity rarity;
        private String name;
        private int level;
        private int baseBuff;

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
    }
}
