package fr.rvander.swingy;

import fr.rvander.swingy.models.HeroFactory;
import fr.rvander.swingy.models.SwingyDatabaseAPI;
import fr.rvander.swingy.models.Hero;
import fr.rvander.swingy.models.HeroClass;

public class Swingy {
    public static void main(String[] args) {
        HeroFactory heroFactory = HeroFactory.getFactory();
        Hero hero = heroFactory.newHero("test", HeroClass.RETIARIUS);

        System.out.println("hero successfully created: " + hero.getName());

        SwingyDatabaseAPI dbApi;

        try {
            dbApi = SwingyDatabaseAPI.getAPI();
            dbApi.connect("");
            dbApi.insertHero(hero);
            dbApi.disconnect();
        } catch (Exception e) {
            System.err.println(e.getMessage());
        }
    }
}
