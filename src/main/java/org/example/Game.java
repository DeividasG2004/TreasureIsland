package org.example;

import org.example.effects.TileEffect;
import org.example.effects.TileEffectFactory;
import org.example.map.AdventureIsland;
import org.example.map.Direction;
import org.example.map.Island;
import org.example.map.Tile;
import org.example.randomEventStrategy.DefaultRandomEventStrategy;
import org.example.randomEventStrategy.RandomEventStrategy;

import java.util.Random;
import java.util.Scanner;

public class Game {
    private RandomEventStrategy randomEventStrategy = new DefaultRandomEventStrategy();
    private final TileEffectFactory tileEffectFactory = new TileEffectFactory();

    private Scanner scanner = new Scanner(System.in);
    private Random random = new Random();
    private Island island;
    private Player player;
    private boolean running = true;

    public void start() {
        showIntro();
        initGame();
        gameLoop();
        showOutro();
    }
    private void showIntro() {
        System.out.println("=== LOBIŲ SALA ===");
        System.out.println("Tu atsibundi paslaptingoje saloje.");
        System.out.println("Tavo tikslas: surasti lobį ir grįžti į pradžios tašką gyvam.");
        System.out.println("Įvesk W/A/S/D, kad judėtum (N, V, P, R). Q – išeiti.");
        System.out.println();
    }
    private void printMap() {
        System.out.println("\n=== SALOS ŽEMĖLAPIS ===");
        for (int y = 0; y < island.getHeight(); y++) {
            for (int x = 0; x < island.getWidth(); x++) {
                Tile tile = island.getTile(x, y);
                char symbol;

                if (player.getX() == x && player.getY() == y) {
                    symbol = 'P'; // Player
                } else if (tile.isStart()) {
                    symbol = 'S'; // Start
                } else if (tile.isObstacle()) {
                    symbol = '#'; // Obstacle
                } else if (tile.isMainTreasure() && player.isTreasure()) {
                    symbol = 'T'; // Treasure (only visible after finding it)
                } else if (tile.isVisited()) {
                    symbol = '.'; // Visited
                } else {
                    symbol = '?'; // Unvisited
                }

                System.out.print(" " + symbol + " ");
            }
            System.out.println();
        }
        System.out.println("========================\n");
    }
    private void showOutro() {
        System.out.println();
        System.out.println("=== Žaidimo pabaiga ===");
        System.out.println("Galutinis rezultatas:");
        System.out.println("Gyvybės: " + player.getHealth());
        System.out.println("Atsargos: " + player.getSupplies());
        System.out.println("Rastas pagrindinis lobis: " + (player.isTreasure() ? "TAIP" : "NE"));
        System.out.println("Antriniai lobiai: " + player.getSecondaryTreasures());
        System.out.println("Komandos nariai: " + player.getTeamMembers());
    }

    private void gameLoop() {
        while (running) {
            printStatus();
            System.out.print("Tavo pasirinkimas (W/A/S/D, Q): ");
            String input = scanner.nextLine().trim().toUpperCase();
            if (input.equals("Q")) {
                System.out.println("Pasitraukei iš nuotykio.");
                running = false;
                break;
            }
            Direction direction = parseDirection(input);
            if (direction == null) {
                System.out.println("Netinkama kryptis. Naudok W, A, S, D arba Q.");
                continue;
            }
            movePlayer(direction);
            if (!player.isAlive()) {
                System.out.println("Praradai visas gyvybes! Žaidimas baigtas.");
                running = false;
            }
            if (player.isTreasure() && player.isAtStart()) {
                System.out.println("Pergalė!");
                running = false;
            }
        }
    }

    private void movePlayer(Direction direction) {
        int oldX = player.getX();
        int oldY = player.getY();

        int newX = oldX + direction.dx;
        int newY = oldY + direction.dy;

        if(!island.isInside(newX, newY)) {
            System.out.println("Negalima eiti už salos ribų!");
            return;
        }
        Tile targetTile = island.getTile(newX, newY);
        if (targetTile.isObstacle()) {
            System.out.println("Čia yra kliūtis. Turi pasirinkti kitą kelią.");
            return;
        }
        player.setPosition(newX, newY);
        System.out.println("Nueini į sektorių (" + newX + "," + newY + "): " + targetTile.getName());
        printMap();

        resolveTileEffect(targetTile);

        if(!player.isAlive()) {
            System.out.println("Mirei, sorry");
            return;
        }
        triggerRandomEffect();
    }

    private void triggerRandomEffect() {
        int randomInt = random.nextInt(100);
        randomEventStrategy.apply(player, randomInt);
    }

    private void resolveTileEffect(Tile targetTile) {
        for (TileEffect effect : tileEffectFactory.createEffects(targetTile, player)) {
            effect.apply(player, targetTile);
            if (!player.isAlive()) break;
        }
        targetTile.setVisited(true);
    }

    private Direction parseDirection(String input) {
        return switch (input) {
            case "W" -> Direction.NORTH;
            case "S" -> Direction.SOUTH;
            case "A" -> Direction.WEST;
            case "D" -> Direction.EAST;
            default -> null;
        };
    }

    private void printStatus() {
        System.out.println();
        System.out.println("=== BŪSENA ===");
        System.out.println("Pozicija: " + player.getX() + "," + player.getY());
        System.out.println("Gyvybės: " + player.getHealth());
        System.out.println("Atsargos: " + player.getSupplies());
        System.out.println("Komanda: " + (player.getTeamMembers().isEmpty() ? "nėra" : player.getTeamMembers()));
        System.out.println("Pagrindinį lobį radai? " + (player.isTreasure() ? "TAIP" : "NE"));
        System.out.println("Antriniai lobiai: " + player.getSecondaryTreasures());
        System.out.println("================");
    }

    private void initGame() {
        island = new AdventureIsland(5, 5);
        player = new Player("Nuotykių ieškotojas", 5, 3, 0, 0);
    }
}
