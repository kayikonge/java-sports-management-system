package com.upm.sportsmanagement.cli;

import com.upm.sportsmanagement.collection.MatchLinkedList;
import com.upm.sportsmanagement.collection.PlayerLinkedList;
import com.upm.sportsmanagement.model.Match;
import com.upm.sportsmanagement.model.Player;

import java.util.Locale;
import java.util.Optional;
import java.util.Random;
import java.util.Scanner;

/** Console interface. A single Scanner is shared for the lifetime of the application. */
public final class ConsoleApplication {
    private final Scanner scanner;
    private final PlayerLinkedList players;
    private final MatchLinkedList matches;
    private final Random random;
    private boolean inputClosed;

    public ConsoleApplication(Scanner scanner, PlayerLinkedList players,
                              MatchLinkedList matches, Random random) {
        this.scanner = scanner;
        this.players = players;
        this.matches = matches;
        this.random = random;
    }

    public void run() {
        printWelcome();
        printMenu();

        boolean running = true;
        while (running) {
            System.out.print("\n> ");
            if (!scanner.hasNextLine()) {
                System.out.println("\nEnd of input. Goodbye.");
                break;
            }

            String command = scanner.nextLine().trim().toLowerCase(Locale.ROOT);
            switch (command) {
                case "create":
                    createPlayer();
                    break;
                case "remove":
                    removePlayer();
                    break;
                case "show":
                    showPlayers();
                    break;
                case "rank":
                    showRanking();
                    break;
                case "score":
                    updateScore();
                    break;
                case "matchmake":
                    createManualMatch();
                    break;
                case "random_matchmake":
                    createRandomMatches();
                    break;
                case "show_matchmake":
                    showMatches();
                    break;
                case "clear_matchmake":
                    matches.clear();
                    System.out.println("All matches have been cleared.");
                    break;
                case "menu":
                case "help":
                    printMenu();
                    break;
                case "exit":
                    running = false;
                    System.out.println("Goodbye.");
                    break;
                case "":
                    break;
                default:
                    System.out.println("Unknown command. Type 'menu' to see available commands.");
                    break;
            }
            if (inputClosed) {
                System.out.println("\nEnd of input. Goodbye.");
                running = false;
            }
        }
    }

    private void createPlayer() {
        String name = readNonBlank("Player name: ");
        if (name == null) {
            return;
        }
        Double score = readFiniteDouble("Initial score: ");
        if (score == null) {
            return;
        }
        if (players.add(new Player(name, score))) {
            System.out.println("Player created: " + players.findByName(name).get());
        } else {
            System.out.println("A player with that name already exists.");
        }
    }

    private void removePlayer() {
        String name = readNonBlank("Player name to remove: ");
        if (name == null) {
            return;
        }
        if (players.removeByName(name)) {
            int removedMatches = matches.removeMatchesFor(name);
            System.out.println("Player removed. Related matches removed: " + removedMatches + ".");
        } else {
            System.out.println("Player not found.");
        }
    }

    private void showPlayers() {
        if (players.isEmpty()) {
            System.out.println("There are no players.");
            return;
        }
        System.out.println("Players (" + players.size() + "): ");
        int position = 1;
        for (Player player : players) {
            System.out.println(position++ + ". " + player);
        }
    }

    private void showRanking() {
        if (players.isEmpty()) {
            System.out.println("There are no players to rank.");
            return;
        }
        players.sortByScoreDescending();
        System.out.println("Ranking (highest score first):");
        showPlayers();
    }

    private void updateScore() {
        String name = readNonBlank("Player name: ");
        if (name == null) {
            return;
        }
        if (!players.containsName(name)) {
            System.out.println("Player not found. No score was changed.");
            return;
        }
        Double score = readFiniteDouble("New score: ");
        if (score == null) {
            return;
        }
        players.updateScore(name, score);
        System.out.println("Score updated.");
    }

    private void createManualMatch() {
        String firstName = readNonBlank("First player: ");
        if (firstName == null) {
            return;
        }
        Optional<Player> first = players.findByName(firstName);
        if (!first.isPresent()) {
            System.out.println("First player not found.");
            return;
        }

        String secondName = readNonBlank("Second player: ");
        if (secondName == null) {
            return;
        }
        Optional<Player> second = players.findByName(secondName);
        if (!second.isPresent()) {
            System.out.println("Second player not found.");
            return;
        }

        if (matches.addMatch(first.get(), second.get())) {
            System.out.println("Match created: " + first.get().getName()
                    + " vs " + second.get().getName());
        } else {
            System.out.println("Match not created. A player may already be paired.");
        }
    }

    private void createRandomMatches() {
        if (players.size() < 2) {
            System.out.println("At least two players are required.");
            return;
        }
        Optional<Player> bye = matches.createRandomMatches(players, random);
        System.out.println("Random matches generated. Existing matches were replaced.");
        showMatches();
        if (bye.isPresent()) {
            System.out.println("Bye: " + bye.get().getName());
        }
    }

    private void showMatches() {
        if (matches.isEmpty()) {
            System.out.println("There are no matches.");
            return;
        }
        System.out.println("Matches (" + matches.size() + "): ");
        int number = 1;
        for (Match match : matches) {
            System.out.println(number++ + ". " + match);
        }
    }

    private String readNonBlank(String prompt) {
        while (true) {
            System.out.print(prompt);
            if (!scanner.hasNextLine()) {
                inputClosed = true;
                return null;
            }
            String value = scanner.nextLine().trim();
            if (!value.isEmpty()) {
                return value;
            }
            System.out.println("Value must not be blank.");
        }
    }

    private Double readFiniteDouble(String prompt) {
        while (true) {
            System.out.print(prompt);
            if (!scanner.hasNextLine()) {
                inputClosed = true;
                return null;
            }
            String input = scanner.nextLine().trim();
            try {
                double value = Double.parseDouble(input);
                if (!Double.isNaN(value) && !Double.isInfinite(value)) {
                    return value;
                }
            } catch (NumberFormatException ignored) {
                // The user receives a concise validation message below.
            }
            System.out.println("Please enter a valid finite number (for example, 8.5).");
        }
    }

    private void printWelcome() {
        System.out.println("====================================");
        System.out.println("       SPORTS MANAGEMENT SYSTEM     ");
        System.out.println("====================================");
    }

    private void printMenu() {
        System.out.println("\nAvailable commands:");
        System.out.println("  create             Add a player");
        System.out.println("  remove             Remove a player and related matches");
        System.out.println("  show               List all players");
        System.out.println("  rank               Sort players by score (descending)");
        System.out.println("  score              Update a player's score");
        System.out.println("  matchmake          Create a manual pairing");
        System.out.println("  random_matchmake   Generate random pairings (one bye if odd)");
        System.out.println("  show_matchmake     Display current pairings");
        System.out.println("  clear_matchmake    Remove all pairings");
        System.out.println("  menu               Display this menu");
        System.out.println("  exit               Exit the application");
    }
}
