package fr.rvander.swingy.models;

public enum Ennemy {
    CENTAUR(
        """
        Your heart  misses a beat when you feel the wind of an arrow
        narrowly  missing  your  scalp.  There  is a sound of hooves
        galoping  towards  you from behind. Turning around you see a
        CENTAUR already nocking his next arrow.
        """,
        """
        You are now traversing a large clearing beneath an open blue
        sky.  A  faint smell makes you reminisce about home when you
        were working in the stables.
        """,
        12, 8, 60, 3, 0.8 
    ),
    CHIMERA(
        """
        A CHIMERA lunges at you from a nearby bush. It's three heads
        try  to  bite you at once but you jump back just in time and
        they  smack  against  each other instead. Furious, the beast
        looks at you with all teeth, claws and horns out.
        """,
        """
        You're  following a ridge of the forest floor at a good pace
        but  you  are stopped from time to time by a faint rusteling
        that makes you tense up.
        """,
        16, 8, 50, 2, 0.7
    );
    
    private String encounterText;
    private String ambienceText;
    private int attack;
    private int defense;
    private int hp;
    private int speed;
    private double accuracy;

    private Ennemy(
        String encounterText,
        String ambienceText,
        int attack,
        int defense,
        int hp,
        int speed,
        double accuracy) {
            
    }
}
