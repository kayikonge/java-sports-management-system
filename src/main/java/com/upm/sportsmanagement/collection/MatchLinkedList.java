package com.upm.sportsmanagement.collection;

import com.upm.sportsmanagement.model.Match;
import com.upm.sportsmanagement.model.Player;

import java.util.ArrayList;
import java.util.Collections;
import java.util.ConcurrentModificationException;
import java.util.Iterator;
import java.util.List;
import java.util.NoSuchElementException;
import java.util.Objects;
import java.util.Optional;
import java.util.Random;

/** Singly linked list of matches, with at most one match per player. */
public final class MatchLinkedList implements Iterable<Match> {
    private static final class Node {
        private final Match value;
        private Node next;

        private Node(Match value) {
            this.value = value;
        }
    }

    private Node head;
    private Node tail;
    private int size;
    private int modificationCount;

    public int size() {
        return size;
    }

    public boolean isEmpty() {
        return size == 0;
    }

    /** Adds a manual pairing. Returns false if either player is already paired. */
    public boolean addMatch(Player playerOne, Player playerTwo) {
        Objects.requireNonNull(playerOne, "First player must not be null.");
        Objects.requireNonNull(playerTwo, "Second player must not be null.");
        if (playerOne.equals(playerTwo)
                || isPlayerMatched(playerOne)
                || isPlayerMatched(playerTwo)) {
            return false;
        }
        append(new Match(playerOne, playerTwo));
        return true;
    }

    public boolean isPlayerMatched(Player player) {
        if (player == null) {
            return false;
        }
        for (Match match : this) {
            if (match.contains(player)) {
                return true;
            }
        }
        return false;
    }

    /** Removes every match involving the named player. */
    public int removeMatchesFor(String playerName) {
        if (playerName == null || playerName.trim().isEmpty()) {
            return 0;
        }

        int removed = 0;
        Node previous = null;
        Node current = head;
        while (current != null) {
            Match match = current.value;
            boolean matchesName = match.getPlayerOne().getName().equalsIgnoreCase(playerName.trim())
                    || match.getPlayerTwo().getName().equalsIgnoreCase(playerName.trim());
            if (matchesName) {
                Node next = current.next;
                if (previous == null) {
                    head = next;
                } else {
                    previous.next = next;
                }
                if (current == tail) {
                    tail = previous;
                }
                current = next;
                size--;
                removed++;
                modificationCount++;
            } else {
                previous = current;
                current = current.next;
            }
        }
        if (head == null) {
            tail = null;
        }
        return removed;
    }

    public void clear() {
        if (!isEmpty()) {
            head = null;
            tail = null;
            size = 0;
            modificationCount++;
        }
    }

    /**
     * Shuffles all players and replaces the current match list.
     * When the number of players is odd, one shuffled player receives a bye.
     * Returns that player, or an empty Optional when everyone was paired.
     */
    public Optional<Player> createRandomMatches(PlayerLinkedList players, Random random) {
        Objects.requireNonNull(players, "Player list must not be null.");
        Objects.requireNonNull(random, "Random generator must not be null.");

        List<Player> shuffledPlayers = new ArrayList<>();
        for (Player player : players) {
            shuffledPlayers.add(player);
        }
        Collections.shuffle(shuffledPlayers, random);

        clear();
        Player bye = null;
        if (shuffledPlayers.size() % 2 != 0) {
            bye = shuffledPlayers.remove(shuffledPlayers.size() - 1);
        }

        for (int index = 0; index + 1 < shuffledPlayers.size(); index += 2) {
            append(new Match(shuffledPlayers.get(index), shuffledPlayers.get(index + 1)));
        }
        return Optional.ofNullable(bye);
    }

    @Override
    public Iterator<Match> iterator() {
        return new MatchIterator();
    }

    private void append(Match match) {
        Node node = new Node(match);
        if (head == null) {
            head = node;
        } else {
            tail.next = node;
        }
        tail = node;
        size++;
        modificationCount++;
    }

    private final class MatchIterator implements Iterator<Match> {
        private Node nextNode = head;
        private final int expectedModificationCount = modificationCount;

        @Override
        public boolean hasNext() {
            checkForConcurrentModification();
            return nextNode != null;
        }

        @Override
        public Match next() {
            checkForConcurrentModification();
            if (nextNode == null) {
                throw new NoSuchElementException("No more matches in the list.");
            }
            Match result = nextNode.value;
            nextNode = nextNode.next;
            return result;
        }

        private void checkForConcurrentModification() {
            if (expectedModificationCount != modificationCount) {
                throw new ConcurrentModificationException(
                        "The match list changed while it was being iterated.");
            }
        }
    }
}
