package fr.rvander.swingy.models;

public class MapTile {
    private Ennemy ennemy;
    private String text;

    public MapTile() {
        this.ennemy = null;
        this.text = "You are advancing through twe woods.";
    }

    public String getText() {
        return this.text;
    }

    public void setText(String text) {
        this.text = text;
    }

    public Ennemy getEnnemy() {
        return ennemy;
    }

    public void setEnnemy(Ennemy ennemy) {
        this.ennemy = ennemy;
    }
}
