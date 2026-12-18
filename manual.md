# Manual

This manual explains how to start the Charades game and how to interact with it.
All interaction happens in the terminal: you type something and press **Enter**.

## 1. Start the program

Open a terminal in the project folder and run:

```bash
javac Charades.java
java Charades
```

## 2. Main menu

```
Main menu
1. Play a game
2. List categories
3. Show rules
4. Quit
Choose an option:
```

| Input | What happens |
| --- | --- |
| `1` | Sets up and starts a new game (see section 3) |
| `2` | Shows all word categories and how many words each has |
| `3` | Shows the rules of charades |
| `4` | Closes the program |

Any other input shows `Please type a number from 1 to 4.` and asks again.

## 3. Setting up a game

After choosing `1`, the game asks these questions one after another:

| Question | Allowed input | Example |
| --- | --- | --- |
| How many teams? | a number from 2 to 4 | `2` |
| Name of team 1, 2, ... | any text, or just Enter for "Team 1", "Team 2", ... | `Red` |
| Choose a category | the number of a category from the list | `1` for Animals |
| Seconds per turn | a number from 15 to 180 | `60` |
| How many rounds? | a number from 1 to 10 | `3` |

If you type something that is not allowed, the question is asked again.

## 4. Playing a turn

1. The game shows whose turn it is, for example `Round 1 of 3: Red`.
2. Give the computer to one player of that team: the **actor**. Only the actor looks at the screen.
3. The actor presses **Enter** to start the timer.
4. A word appears, together with the time left:

   ```
   Time left: 54 seconds
   >>> PENGUIN <<<
   [Enter] = guessed, s = skip, q = end turn:
   ```

5. The actor acts out the word without speaking. Then the actor types:

   | Input | Meaning |
   | --- | --- |
   | **Enter** (nothing else) | The team guessed the word: +1 point, next word |
   | `s` + Enter | Skip this word: no point, next word |
   | `q` + Enter | End this turn early |

6. When the time is up, the turn ends. An answer typed after the time ran out does **not** count.
7. The game shows a turn summary, for example `Turn summary: 4 correct, 1 skipped.`, and the next team plays.

## 5. End of the game

- After every round, the **scoreboard** shows the points of every team.
- After the last round, the game shows `GAME OVER` and the **winner**.
  If several teams have the same top score, it is a tie.
- Then you are back in the main menu and can play again or quit with `4`.
