package fr.rvander.swingy.models;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNotEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertTrue;


import org.junit.jupiter.api.Test;

public class SwingyDatabaseAPITest {
    @Test
    void testConnectDisconnect() {
        SwingyDatabaseAPI dbAPI = SwingyDatabaseAPI.getAPI();
        assertFalse(dbAPI.isConnected());

        dbAPI.connect("./target/DBtest");
        assertTrue(dbAPI.connectionSuccess());
        assertEquals("", dbAPI.connectionErrorMsg());
        assertTrue(dbAPI.isConnected());
        assertNotNull(dbAPI.getConnection());

        dbAPI.connect("./target/DBtest");
        assertFalse(dbAPI.connectionSuccess());
        assertNotEquals("", dbAPI.connectionErrorMsg());
        assertTrue(dbAPI.isConnected());
        assertNotNull(dbAPI.getConnection());

        dbAPI.disconnect();
        assertFalse(dbAPI.isConnected());
        assertNull(dbAPI.getConnection());

        dbAPI.disconnect();
        assertFalse(dbAPI.isConnected());
        assertNull(dbAPI.getConnection());
    }
    
    @Test
    void testInsertHero() {
        SwingyDatabaseAPI dbAPI = SwingyDatabaseAPI.getAPI();
        dbAPI.connect("./target/DBtest");

        Hero hero1 = HeroFactory.getFactory()
        .newHero("testSameHero", HeroClass.RETIARIUS);

        Item helm = new Item.Builder()
            .category(ItemCategory.HELM)
            .baseBuff(10)
            .level(3)
            .name("testHelm")
            .rarity(ItemRarity.LEGENDARY)
            .build();

        hero1.equipHelm(helm);
        System.out.println(hero1);

        dbAPI.insertHero(hero1);
        assertTrue(dbAPI.insertionSuccess());
        assertEquals("", dbAPI.insertionErrorMsg());
        
        dbAPI.insertHero(hero1);
        assertFalse(dbAPI.insertionSuccess());
        assertNotEquals("", dbAPI.insertionErrorMsg());

        Hero hero2 = HeroFactory.getFactory()
        .newHero("testInsertHeroTooLong", HeroClass.RETIARIUS);

        dbAPI.insertHero(hero2);
        assertFalse(dbAPI.insertionSuccess());
        assertNotEquals("", dbAPI.insertionErrorMsg());

        dbAPI.disconnect();
    }
    
    @Test
    void testUpdateHero() {
        SwingyDatabaseAPI dbAPI = SwingyDatabaseAPI.getAPI();
        dbAPI.connect("./target/DBtest");

        Hero hero = HeroFactory.getFactory()
        .newHero("testUpdateHero", HeroClass.RETIARIUS);

        dbAPI.insertHero(hero);
        hero.addMaxHp(42);
        dbAPI.updateHero(hero);
        assertTrue(dbAPI.updateSuccess());
        assertEquals("", dbAPI.updateErrorMsg());
        
        // Hero hero2 = HeroFactory.getFactory()
        // .newHero("updateNotExist", HeroClass.RETIARIUS);

        // dbAPI.updateHero(hero2);
        // assertFalse(dbAPI.updateSuccess());
        // assertNotEquals("", dbAPI.updateErrorMsg());

        dbAPI.disconnect();
    }
}
