package org.example.effects;

import org.example.Player;
import org.example.map.Tile;

public class GuardEffect implements TileEffect {
    public static final int DAMAGE_WITH_TEAM = 1;
    public static final int DAMAGE_NO_TEAM = 2;

    @Override
    public void apply(Player player, Tile tile) {
        System.out.println("SARGYBINIAI! Bandai gintis.");
        if (!player.getTeamMembers().isEmpty()) {
            System.out.println("Tavo komandos narys padeda – patiri mažiau žalos.");
            player.takeDamage(DAMAGE_WITH_TEAM);
        } else {
            System.out.println("Neturi komandos narių - patiri daugiau žalos");
            player.takeDamage(DAMAGE_NO_TEAM);
        }
    }
}
