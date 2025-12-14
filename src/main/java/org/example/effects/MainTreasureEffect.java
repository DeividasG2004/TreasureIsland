package org.example.effects;

import org.example.Player;
import org.example.map.Tile;

public class MainTreasureEffect implements TileEffect {
    @Override
    public void apply(Player player, Tile tile) {
        if (player.isTreasure()) return;
        System.out.println("Randi DIDĮJĮ LOBĮ! Dabar turi sugrįžti į pradžios tašką (0,0).");
        player.setHasTreasure(true);
    }
}
