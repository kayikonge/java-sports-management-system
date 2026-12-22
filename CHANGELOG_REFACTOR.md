# Refactoring notes

This repository consolidates the two uploaded source snapshots into one maintainable project structure. The English-oriented second snapshot was used as the starting point, while behavior was reviewed and corrected rather than copied unchanged.

## Correctness fixes

- Sorting swaps player values instead of relinking nodes, so the tail reference remains correct and adding a player after sorting does not lose the old tail.
- Indexed access rejects negative and out-of-range indexes with `IndexOutOfBoundsException`.
- Updating a missing player's score returns `false`; it never falls through to index `-1` or changes the first player.
- Player names are trimmed and compared case-insensitively; duplicate names are rejected.
- Scores must be finite values (`NaN` and infinities are rejected).
- Self-pairing and pairing a player who is already in another match are rejected.
- Random pairing replaces stale pairings, pairs every player at most once, and reports one bye when the player count is odd.
- Removing a player also removes any match involving that player.
- One shared `Scanner` handles console input, avoiding competing scanners over `System.in`.
- Menu labels and accepted command strings now match.

## Maintainability improvements

- Standard Maven directory layout and lower-case Java package names.
- Separate model, custom-collection, and console-interface packages.
- Custom linked-list iterators implement `java.util.Iterator` and detect structural modification.
- Added JUnit 5 regression tests, GitHub Actions CI, `.gitignore`, and English/Spanish README files.
- Removed IDE metadata, compiled `.class` files, and the original group-information text file from the deliverable.

## Attribution reminder

The uploaded archives did not contain Git history, so original commit authorship and individual contributions could not be verified. Confirm group permissions and update the academic attribution before publishing.
