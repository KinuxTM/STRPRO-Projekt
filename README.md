# Charades

A simple charades party game that runs in the terminal, written in Java.

One player (the "actor") sees a word on the screen and acts it out without speaking.
Their team tries to guess it before the timer runs out. Each correct guess is worth one
point, and after all rounds the team with the most points wins.

## Author

Ahmed Ibrahim

## Requirements

- Java 17 or newer (JDK, so that `javac` is available)

## How to run

```bash
javac Charades.java
java Charades
```

## How to play

1. Choose **Play a game** in the main menu.
2. Enter the number of teams (1 to 4) and, optionally, their names.
3. Pick a category (or "Mixed"), the seconds per turn and the number of rounds.
4. On each turn, hand the computer to the actor and press Enter to start the timer.
5. While the word is shown:
   - press **Enter** when the team guessed it (+1 point),
   - type **s** and Enter to skip the word,
   - type **q** and Enter to end the turn early.
6. After the last round the final scoreboard and the winner are shown.

See [features.md](features.md) for the full feature list.

## Project files

| File | Purpose |
| --- | --- |
| `Charades.java` | The whole game (menu, word lists, timer, scoring) |
| `README.md` | This description |
| `features.md` | Numbered list of features |
| `agents.md` | Instructions for AI coding agents working on this project |
