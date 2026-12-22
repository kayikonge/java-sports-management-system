package com.upm.sportsmanagement.model;

import java.util.Locale;
import java.util.Objects;

/**
 * A participant in the sports management system.
 * Player names are unique in the application, ignoring case and surrounding spaces.
 */
public final class Player {
    private final String name;
    private double score;

    public Player(String name, double score) {
        if (name == null || name.trim().isEmpty()) {
            throw new IllegalArgumentException("Player name must not be blank.");
        }
        this.name = name.trim();
        setScore(score);
    }

    public String getName() {
        return name;
    }

    public double getScore() {
        return score;
    }

    /** Updates the score. Scores must be finite numbers. */
    public void setScore(double score) {
        if (Double.isNaN(score) || Double.isInfinite(score)) {
            throw new IllegalArgumentException("Score must be a finite number.");
        }
        this.score = score;
    }

    /** Stable key used to compare player names independently of letter case. */
    public String normalizedName() {
        return name.toLowerCase(Locale.ROOT);
    }

    @Override
    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof Player)) {
            return false;
        }
        Player player = (Player) other;
        return normalizedName().equals(player.normalizedName());
    }

    @Override
    public int hashCode() {
        return Objects.hash(normalizedName());
    }

    @Override
    public String toString() {
        return String.format(Locale.ROOT, "%s (score: %.2f)", name, score);
    }
}
