package org.example.effects;

import org.example.Player;
import org.example.map.Tile;

public class TrapEffect implements TileEffect {
    public static final int TRAP_DAMAGE = 1;
    @Override
    public void apply(Player player, Tile tile) {
        System.out.println("SPĄSTAI! Nukrenti į duobę ir susižeidi (-1 gyvybė).");
        player.takeDamage(TRAP_DAMAGE);
    }
}
