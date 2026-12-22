package com.upm.sportsmanagement;

import com.upm.sportsmanagement.cli.ConsoleApplication;
import com.upm.sportsmanagement.collection.MatchLinkedList;
import com.upm.sportsmanagement.collection.PlayerLinkedList;
import com.upm.sportsmanagement.model.Player;

import java.util.Random;
import java.util.Scanner;

/** Application entry point with a small set of demonstration players. */
public final class Main {
    private Main() {
        // Utility class.
    }

    public static void main(String[] args) {
        PlayerLinkedList players = new PlayerLinkedList();
        players.add(new Player("Alex", 4.5));
        players.add(new Player("Morgan", 2.7));
        players.add(new Player("Jamie", 4.0));
        players.add(new Player("Riley", 3.8));
        players.add(new Player("Casey", 3.8));

        MatchLinkedList matches = new MatchLinkedList();
        ConsoleApplication application = new ConsoleApplication(
                new Scanner(System.in), players, matches, new Random());
        application.run();
    }
}
