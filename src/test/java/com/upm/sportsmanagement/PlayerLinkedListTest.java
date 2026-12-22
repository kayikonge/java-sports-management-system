package com.upm.sportsmanagement;

import com.upm.sportsmanagement.collection.PlayerLinkedList;
import com.upm.sportsmanagement.model.Player;
import org.junit.jupiter.api.Test;

import java.util.Arrays;
import java.util.ConcurrentModificationException;
import java.util.Iterator;

import static org.junit.jupiter.api.Assertions.*;

class PlayerLinkedListTest {

    @Test
    void playerRejectsBlankNamesAndNonFiniteScores() {
        assertThrows(IllegalArgumentException.class, () -> new Player("   ", 1.0));
        assertThrows(IllegalArgumentException.class, () -> new Player("Alex", Double.NaN));
        assertThrows(IllegalArgumentException.class, () -> new Player("Alex", Double.POSITIVE_INFINITY));
    }

    @Test
    void addRejectsDuplicateNamesIgnoringCase() {
        PlayerLinkedList players = new PlayerLinkedList();
        assertTrue(players.add(new Player("Alex", 2.0)));
        assertFalse(players.add(new Player(" alex ", 3.0)));
        assertEquals(1, players.size());
    }

    @Test
    void sortingThenAppendingPreservesEveryPlayerAndTail() {
        PlayerLinkedList players = new PlayerLinkedList();
        players.add(new Player("A", 1.0));
        players.add(new Player("B", 3.0));
        players.add(new Player("C", 2.0));

        players.sortByScoreDescending();
        assertTrue(players.add(new Player("D", 4.0)));

        assertEquals(Arrays.asList("B", "C", "A", "D"), names(players));
        assertEquals(4, players.size());
    }

    @Test
    void sortIsStableForEqualScores() {
        PlayerLinkedList players = new PlayerLinkedList();
        players.add(new Player("First", 5.0));
        players.add(new Player("Second", 5.0));
        players.add(new Player("Third", 2.0));

        players.sortByScoreDescending();

        assertEquals(Arrays.asList("First", "Second", "Third"), names(players));
    }

    @Test
    void removeMaintainsHeadTailAndSize() {
        PlayerLinkedList players = new PlayerLinkedList();
        players.add(new Player("A", 1.0));
        players.add(new Player("B", 2.0));
        players.add(new Player("C", 3.0));

        assertTrue(players.removeByName("A"));
        assertTrue(players.removeByName("C"));
        assertTrue(players.add(new Player("D", 4.0)));

        assertEquals(Arrays.asList("B", "D"), names(players));
        assertEquals(2, players.size());
    }

    @Test
    void missingPlayerScoreUpdateDoesNotChangeFirstPlayer() {
        PlayerLinkedList players = new PlayerLinkedList();
        players.add(new Player("A", 1.0));

        assertFalse(players.updateScore("missing", 999.0));
        assertEquals(1.0, players.get(0).getScore());
    }

    @Test
    void getRejectsNegativeAndOutOfRangeIndexes() {
        PlayerLinkedList players = new PlayerLinkedList();
        players.add(new Player("A", 1.0));

        assertThrows(IndexOutOfBoundsException.class, () -> players.get(-1));
        assertThrows(IndexOutOfBoundsException.class, () -> players.get(1));
    }

    @Test
    void iteratorDetectsStructuralModification() {
        PlayerLinkedList players = new PlayerLinkedList();
        players.add(new Player("A", 1.0));
        Iterator<Player> iterator = players.iterator();
        players.add(new Player("B", 2.0));

        assertThrows(ConcurrentModificationException.class, iterator::hasNext);
    }

    private static java.util.List<String> names(PlayerLinkedList players) {
        java.util.List<String> result = new java.util.ArrayList<>();
        for (Player player : players) {
            result.add(player.getName());
        }
        return result;
    }
}
