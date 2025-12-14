package org.example.map;

public class AdventureIsland extends Island {

    public AdventureIsland(int width, int height) {
        super(width, height);
    }

    @Override
    protected void generateMap() {
        super.generateMap();
        getTile(4, 0).setName("Uolėtas skardis (paveldėta sala + papildymas)");
    }
}
