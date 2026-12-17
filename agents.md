# Agent instructions

Basic instructions for AI coding agents (and humans) working on this project.

## Project overview

- A terminal charades game in plain Java. All code lives in `Charades.java`.
- No build tool, no external libraries. Keep it that way unless asked otherwise.

## Build and run

```bash
javac Charades.java
java Charades
```

The project must compile with Java 17 without warnings.

## Code guidelines

- Keep the game in the single file `Charades.java` unless it grows a lot.
- Word lists live in the `CATEGORIES` map at the top of the class. To add a category,
  add one `CATEGORIES.put("Name", new String[] { ... });` entry with at least 10 words.
- Read all user input through `readInt(...)` or `IN.nextLine()`; never create a second `Scanner`.
- Use clear method names and keep methods short.

## Documentation

- When you add or change a feature, update the numbered list in `features.md`.
- Keep `README.md` correct (how to run, how to play, author).

## Testing

- Compile the code and play at least one short game (1 team, 15 seconds, 1 round).
- Check invalid input (letters, numbers out of range) in every prompt.
- Do not commit compiled `.class` files (they are ignored by `.gitignore`).
