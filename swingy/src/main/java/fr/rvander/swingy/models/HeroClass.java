package fr.rvander.swingy.models;

import java.util.HashMap;

public enum HeroClass {
	RETIARIUS(0, "Retiarius", 10, 10, 100),
	SECUTOR(1, "Secutor", 5, 20, 80),
	SAGITTARIUS(2, "Sagittarius", 20, 5, 90);
	
	private Integer id;
	private String name;
	private int baseAttack;
	private int baseDefense;
	private int baseHp;
	private static HashMap<Integer, HeroClass> map = new HashMap<>();

	static {
		for (HeroClass heroClass : HeroClass.values()) {
            map.put(heroClass.id, heroClass);
        }
	}
	
	private HeroClass(
		int id,
		String name,
		int baseAtk,
		int baseDef,
		int baseHp
	) {
		this.id = Integer.valueOf(id);
		this.name = name;
		this.baseAttack = baseAtk;
		this.baseDefense = baseDef;
		this.baseHp = baseHp;
	}

	public HeroClass valueOf(int i) {
		return map.get(Integer.valueOf(i));
	}

	public int getValue() {
		return id.intValue();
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
