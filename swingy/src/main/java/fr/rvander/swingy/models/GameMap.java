package fr.rvander.swingy.models;

import java.util.ArrayList;

public class GameMap {
    private int level;
    private int size;
    private Coords position;
    private MapTile[][] map;
    
    private class Coords {
        private int x;
        private int y;

        private Coords() {
            this.x = 0;
            this.y = 0;
        }
    }

    public GameMap(int level) {
        this.level = level;
        // this.size = 
    }
}
