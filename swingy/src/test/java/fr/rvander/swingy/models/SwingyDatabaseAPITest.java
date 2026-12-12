package fr.rvander.swingy.models;

import static org.junit.jupiter.api.Assertions.assertDoesNotThrow;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertThrows;

import org.junit.jupiter.api.Test;

import fr.rvander.swingy.HeroClass;

public class SwingyDatabaseAPITest {
    @Test
    void testConnectDisconnect() {
        assertDoesNotThrow(() -> {
            SwingyDatabaseAPI.connect();
        });
        assertNotNull(SwingyDatabaseAPI.getConnection());
        assertDoesNotThrow(() -> {
            SwingyDatabaseAPI.connect();
        });
        assertDoesNotThrow(() -> {
            SwingyDatabaseAPI.disconnect();
        });
        assertNull(SwingyDatabaseAPI.getConnection());
        assertDoesNotThrow(() -> {
            SwingyDatabaseAPI.disconnect();
        });
    }
    
    @Test
    void testInsertHero() {
        assertDoesNotThrow(() -> {
            SwingyDatabaseAPI.connect();
        });
        Hero hero1 = HeroFactory.getFactory()
                .newHero("testInsertHero", HeroClass.RETIARIUS);
        assertDoesNotThrow(() -> {
            SwingyDatabaseAPI.insertHero(hero1);
        });
        Hero hero2 = HeroFactory.getFactory()
                .newHero("testInsertHeroTooLong", HeroClass.RETIARIUS);
        assertThrows(Exception.class, () -> {
            SwingyDatabaseAPI.insertHero(hero2);
        });
        assertDoesNotThrow(() -> {
            SwingyDatabaseAPI.disconnect();
        });
    }
}
