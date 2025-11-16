package org.example;

// Klasė, kuri atsakinga už vieną sektorių.

public class Tile {
    private String name;
    private boolean obstacle;
    private boolean guard;
    private boolean trap;
    private boolean mainTreasure;
    private boolean secondaryTreasure;
    private boolean teamMember;
    private boolean start;
    private boolean visited = false;

    public Tile(String name, boolean obstacle, boolean guard, boolean trap, boolean mainTreasure, boolean secondaryTreasure, boolean teamMember) {
        this.name = name;
        this.obstacle = obstacle;
        this.guard = guard;
        this.trap = trap;
        this.mainTreasure = mainTreasure;
        this.secondaryTreasure = secondaryTreasure;
        this.teamMember = teamMember;
    }

    public String getName() {
        return name;
    }

    public boolean isObstacle() {
        return obstacle;
    }

    public boolean isGuard() {
        return guard;
    }

    public boolean isTrap() {
        return trap;
    }

    public boolean isMainTreasure() {
        return mainTreasure;
    }

    public boolean isSecondaryTreasure() {
        return secondaryTreasure;
    }

    public boolean isTeamMember() {
        return teamMember;
    }

    public boolean isStart() {
        return start;
    }

    public boolean isVisited() {
        return visited;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setObstacle(boolean obstacle) {
        this.obstacle = obstacle;
    }

    public void setGuard(boolean guard) {
        this.guard = guard;
    }

    public void setTrap(boolean trap) {
        this.trap = trap;
    }

    public void setMainTreasure(boolean mainTreasure) {
        this.mainTreasure = mainTreasure;
    }

    public void setSecondaryTreasure(boolean secondaryTreasure) {
        this.secondaryTreasure = secondaryTreasure;
    }

    public void setTeamMember(boolean teamMember) {
        this.teamMember = teamMember;
    }

    public void setStart(boolean start) {
        this.start = start;
    }

    public void setVisited(boolean visited) {
        this.visited = visited;
    }
}
