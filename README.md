# Sports Management System

A Java console application for managing players, scores, rankings, and match pairings. The project demonstrates object-oriented programming and the implementation of custom singly linked lists and iterators.

> **Academic context:** This project is based on a group coursework assignment for the Object-Oriented Programming (POO) course at Universidad Politécnica de Madrid (UPM), ETSISI. This repository is a cleaned-up and refactored portfolio version. Keep the authorship description accurate, credit the original contributors as appropriate, and confirm that you have permission to publish the coursework before making the repository public.

## Features

- Add, find, update, list, and remove players.
- Prevent duplicate player names (case-insensitive).
- Rank players by score in descending order using bubble sort.
- Create manual player pairings.
- Generate random pairings; when the player count is odd, one player receives a bye.
- Prevent a player from appearing in more than one active match.
- Remove match records when a player is deleted.
- Validate blank names, invalid numbers, missing players, and invalid list indexes.

## Technical highlights

| Area | Implementation |
|---|---|
| Language | Java 11+ |
| Application structure | Model, collection, and console-interface packages |
| Data structures | Custom singly linked lists for players and matches |
| Iteration | Custom fail-fast iterators implementing `java.util.Iterator` |
| Algorithm | Stable bubble sort by score, descending |
| Randomization | `Collections.shuffle` with an injectable `Random` instance |
| Build | Maven |
| Tests | JUnit 5 |
| Continuous integration | GitHub Actions (`mvn clean verify`) |

The player list keeps both head and tail references, allowing insertion at the end in **O(1)** time. Searching, removing, and indexed access take **O(n)** time. Bubble sort takes **O(n²)** time in the worst case.

## Requirements

- JDK 11 or newer
- Maven 3.8 or newer

## Build and run

Clone the repository, then run:

```bash
git clone https://github.com/<your-username>/java-sports-management-system.git
cd java-sports-management-system
mvn clean package
java -jar target/sports-management-system-1.0.0.jar
```

The application starts with five demonstration players. All data is held in memory and is reset when the application exits.

## Available commands

| Command | Description |
|---|---|
| `create` | Add a player (the application asks for name and score) |
| `remove` | Remove a player and any match involving that player |
| `show` | Display all players |
| `rank` | Sort and display players by score, highest first |
| `score` | Update a player's score |
| `matchmake` | Create a manual pairing |
| `random_matchmake` | Replace current pairings with random pairs; an odd player count produces one bye |
| `show_matchmake` | Display current pairings |
| `clear_matchmake` | Clear all pairings |
| `menu` | Display the command list |
| `exit` | Exit the application |

## Run the tests

```bash
mvn test
```

The test suite covers duplicate handling, sorting followed by insertion, stable ordering, head/tail removal, invalid indexes, missing-player score updates, iterator modification detection, duplicate match prevention, removal of stale matches, and random pairings for even and odd player counts.

## Project structure

```text
src/
├── main/java/com/upm/sportsmanagement/
│   ├── Main.java
│   ├── cli/
│   │   └── ConsoleApplication.java
│   ├── collection/
│   │   ├── MatchLinkedList.java
│   │   └── PlayerLinkedList.java
│   └── model/
│       ├── Match.java
│       └── Player.java
└── test/java/com/upm/sportsmanagement/
    ├── MatchLinkedListTest.java
    └── PlayerLinkedListTest.java
```

## Scope and limitations

This is an educational console project, not a production tournament platform. It does not include a database, persistent storage, user authentication, a graphical interface, or network APIs.

No open-source license is included because the original coursework's licensing and group permissions have not been established. Confirm ownership and publication permissions before adding a license or publishing the repository publicly.

## Language

Spanish documentation: [README.es.md](README.es.md).

Copy-ready CV wording (Spanish and English): [docs/CV_DESCRIPTION.md](docs/CV_DESCRIPTION.md).
