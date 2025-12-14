package org.example.effects;

import org.example.Player;
import org.example.map.Tile;

import java.util.ArrayList;
import java.util.List;

public class TileEffectFactory {

    public List<TileEffect> createEffects(Tile tile, Player player) {
        List<TileEffect> effects = new ArrayList<>();

        if (tile.isTrap()) effects.add(new TrapEffect());
        if (tile.isGuard()) effects.add(new GuardEffect());
        if (tile.isTeamMember()) effects.add(new TeamMemberEffect());
        if (tile.isSecondaryTreasure()) effects.add(new SecondaryTreasureEffect());
        if (tile.isMainTreasure()) effects.add(new MainTreasureEffect());
        if (tile.isStart()) effects.add(new StartRestEffect());

        return effects;
    }
}
