package org.example.effects;

import org.example.Player;
import org.example.map.Tile;

public interface TileEffect {
    void apply(Player player, Tile tile);
}
