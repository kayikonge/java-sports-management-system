package com.upm.sportsmanagement;

import com.upm.sportsmanagement.collection.MatchLinkedList;
import com.upm.sportsmanagement.collection.PlayerLinkedList;
import com.upm.sportsmanagement.model.Match;
import com.upm.sportsmanagement.model.Player;
import org.junit.jupiter.api.Test;

import java.util.HashSet;
import java.util.Optional;
import java.util.Random;
import java.util.Set;

import static org.junit.jupiter.api.Assertions.*;

class MatchLinkedListTest {
    @Test
    void rejectsSelfPairingAndPlayersAlreadyInAnotherMatch() {
        MatchLinkedList matches = new MatchLinkedList();
        Player alex = new Player("Alex", 1.0);
        Player sam = new Player("Sam", 2.0);
        Player jamie = new Player("Jamie", 3.0);

        assertFalse(matches.addMatch(alex, alex));
        assertTrue(matches.addMatch(alex, sam));
        assertFalse(matches.addMatch(alex, jamie));
        assertEquals(1, matches.size());
    }

    @Test
    void removingPlayerAlsoAllowsTheirFormerOpponentToBePairedAgain() {
        MatchLinkedList matches = new MatchLinkedList();
        Player alex = new Player("Alex", 1.0);
        Player sam = new Player("Sam", 2.0);
        Player jamie = new Player("Jamie", 3.0);

        assertTrue(matches.addMatch(alex, sam));
        assertEquals(1, matches.removeMatchesFor("alex"));
        assertTrue(matches.addMatch(sam, jamie));
    }

    @Test
    void randomPairingReplacesOldMatchesAndPairsEveryPlayerAtMostOnce() {
        PlayerLinkedList players = new PlayerLinkedList();
        for (int i = 0; i < 6; i++) {
            players.add(new Player("Player" + i, i));
        }
        MatchLinkedList matches = new MatchLinkedList();
        matches.addMatch(players.get(0), players.get(1));

        Optional<Player> bye = matches.createRandomMatches(players, new Random(7));

        assertFalse(bye.isPresent());
        assertEquals(3, matches.size());
        Set<String> names = new HashSet<>();
        for (Match match : matches) {
            assertTrue(names.add(match.getPlayerOne().getName()));
            assertTrue(names.add(match.getPlayerTwo().getName()));
        }
        assertEquals(6, names.size());
    }

    @Test
    void oddNumberOfPlayersProducesExactlyOneBye() {
        PlayerLinkedList players = new PlayerLinkedList();
        for (int i = 0; i < 5; i++) {
            players.add(new Player("Player" + i, i));
        }
        MatchLinkedList matches = new MatchLinkedList();

        Optional<Player> bye = matches.createRandomMatches(players, new Random(11));

        assertTrue(bye.isPresent());
        assertEquals(2, matches.size());
        Set<String> pairedNames = new HashSet<>();
        for (Match match : matches) {
            pairedNames.add(match.getPlayerOne().getName());
            pairedNames.add(match.getPlayerTwo().getName());
        }
        assertEquals(4, pairedNames.size());
        assertFalse(pairedNames.contains(bye.get().getName()));
    }
}
