package fr.rvander.swingy.models;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

import fr.rvander.swingy.HeroClass;

public class HeroTest {

    @Test
    void testHeroBuilder() {
        Hero hero = new Hero.Builder()
                .name("heroTestBuilder")
                .heroClass(HeroClass.RETIARIUS)
                .attack(42.5)
                .defense(21.9)
                .maxHp(10.1)
                .currentHp(0)
                .build();
        assertEquals("heroTestBuilder", hero.getName());
        assertEquals(HeroClass.RETIARIUS, hero.getHeroClass());
        assertEquals(42, hero.getAttack());
        assertEquals(42.5, hero.getInternalAttack());
        assertEquals(21, hero.getDefense());
        assertEquals(21.9, hero.getInternalDefense());
        assertEquals(10, hero.getMaxHp());
        assertEquals(10.1, hero.getInternalMaxHp());
        assertEquals(1, hero.getLevel());
        assertEquals(1000, hero.getXpNeeded());
    }

    @Test
    void testSetLevel() {
        Hero hero = new Hero.Builder()
                .name("heroTestSetLevel")
                .heroClass(HeroClass.RETIARIUS)
                .attack(42.5)
                .defense(21)
                .maxHp(10)
                .currentHp(0)
                .level(2)
                .build();
        assertEquals(2450, hero.getXpNeeded());
    }

    @Test
    void testAddCurrentHp() {
        Hero hero = new Hero.Builder()
                .name("heroTestSetLevel")
                .heroClass(HeroClass.RETIARIUS)
                .attack(42.5)
                .defense(21)
                .maxHp(10.1)
                .currentHp(1)
                .build();
        hero.addCurrentHp(8);
        assertEquals(9, hero.getCurrentHp());
        hero.addCurrentHp(2);
        assertEquals(10, hero.getCurrentHp());
    }

    @Test
    void testLevelUp() {
        Hero hero = new Hero.Builder()
                .name("heroTestLevelUp")
                .heroClass(HeroClass.SECUTOR)
                .attack(5)
                .defense(20)
                .maxHp(80)
                .currentHp(80)
                .level(1)
                .experience(1100)
                .build();
        hero.levelUp();
        assertEquals(2, hero.getLevel());
        assertEquals(100, hero.getExperience());
        assertEquals(5, hero.getAttack());
        assertEquals(5.25, hero.getInternalAttack());
        assertEquals(21, hero.getDefense());
        assertEquals(21, hero.getInternalDefense());
        assertEquals(84, hero.getMaxHp());
        assertEquals(84, hero.getInternalMaxHp());
        hero.addExperience(900);
        assertEquals(1000, hero.getExperience());
        hero.levelUp();
        assertEquals(1000, hero.getExperience());
        assertEquals(2, hero.getLevel());

    }

    @Test
    void testSubCurrentHp() {
        Hero hero = new Hero.Builder()
                .name("heroTestSubCurrentHp")
                .heroClass(HeroClass.RETIARIUS)
                .attack(42.5)
                .defense(21)
                .maxHp(100)
                .currentHp(50)
                .build();
        hero.subCurrentHp(40);
        assertEquals(10, hero.getCurrentHp());
        hero.subCurrentHp(20);
        assertEquals(0, hero.getCurrentHp());
    }

    @Test
    void testSubMaxHp() {
        Hero hero = new Hero.Builder()
                .name("heroTestSubMaxHp")
                .heroClass(HeroClass.RETIARIUS)
                .attack(42.5)
                .defense(21)
                .maxHp(100.1)
                .currentHp(90)
                .build();
        hero.subMaxHp(10);
        assertEquals(90, hero.getMaxHp());
        assertEquals(90.1, hero.getInternalMaxHp());
        assertEquals(90, hero.getCurrentHp());
        hero.subMaxHp(1);
        assertEquals(89, hero.getMaxHp());
        assertEquals(89.1, hero.getInternalMaxHp());
        assertEquals(89, hero.getCurrentHp());
        hero.subMaxHp(100);
        assertEquals(0, hero.getMaxHp());
        assertEquals(0, hero.getInternalMaxHp());
        assertEquals(0, hero.getCurrentHp());
    }
}
