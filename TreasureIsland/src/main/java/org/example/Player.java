package org.example;

import java.util.ArrayList;
import java.util.List;

public class Player {
    private String name;
    private int health;
    private int supplies;
    private int x;
    private int y;

    private boolean hasTreasure;
    private int secondaryTreasures;

    private List<String> teamMembers = new ArrayList<>();

    public Player(String name, int health, int supplies, int startX, int startY) {
        this.name = name;
        this.health = health;
        this.supplies = supplies;
        this.x = startX;
        this.y = startY;
    }
    public void takeDamage(int damage) {
        if(damage < 0){
            return;
        }
        health -= damage;
        if(health < 0){
            health = 0;
        }
        System.out.println("Prarandi " + damage + " gyvybės. Liko: " + health);
    }
    public void useSupplies(int amount) {
        if (supplies < 0) return;
        supplies -= amount;
        if (supplies < 0) supplies = 0;
        System.out.println("Sunaudoji " + amount + " atsargų. Liko: " + supplies);
        if (supplies == 0) {
            System.out.println("Baigėsi atsargos! Nuo nuovargio prarandi 1 gyvybę.");
            takeDamage(1);
        }
    }
    public void addSupplies(int amount) {
        if (amount <= 0) return;
        supplies += amount;
        System.out.println("Gavai " + amount + " atsargų. Dabar turi: " + supplies);

    }

    public void setPosition(int x, int y) {
        this.x = x;
        this.y = y;
    }
    public boolean isAtStart() {
        return x == 0 && y == 0;
    }

    public void setHasTreasure(boolean hasTreasure) {
        this.hasTreasure = hasTreasure;
    }

    public boolean isTreasure() {
        return hasTreasure;
    }

    public void addSecondaryTreasure() {
        secondaryTreasures++;
    }

    public int getSecondaryTreasures() {
        return secondaryTreasures;
    }

    public void addTeamMember(String name) {
        teamMembers.add(name);
    }

    public List<String> getTeamMembers() {
        return teamMembers;
    }

    public int getHealth() {
        return health;
    }

    public int getSupplies() {
        return supplies;
    }

    public int getX() {
        return x;
    }

    public int getY() {
        return y;
    }

    public boolean isAlive() {
        return health > 0;
    }
}
