package org.example.effects;

import org.example.Player;
import org.example.map.Tile;

public class TeamMemberEffect implements TileEffect {
    @Override
    public void apply(Player player, Tile tile) {
        if (tile.isVisited()) return;
        String memberName = "Gidas-" + (player.getTeamMembers().size() + 1);
        System.out.println("Randi komandos narį: " + memberName + ". Jis prisijungia prie tavęs!");
        player.addTeamMember(memberName);
        player.addSupplies(1);
    }
}
