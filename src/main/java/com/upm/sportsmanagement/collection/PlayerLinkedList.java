package com.upm.sportsmanagement.collection;

import com.upm.sportsmanagement.model.Player;

import java.util.ConcurrentModificationException;
import java.util.Iterator;
import java.util.NoSuchElementException;
import java.util.Objects;
import java.util.Optional;

/**
 * A singly linked list dedicated to Player objects.
 * The list maintains both head and tail references for O(1) insertion at the end.
 */
public final class PlayerLinkedList implements Iterable<Player> {
    private static final class Node {
        private Player value;
        private Node next;

        private Node(Player value) {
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

    /** Adds a player unless another player with the same name already exists. */
    public boolean add(Player player) {
        Objects.requireNonNull(player, "Player must not be null.");
        if (findByName(player.getName()).isPresent()) {
            return false;
        }

        Node node = new Node(player);
        if (head == null) {
            head = node;
        } else {
            tail.next = node;
        }
        tail = node;
        size++;
        modificationCount++;
        return true;
    }

    public Optional<Player> findByName(String name) {
        if (name == null) {
            return Optional.empty();
        }
        String soughtName = name.trim();
        if (soughtName.isEmpty()) {
            return Optional.empty();
        }

        Node current = head;
        while (current != null) {
            if (current.value.getName().equalsIgnoreCase(soughtName)) {
                return Optional.of(current.value);
            }
            current = current.next;
        }
        return Optional.empty();
    }

    public boolean containsName(String name) {
        return findByName(name).isPresent();
    }

    /** Returns the player at a zero-based position. */
    public Player get(int index) {
        checkIndex(index);
        Node current = nodeAt(index);
        return current.value;
    }

    /** Returns the zero-based position of a player, or -1 when it is absent. */
    public int indexOf(String name) {
        if (name == null) {
            return -1;
        }
        Node current = head;
        int index = 0;
        while (current != null) {
            if (current.value.getName().equalsIgnoreCase(name.trim())) {
                return index;
            }
            current = current.next;
            index++;
        }
        return -1;
    }

    /** Removes the player with the supplied name and keeps head/tail/size consistent. */
    public boolean removeByName(String name) {
        if (name == null || name.trim().isEmpty()) {
            return false;
        }

        Node previous = null;
        Node current = head;
        while (current != null) {
            if (current.value.getName().equalsIgnoreCase(name.trim())) {
                unlink(previous, current);
                return true;
            }
            previous = current;
            current = current.next;
        }
        return false;
    }

    /** Updates one player's score. Returns false when the player does not exist. */
    public boolean updateScore(String name, double score) {
        if (Double.isNaN(score) || Double.isInfinite(score)) {
            throw new IllegalArgumentException("Score must be a finite number.");
        }
        Optional<Player> player = findByName(name);
        if (!player.isPresent()) {
            return false;
        }
        player.get().setScore(score);
        return true;
    }

    /**
     * Sorts players from highest to lowest score using bubble sort.
     * Swapping node values rather than links keeps the tail reference valid.
     * The sort is stable: players with equal scores retain their relative order.
     */
    public void sortByScoreDescending() {
        if (size < 2) {
            return;
        }

        boolean swapped;
        do {
            swapped = false;
            Node current = head;
            while (current != null && current.next != null) {
                if (current.value.getScore() < current.next.value.getScore()) {
                    Player temporary = current.value;
                    current.value = current.next.value;
                    current.next.value = temporary;
                    swapped = true;
                }
                current = current.next;
            }
        } while (swapped);
        modificationCount++;
    }

    @Override
    public Iterator<Player> iterator() {
        return new PlayerIterator();
    }

    private Node nodeAt(int index) {
        Node current = head;
        for (int position = 0; position < index; position++) {
            current = current.next;
        }
        return current;
    }

    private void checkIndex(int index) {
        if (index < 0 || index >= size) {
            throw new IndexOutOfBoundsException(
                    "Index: " + index + ", size: " + size);
        }
    }

    private void unlink(Node previous, Node current) {
        if (previous == null) {
            head = current.next;
        } else {
            previous.next = current.next;
        }
        if (current == tail) {
            tail = previous;
        }
        size--;
        if (head == null) {
            tail = null;
        }
        modificationCount++;
    }

    private final class PlayerIterator implements Iterator<Player> {
        private Node nextNode = head;
        private final int expectedModificationCount = modificationCount;

        @Override
        public boolean hasNext() {
            checkForConcurrentModification();
            return nextNode != null;
        }

        @Override
        public Player next() {
            checkForConcurrentModification();
            if (nextNode == null) {
                throw new NoSuchElementException("No more players in the list.");
            }
            Player result = nextNode.value;
            nextNode = nextNode.next;
            return result;
        }

        private void checkForConcurrentModification() {
            if (expectedModificationCount != modificationCount) {
                throw new ConcurrentModificationException(
                        "The player list changed while it was being iterated.");
            }
        }
    }
}
