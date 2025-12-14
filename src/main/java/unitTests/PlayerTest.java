package unitTests;

import org.example.Player;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class PlayerTest {

    @Test
    void takeDamageReducesHealth() {
        Player p = new Player("A", 5, 3, 0, 0);
        p.takeDamage(2);
        assertEquals(3, p.getHealth());
    }

    @Test
    void takeDamageCannotGoBelowZero() {
        Player p = new Player("A", 1, 3, 0, 0);
        p.takeDamage(999);
        assertEquals(0, p.getHealth());
        assertFalse(p.isAlive());
    }

    @Test
    void addSuppliesIncreases() {
        Player p = new Player("A", 5, 1, 0, 0);
        p.addSupplies(2);
        assertEquals(3, p.getSupplies());
    }

    @Test
    void useSuppliesCannotGoBelowZero() {
        Player p = new Player("A", 5, 1, 0, 0);
        p.useSupplies(10);
        assertEquals(0, p.getSupplies());
    }

    @Test
    void isAtStartWorks() {
        Player p = new Player("A", 5, 1, 0, 0);
        assertTrue(p.isAtStart());
        p.setPosition(1, 0);
        assertFalse(p.isAtStart());
    }

    @Test
    void addingSecondaryTreasureIncrementsCounter() {
        Player p = new Player("A", 5, 1, 0, 0);
        p.addSecondaryTreasure();
        p.addSecondaryTreasure();
        assertEquals(2, p.getSecondaryTreasures());
    }

    @Test
    void addingTeamMemberAddsToList() {
        Player p = new Player("A", 5, 1, 0, 0);
        p.addTeamMember("Gidas-1");
        assertEquals(1, p.getTeamMembers().size());
        assertEquals("Gidas-1", p.getTeamMembers().get(0));
    }
}
