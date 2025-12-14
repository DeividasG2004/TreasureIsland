package unitTests;

import org.example.map.Island;
import org.example.map.Tile;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class IslandTest {

    @Test
    void isInsideDetectsBounds() {
        Island island = new Island(5, 5);
        assertTrue(island.isInside(0, 0));
        assertTrue(island.isInside(4, 4));
        assertFalse(island.isInside(-1, 0));
        assertFalse(island.isInside(5, 0));
        assertFalse(island.isInside(0, 5));
    }

    @Test
    void getTileReturnsCorrectCoordinates() {
        Island island = new Island(5, 5);
        Tile t00 = island.getTile(0, 0);
        assertTrue(t00.isStart());
    }
}