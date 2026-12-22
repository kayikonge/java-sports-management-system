package com.upm.sportsmanagement.model;

import java.util.Objects;

/** Immutable pairing of two different players. */
public final class Match {
    private final Player playerOne;
    private final Player playerTwo;

    public Match(Player playerOne, Player playerTwo) {
        this.playerOne = Objects.requireNonNull(playerOne, "First player must not be null.");
        this.playerTwo = Objects.requireNonNull(playerTwo, "Second player must not be null.");
        if (playerOne.equals(playerTwo)) {
            throw new IllegalArgumentException("A player cannot be paired with themselves.");
        }
    }

    public Player getPlayerOne() {
        return playerOne;
    }

    public Player getPlayerTwo() {
        return playerTwo;
    }

    public boolean contains(Player player) {
        return playerOne.equals(player) || playerTwo.equals(player);
    }

    @Override
    public String toString() {
        return playerOne.getName() + " vs " + playerTwo.getName();
    }
}
