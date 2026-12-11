package fr.rvander.swingy.models;

import fr.rvander.swingy.HeroClass;

public class HeroFactory {

	private static HeroFactory instance = null;

	private HeroFactory() {}

	public static HeroFactory getFactory() {
        if (instance == null)
            instance = new HeroFactory();
        return instance;
    }

	public Hero newHero(String name, HeroClass heroClass) {
		return new Hero.Builder()
				.name(name)
				.heroClass(heroClass)
				.attack(heroClass.getBaseAttack())
				.defense(heroClass.getBaseDefense())
				.maxHp(heroClass.getBaseHp())
				.currentHp(heroClass.getBaseHp())
				.build();
	}
	
//	public Hero fromData() {
//		
//	}
}
