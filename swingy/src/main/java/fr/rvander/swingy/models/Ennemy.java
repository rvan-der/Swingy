package fr.rvander.swingy.models;

public class Ennemy {
    private String name;
    private Rarity tier;
    private String encounterText;
    private String ambienceText;
    private int level;
    private int attack;
    private int defense;
    private int hp;
    private int speed;
    private double accuracy;
    private String[] attackTexts;

    public String getName() {
        return this.name;
    }

    public Rarity getTier() {
        return this.tier;
    }

    public String getEncounterText() {
        return this.encounterText;
    }

    public String getAmbienceText() {
        return this.ambienceText;
    }

    public int getLevel() {
        return this.level;
    }

    public int getAttack() {
        return (int)(this.attack * Math.pow(1.05, level));
    }

    public int getDefense() {
        return (int)(this.defense * Math.pow(1.05, level));
    }

    public int getHp() {
        return (int)(this.hp * Math.pow(1.05, level));
    }

    public int getSpeed() {
        return this.speed;
    }

    public double getAccuracy() {
        return this.accuracy;
    }

    public String[] getAttackTexts() {
        return this.attackTexts;
    }

    private void setName(String name) {
        this.name = name;
    }

    private void setTier(Rarity tier) {
        this.tier = tier;
    }

    private void setEncounterText(String encounterText) {
        this.encounterText = encounterText;
    }

    private void setAmbienceText(String ambienceText) {
        this.ambienceText = ambienceText;
    }

    private void setLevel(int level) {
        this.level = level;
    }

    private void setAttack(int attack) {
        this.attack = attack;
    }

    private void setDefense(int defense) {
        this.defense = defense;
    }

    private void setHp(int hp) {
        this.hp = hp;
    }

    private void setSpeed(int speed) {
        this.speed = speed;
    }

    private void setAccuracy(double accuracy) {
        this.accuracy = accuracy;
    }

    private void setAttackTexts(String[] attackTexts) {
        this.attackTexts = attackTexts;
    }

    public void subHp(int hp) {
        this.hp -= hp;
        if (this.hp < 0) {
            this.hp = 0;
        }
    }

    public boolean isDead() {
        return this.hp > 0 ? false : true;
    }

    private Ennemy(Builder builder) {
        setName(builder.name);
        setTier(builder.tier);
        setEncounterText(builder.encounterText);
        setAmbienceText(builder.ambienceText);
        setLevel(builder.level);
        setAttack(builder.attack);
        setDefense(builder.defense);
        setHp(builder.hp);
        setSpeed(builder.speed);
        setAccuracy(builder.accuracy);
        setAttackTexts(builder.attackTexts);
    }

    public static class Builder {
        private String name;
        private Rarity tier;
        private String encounterText;
        private String ambienceText;
        private int level;
        private int attack;
        private int defense;
        private int hp;
        private int speed;
        private double accuracy;
        private String[] attackTexts;

        public Builder() {
            this.name = "Default";
            this.tier = Rarity.COMMON;
            this.encounterText = "";
            this.ambienceText = "";
            this.level = 1;
            this.attack = 1;
            this.defense = 1;
            this.hp = 1;
            this.speed = 1;
            this.accuracy = 1;
            this.attackTexts = null;
        }

        public Builder name(String name) {
            this.name = name;
            return this;
        }

        public Builder tier(Rarity tier) {
            this.tier = tier;
            return this;
        }

        public Builder encounterText(String encounterText) {
            this.encounterText = encounterText;
            return this;
        }

        public Builder ambienceText(String ambienceText) {
            this.ambienceText = ambienceText;
            return this;
        }

        public Builder level(int level) {
            this.level = level;
            return this;
        }

        public Builder attack(int attack) {
            this.attack = attack;
            return this;
        }

        public Builder defense(int defense) {
            this.defense = defense;
            return this;
        }

        public Builder hp(int hp) {
            this.hp = hp;
            return this;
        }

        public Builder speed(int speed) {
            this.speed = speed;
            return this;
        }

        public Builder accuracy(double accuracy) {
            this.accuracy = accuracy;
            return this;
        }

        public Builder attackTexts(String[] attackTexts) {
            this.attackTexts = attackTexts;
            return this;
        }

        public Ennemy build() {
            return new Ennemy(this);
        }        
    }
}
