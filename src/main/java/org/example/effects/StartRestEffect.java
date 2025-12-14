package org.example.effects;

import org.example.Player;
import org.example.map.Tile;

public class StartRestEffect implements TileEffect {
    @Override
    public void apply(Player player, Tile tile) {
        if (player.isTreasure()) return;
        System.out.println("Tai tavo pradžios vieta. Čia gali trumpai pailsėti (+1 atsarga).");
        player.addSupplies(1);
    }
}
