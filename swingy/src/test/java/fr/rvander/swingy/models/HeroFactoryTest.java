package fr.rvander.swingy.models;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

import fr.rvander.swingy.HeroClass;

public class HeroFactoryTest {

    @Test
    void testNewRetiarius() {
        Hero retiarius = HeroFactory.getFactory()
                .newHero("RetiariusTestHero", HeroClass.RETIARIUS);
        assertEquals("RetiariusTestHero", retiarius.getName());
        assertEquals(HeroClass.RETIARIUS, retiarius.getHeroClass());
        assertEquals(10, retiarius.getAttack());
        assertEquals(10.0, retiarius.getInternalAttack());
        assertEquals(10, retiarius.getDefense());
        assertEquals(10.0, retiarius.getInternalDefense());
        assertEquals(100, retiarius.getMaxHp());
        assertEquals(100.0, retiarius.getInternalMaxHp());
        assertEquals(1, retiarius.getLevel());
    }

    void testNewSecutor() {
        Hero secutor = HeroFactory.getFactory()
                .newHero("SecutorTestHero", HeroClass.SECUTOR);
        assertEquals("SecutorTestHero", secutor.getName());
        assertEquals(HeroClass.SECUTOR, secutor.getHeroClass());
        assertEquals(5, secutor.getAttack());
        assertEquals(5.0, secutor.getInternalAttack());
        assertEquals(20, secutor.getDefense());
        assertEquals(20.0, secutor.getInternalDefense());
        assertEquals(80, secutor.getMaxHp());
        assertEquals(80.0, secutor.getInternalMaxHp());
        assertEquals(1, secutor.getLevel());
    }

    void testNewSagittarius() {
        Hero sagittarius = HeroFactory.getFactory()
                .newHero("SagittariusTestHero", HeroClass.SAGITTARIUS);
        assertEquals("SagittariusTestHero", sagittarius.getName());
        assertEquals(HeroClass.SAGITTARIUS, sagittarius.getHeroClass());
        assertEquals(20, sagittarius.getAttack());
        assertEquals(20.0, sagittarius.getInternalAttack());
        assertEquals(5, sagittarius.getDefense());
        assertEquals(5.0, sagittarius.getInternalDefense());
        assertEquals(90, sagittarius.getMaxHp());
        assertEquals(90.0, sagittarius.getInternalMaxHp());
        assertEquals(1, sagittarius.getLevel());
    }
}
