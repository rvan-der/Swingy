package fr.rvander.swingy;

public enum HeroClass {
	RETIARIUS("Retiarius", 10, 10, 100),
	SECUTOR("Secutor", 5, 20, 80),
	SAGITTARIUS("Sagittarius", 20, 5, 80);
	
	private String name;
	private int baseAttack;
	private int baseDefense;
	private int baseHp;
	
	private HeroClass(String name, int baseAtk, int baseDef, int baseHp) {
		this.name = name;
		this.baseAttack = baseAtk;
		this.baseDefense = baseDef;
		this.baseHp = baseHp;
	}
	
	public String getName() {
		return this.name;
	}

	public int getBaseAttack() {
		return baseAttack;
	}

	public int getBaseDefense() {
		return baseDefense;
	}

	public int getBaseHp() {
		return baseHp;
	}
}
