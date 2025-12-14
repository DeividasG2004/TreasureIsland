package org.example.randomEventStrategy;

import org.example.Player;

public class DefaultRandomEventStrategy implements RandomEventStrategy {

    public static final int FOOD_THRESHOLD = 60;
    public static final int FOOD_MAX = 75;
    public static final int STORM_MAX = 90;

    @Override
    public void apply(Player player, int randomInt) {
        if (randomInt < 40) {
            System.out.println("Kelionė rami. Nieko ypatingo nenutinka.");
        } else if (randomInt >= FOOD_THRESHOLD && randomInt < FOOD_MAX) {
            System.out.println("Randi šiek tiek maisto atsargų (+1 atsarga).");
            player.addSupplies(1);
        } else if (randomInt >= FOOD_MAX && randomInt < STORM_MAX) {
            System.out.println("Tave užklumpa audra! Pameti dalį atsargų (-1 atsarga).");
            player.useSupplies(1);
        } else {
            System.out.println("Netikėtas gyvūnų išpuolis! (-1 gyvybė)");
            player.takeDamage(1);
        }
    }
}
