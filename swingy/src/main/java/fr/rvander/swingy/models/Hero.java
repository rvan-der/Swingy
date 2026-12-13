package fr.rvander.swingy.models;

public class Hero {
	private String name;
	private HeroClass heroClass;
	private int level;
	private int experience;
	private int xpNeeded;
	private double attack;
	private double defense;
	private double maxHp;
	private int currentHp;
	private Item helm;
	private Item weapon;
	private Item armor;
	
	private Hero(Builder builder) {
		setName(builder.name);
		setHeroClass(builder.heroClass);
		setLevel(builder.level);
		setExperience(builder.experience);
		setAttack(builder.attack);
		setDefense(builder.defense);
		setMaxHp(builder.maxHp);
		setCurrentHp(builder.currentHp);
		setHelm(builder.helm);
		setWeapon(builder.weapon);
		setArmor(builder.armor);
	}

	private void setName(String name) {
		this.name = name;
	}

	private void setHeroClass(HeroClass heroClass) {
		this.heroClass = heroClass;
	}

	private void setLevel(int level) {
		this.level = level;
		this.xpNeeded = level * 1000 + (int)Math.pow(level - 1, 2) * 450;
	}
	
	private void setExperience(int experience) {
		this.experience = experience;
	}

	public void addExperience(int experience) {
		this.experience += experience;
		while (this.experience >= this.xpNeeded) {
			this.experience -= this.xpNeeded;
			levelUp();
		}
	}

	private void setAttack(double attack) {
		this.attack = attack;
	}

	private void setDefense(double defense) {
		this.defense = defense;
	}
	
	private void setMaxHp(double maxHp) {
		this.maxHp = maxHp;
	}

	private void setCurrentHp(int hp) {
		this.currentHp = hp;
	}

	private void setHelm(Item helm) {
		this.helm = helm;
	}

	private void setWeapon(Item weapon) {
		this.weapon = weapon;
	}

	private void setArmor(Item armor) {
		this.armor = armor;
	}

	public void equipHelm(Item item) {
		if (item.getCategory() != ItemCategory.HELM) {
			return ;
		}
		setHelm(item);
		if (getCurrentHp() > getMaxHp()) {
			setCurrentHp(getMaxHp());
		}
	}

	public void equipWeapon(Item item) {
		if (item.getCategory() == ItemCategory.WEAPON) {
			setWeapon(item);
		}
	}

	public void equipArmor(Item item) {
		if (item.getCategory() == ItemCategory.ARMOR) {
			setArmor(item);
		}
	}

	public void unequipHelm() {
		setHelm(null);
		if (getCurrentHp() > getMaxHp()) {
			setCurrentHp(getMaxHp());
		}
	}

	public void unequipWeapon() {
		setWeapon(null);
	}

	public void unequipArmor() {
		setArmor(null);
	}

	public String getName() {
		return name;
	}

	public HeroClass getHeroClass() {
		return heroClass;
	}

	public int getLevel() {
		return level;
	}
	
	public void levelUp() {
		if (this.experience < this.xpNeeded) {
			return;
		}
		this.experience -= this.xpNeeded;
		this.setLevel(this.level + 1);
		this.attack = this.attack * 1.05;
		this.defense = this.defense * 1.05;
		this.maxHp = this.maxHp * 1.05;
	}

	public int getExperience() {
		return this.experience;
	}

	public int getXpNeeded() {
		return this.xpNeeded;
	}

	public int getAttack() {
		int buff = 0;
		Item armor = getArmor();
		if (getArmor() != null) {
			buff = armor.getBuff();
		}
		return (int)this.attack + buff;
	}

	public double getInternalAttack() {
		return this.attack;
	}

	public int getDefense() {
		int buff = 0;
		Item weapon = getWeapon();
		if (getWeapon() != null) {
			buff = weapon.getBuff();
		}
		return (int)this.defense + buff;
	}

	public double getInternalDefense() {
		return this.defense;
	}

	public int getMaxHp() {
		int buff = 0;
		Item helm = getHelm();
		if (getHelm() != null) {
			buff = helm.getBuff();
		}
		return (int)this.maxHp + buff;
	}

	public double getInternalMaxHp() {
		return this.maxHp;
	}

	public int getCurrentHp() {
		return this.currentHp;
	}

	public void addCurrentHp(int hp) {
		this.currentHp += hp;
		if (this.currentHp > getMaxHp()) {
			setCurrentHp(getMaxHp());
		}
	}

	public void subCurrentHp(int hp) {
		this.currentHp -= hp;
		if (this.currentHp < 0) {
			setCurrentHp(0);
		}
	}

	public void addMaxHp(int hp) {
		this.maxHp += hp;
	}

	public void subMaxHp(int hp) {
		this.maxHp -= hp;
		if (this.maxHp < 0) {
			this.maxHp = 0;
		}
		if (getCurrentHp() > getMaxHp()) {
			setCurrentHp(getMaxHp());
		}
	}
	
	public Item getHelm() {
		return this.helm;
	}

	public Item getWeapon() {
		return this.weapon;
	}

	public Item getArmor() {
		return this.armor;
	}

	public String toString() {
		String heroStr = String.format(
			"""
			hero {
			    name: %s
			    class: %s
			    level: %d
			    xp: %d
			    atk: %d
			    (internal): %f
			    def: %d
			    (internal): %f
			    maxHp: %d
			    (internal): %f
			    currentHp: %d
			""",
			getName(),
			getHeroClass().toString(),
			getLevel(),
			getExperience(),
			getAttack(),
			getInternalAttack(),
			getDefense(),
			getInternalDefense(),
			getMaxHp(),
			getInternalMaxHp(),
			getCurrentHp()
		);
		Item helm = getHelm();
		String helmStr = "    helm: " + (helm == null
			? "null\n"
			: helm.toString()
		);
		Item weapon = getWeapon();
		String weaponStr = "    weapon: " + (weapon == null
			? "null\n"
			: weapon.toString()
		);
		Item armor = getArmor();
		String armorStr = "    armor: " + (armor == null
			? "null\n"
			: armor.toString()
		);
		return heroStr + helmStr + weaponStr + armorStr + "}";
	}

	public static class Builder {
		private String name;
		private HeroClass heroClass;
		private int level;
		private int experience;
		private double attack;
		private double defense;
		private double maxHp;
		private int currentHp;
		private Item helm;
		private Item weapon;
		private Item armor;
		
		public Builder() {
			this.name = "";
			this.heroClass = HeroClass.RETIARIUS;
			this.level = 1;
			this.experience = 0;
			this.attack = this.heroClass.getBaseAttack();
			this.defense = this.heroClass.getBaseDefense();
			this.maxHp = this.heroClass.getBaseHp();
			this.currentHp = (int)this.maxHp;
			this.helm = null;
			this.weapon = null;
			this.armor = null;
		}

		public Builder name(String name) {
			this.name = name;
			return this;
		}

		public Builder heroClass(HeroClass heroClass) {
			this.heroClass = heroClass;
			return this;
		}

		public Builder level(int level) {
			this.level = level;
			return this;
		}

		public Builder experience(int experience) {
			this.experience = experience;
			return this;
		}

		public Builder attack(double attack) {
			this.attack = attack;
			return this;
		}

		public Builder defense(double defense) {
			this.defense = defense;
			return this;
		}

		public Builder maxHp(double maxHp) {
			this.maxHp = maxHp;
			return this;
		}

		public Builder currentHp(int currentHp) {
			this.currentHp = currentHp;
			return this;
		}

		public Builder helm(Item helm) {
			this.helm = helm;
			return this;
		}

		public Builder weapon(Item weapon) {
			this.weapon = weapon;
			return this;
		}

		public Builder armor(Item armor) {
			this.armor = armor;
			return this;
		}
		
		public Hero build() {
			return new Hero(this);
		}
	}
	
}
