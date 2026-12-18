# Agent instructions

Basic instructions for AI coding agents (and humans) working on this project.

## Project overview

- A terminal charades game in plain Java. All code lives in `Charades.java`.
- No build tool, no external libraries.
- The author is a beginner: keep the code simple and easy to read.

## Build and run

```bash
javac Charades.java
java Charades
```

The project must always compile.

## Code guidelines

- Use only beginner-level Java: variables, `if`/`else`, loops, arrays, `static` methods and `Scanner`.
- Use clear variable and method names, and keep methods short.
- Words are stored in the arrays `categoryNames` and `words` at the top of the class.
  To add a category, add its name to `categoryNames` and its words to `words` at the same position.
- Use only the one `scanner` field for reading input, and `readNumber(...)` when a number is needed.
- Add one feature at a time.

## Documentation

- When a feature is finished, mark it with ✅ in `features.md`.
- When the way the user interacts with the program changes, update `manual.md`.
- Keep `README.md` correct (how to run, author).

## Testing

- Compile the code and try every menu option, including invalid input.
- Do not commit compiled `.class` files (they are ignored by `.gitignore`).
