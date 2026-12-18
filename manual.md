# Manual

This manual explains how to start the Charades game and how to interact with it.
All interaction happens in the terminal: you type a number and press **Enter**.

> The game is still in development. Right now you can list the categories.
> The playable game will be added in the next versions (see [features.md](features.md)).

## 1. Start the program

Open a terminal in the project folder and run:

```bash
javac Charades.java
java Charades
```

## 2. Main menu

After starting, you see:

```
=============================
    Welcome to CHARADES!
=============================

Main menu
1. List categories
2. Quit
Choose an option:
```

| Input | What happens |
| --- | --- |
| `1` | Shows all word categories |
| `2` | Closes the program |
| anything else | Shows `Please type 1 or 2.` and the menu again |

## 3. List categories

Type `1` and press Enter. The program shows every category with the number of words in it:

```
Available categories:
1. Animals (10 words)
2. Movies (8 words)
3. Actions (8 words)
4. Jobs (8 words)
5. Sports (8 words)
```

After that, the main menu appears again.

## 4. Quit

Type `2` and press Enter. The program says `Thanks for playing. Bye!` and ends.
