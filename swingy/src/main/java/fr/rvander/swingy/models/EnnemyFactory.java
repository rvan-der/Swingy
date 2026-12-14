package fr.rvander.swingy.models;

public class EnnemyFactory {

	private static EnnemyFactory instance = null;

	private EnnemyFactory() {}

	public static EnnemyFactory getFactory() {
        if (instance == null)
            instance = new EnnemyFactory();
        return instance;
    }

    public Ennemy centaur(int level) {
        return new Ennemy.Builder()
            .name("CENTAUR")
            .tier(Rarity.RARE)
            .level(level)
            .attack(12)
            .defense(8)
            .hp(60)
            .speed(3)
            .accuracy(0.8)
            .encounterText(
                """
                Your heart  misses a beat when you feel the wind of an arrow
                narrowly  missing  your  scalp.  There  is a sound of hooves
                galoping  towards  you from behind. Turning around you see a
                CENTAUR already nocking its next arrow.
                """)
            .ambienceText(
                """
                You are now traversing a large clearing beneath an open blue
                sky.  A  smell  in the air makes you reminisce about the old
                times when you were a stable boy.
                """)
            .build();
    }

    public Ennemy chimera(int level) {
        return new Ennemy.Builder()
            .name("CHIMERA")
            .tier(Rarity.RARE)
            .level(level)
            .attack(16)
            .defense(8)
            .hp(50)
            .speed(2)
            .accuracy(0.7)
            .encounterText(
                """
                A CHIMERA lunges at you from a nearby bush. It's three heads
                try  to  bite you at once but you jump back just in time and
                they smack into each other instead. Furious, the beast looks
                at you with all teeth, claws and horns out.
                """)
            .ambienceText(
                """
                You  are following a ridge through the forest at a good pace
                but you are stopped from time to time by a muffled rusteling
                that is making you uneasy.
                """)
            .build();
    }

    public Ennemy harpy(int level) {
        return CommonEnnemies.HARPY.newEnnemy(level);
    }

    private enum CommonEnnemies {
        HARPY(
            "HARPY",
            """
            With  a  deafening  shreek a HARPY burst out of the sky with
            its  claws ready to tear your face apart. Luckily its shadow
            made you look up in time.
            """,
            """
            You  are continuing through the woods but the air around you
            is tumultuous and you feel like you're being watched.
            """,
            8, 5, 30, 2, 0.8,
            null
        );

        private String name;
        private String encounterText;
        private String ambienceText;
        private int attack;
        private int defense;
        private int hp;
        private int speed;
        private double accuracy;
        private String[] attackTexts;

        private CommonEnnemies(
            String name,
            String encounterText,
            String ambienceText,
            int attack,
            int defense,
            int hp,
            int speed,
            double accuracy,
            String[] attackTexts
        ) {
            this.name = name;
            this.encounterText = encounterText;
            this.ambienceText = ambienceText;
            this.attack = attack;
            this.defense = defense;
            this.hp = hp;
            this.speed = speed;
            this.accuracy = accuracy;
            this.attackTexts = attackTexts;
        }

        private Ennemy newEnnemy(int level) {
            return new Ennemy.Builder()
            .name(name)
            .tier(Rarity.COMMON)
            .level(level)
            .attack(attack)
            .defense(defense)
            .hp(hp)
            .speed(speed)
            .accuracy(accuracy)
            .encounterText(encounterText)
            .ambienceText(ambienceText)
            .attackTexts(attackTexts)
            .build();
        }
    }
}
