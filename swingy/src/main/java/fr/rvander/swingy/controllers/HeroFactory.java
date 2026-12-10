package fr.rvander.swingy.controllers;

import fr.rvander.swingy.HeroClass;
import fr.rvander.swingy.models.Hero;

public class HeroFactory {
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
