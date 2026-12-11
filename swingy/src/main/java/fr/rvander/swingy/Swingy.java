package fr.rvander.swingy;

import fr.rvander.swingy.models.HeroFactory;
import fr.rvander.swingy.models.SwingyDatabaseAPI;
import fr.rvander.swingy.models.Hero;

public class Swingy {
    public static void main(String[] args) {
        HeroFactory heroFactory = HeroFactory.getFactory();
        Hero hero = heroFactory.newHero("test", HeroClass.RETIARIUS);

        System.out.println("hero successfully created: " + hero.getName());

        try {
            SwingyDatabaseAPI.connect();
            SwingyDatabaseAPI.insertHero(hero);
            SwingyDatabaseAPI.disconnect();
        } catch (Exception e) {
            System.err.println(e.getMessage());
        }
    }
}
