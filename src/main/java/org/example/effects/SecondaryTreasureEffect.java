package org.example.effects;

import org.example.Player;
import org.example.map.Tile;

public class SecondaryTreasureEffect implements TileEffect {
    @Override
    public void apply(Player player, Tile tile) {
        if (tile.isVisited()) return;
        System.out.println("Radai mažą skrynelę su auksu! (+1 antrinis lobis, +1 atsarga)");
        player.addSecondaryTreasure();
        player.addSupplies(1);
    }
}
