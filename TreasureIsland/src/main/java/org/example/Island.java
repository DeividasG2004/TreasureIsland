package org.example;

public class Island {
    private int width;
    private int height;
    private Tile[][] tiles;

    public Island(int width, int height) {
        this.width = width;
        this.height = height;
        this.tiles = new Tile[width][height];
        generateMap();
    }

    private void generateMap() {
        for (int i = 0; i < width; i++) {
            for (int j = 0; j < height; j++) {
                tiles[i][j] = new Tile("Džiunglės", false, false, false, false, false, false);
            }
        }
        tiles[0][0].setName("Paplūdimio stovykla");
        tiles[0][0].setStart(true);

        tiles[1][2].setTrap(true);
        tiles[2][3].setTrap(true);
        tiles[3][1].setTrap(true);
        tiles[3][3].setTrap(true);

        tiles[1][3].setGuard(true);
        tiles[2][1].setGuard(true);

        tiles[1][1].setObstacle(true);
        tiles[2][2].setObstacle(true);
        tiles[3][2].setObstacle(true);
        tiles[4][1].setObstacle(true);
        tiles[4][2].setObstacle(true);

        tiles[0][3].setTeamMember(true);
        tiles[2][4].setTeamMember(true);

        tiles[0][4].setSecondaryTreasure(true);
        tiles[3][4].setSecondaryTreasure(true);

        tiles[0][2].setName("Aukšta palmė");
        tiles[1][0].setName("Akmenuotas paplūdimys");
        tiles[2][0].setName("Upės krantai");
        tiles[2][4].setName("Apleista stovyklavietė");
        tiles[3][4].setName("Urvo įėjimas");
        tiles[4][0].setName("Uolėtas skardis");

        tiles[4][4].setMainTreasure(true);
    }

    public boolean isInside(int x, int y) {
        return x >= 0 && x < width && y >= 0 && y < height;
    }
    public Tile getTile(int x, int y) {
        return tiles[y][x];
    }

    public int getHeight() {
        return height;
    }

    public int getWidth() {
        return width;
    }
}
