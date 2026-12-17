import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Scanner;

public class Charades {

    private static final Map<String, String[]> CATEGORIES = new LinkedHashMap<>();

    static {
        CATEGORIES.put("Animals", new String[] {
            "Elephant", "Kangaroo", "Penguin", "Monkey", "Snake", "Giraffe", "Chicken",
            "Frog", "Crab", "Octopus", "Lion", "Dolphin", "Butterfly", "Horse", "Cat"
        });
        CATEGORIES.put("Movies", new String[] {
            "Titanic", "Jaws", "The Lion King", "Star Wars", "Harry Potter", "Frozen",
            "Jurassic Park", "Spider-Man", "Finding Nemo", "Toy Story", "Shrek",
            "The Matrix", "Home Alone", "Batman", "Rocky"
        });
        CATEGORIES.put("Actions", new String[] {
            "Swimming", "Cooking", "Brushing teeth", "Driving a car", "Playing guitar",
            "Dancing", "Fishing", "Sleeping", "Climbing a ladder", "Taking a selfie",
            "Juggling", "Skiing", "Washing dishes", "Boxing", "Painting a wall"
        });
        CATEGORIES.put("Jobs", new String[] {
            "Doctor", "Firefighter", "Teacher", "Chef", "Pilot", "Police officer",
            "Hairdresser", "Photographer", "Astronaut", "Waiter", "Farmer",
            "Mechanic", "Dentist", "Magician", "Lifeguard"
        });
        CATEGORIES.put("Sports", new String[] {
            "Football", "Basketball", "Tennis", "Golf", "Bowling", "Surfing",
            "Archery", "Volleyball", "Baseball", "Karate", "Ice skating",
            "Weightlifting", "Table tennis", "Cycling", "Skateboarding"
        });
    }

    private static final Scanner IN = new Scanner(System.in);

    public static void main(String[] args) {
        System.out.println("=================================");
        System.out.println("        C H A R A D E S");
        System.out.println("=================================");

        while (true) {
            System.out.println();
            System.out.println("Main menu");
            System.out.println("  1. Play a game");
            System.out.println("  2. List categories");
            System.out.println("  3. Show rules");
            System.out.println("  4. Quit");
            int choice = readInt("Choose an option: ", 1, 4);
            switch (choice) {
                case 1 -> playGame();
                case 2 -> listCategories();
                case 3 -> showRules();
                default -> {
                    System.out.println("Thanks for playing. Bye!");
                    return;
                }
            }
        }
    }

    private static void listCategories() {
        System.out.println();
        System.out.println("Available categories:");
        int i = 1;
        for (Map.Entry<String, String[]> entry : CATEGORIES.entrySet()) {
            System.out.printf("  %d. %s (%d words)%n", i++, entry.getKey(), entry.getValue().length);
        }
        System.out.printf("  %d. Mixed (all categories)%n", i);
    }

    private static void showRules() {
        System.out.println();
        System.out.println("Rules:");
        System.out.println("  - Teams take turns. One player of the team is the actor.");
        System.out.println("  - Only the actor looks at the screen.");
        System.out.println("  - The actor acts out the word WITHOUT speaking or pointing at objects.");
        System.out.println("  - When the team guesses it, the actor presses Enter (+1 point).");
        System.out.println("  - Type 's' + Enter to skip a word (no points).");
        System.out.println("  - Type 'q' + Enter to end the turn early.");
        System.out.println("  - Answers given after the time ran out do not count.");
        System.out.println("  - After all rounds, the team with the most points wins.");
    }

    private static void playGame() {
        System.out.println();
        int teamCount = readInt("How many teams? (1-4): ", 1, 4);
        String[] teams = new String[teamCount];
        int[] scores = new int[teamCount];
        for (int t = 0; t < teamCount; t++) {
            System.out.print("Name of team " + (t + 1) + " (Enter for \"Team " + (t + 1) + "\"): ");
            String name = IN.nextLine().trim();
            teams[t] = name.isEmpty() ? "Team " + (t + 1) : name;
        }

        listCategories();
        int categoryChoice = readInt("Choose a category: ", 1, CATEGORIES.size() + 1);
        List<String> pool = buildWordPool(categoryChoice);

        int seconds = readInt("Seconds per turn (15-180): ", 15, 180);
        int rounds = readInt("Rounds per team (1-10): ", 1, 10);

        Deck deck = new Deck(pool);

        for (int round = 1; round <= rounds; round++) {
            for (int t = 0; t < teamCount; t++) {
                System.out.println();
                System.out.println("---------------------------------");
                System.out.printf("Round %d of %d - %s%n", round, rounds, teams[t]);
                System.out.println("---------------------------------");
                System.out.println("Hand the computer to the actor of " + teams[t] + ".");
                System.out.print("Actor: press Enter to start the timer (" + seconds + "s)...");
                IN.nextLine();
                int points = playTurn(deck, seconds);
                scores[t] += points;
                System.out.printf("%s scored %d point(s) this turn. Total: %d%n", teams[t], points, scores[t]);
            }
            if (round < rounds) {
                printScoreboard(teams, scores);
            }
        }

        announceWinner(teams, scores);
    }

    private static List<String> buildWordPool(int categoryChoice) {
        List<String> pool = new ArrayList<>();
        int i = 1;
        for (String[] words : CATEGORIES.values()) {
            if (categoryChoice == i || categoryChoice == CATEGORIES.size() + 1) {
                Collections.addAll(pool, words);
            }
            i++;
        }
        return pool;
    }

    private static int playTurn(Deck deck, int seconds) {
        long deadline = System.currentTimeMillis() + seconds * 1000L;
        int correct = 0;
        int skipped = 0;

        while (true) {
            long remaining = deadline - System.currentTimeMillis();
            if (remaining <= 0) {
                System.out.println(">>> TIME'S UP! <<<");
                break;
            }
            String word = deck.next();
            clearScreen();
            System.out.printf("Time left: %ds   Correct: %d   Skipped: %d%n%n", (remaining + 999) / 1000, correct, skipped);
            System.out.println("   >>>  " + word.toUpperCase() + "  <<<");
            System.out.println();
            System.out.print("[Enter] = guessed   s = skip   q = end turn: ");
            String input = IN.nextLine().trim().toLowerCase();

            if (System.currentTimeMillis() > deadline) {
                System.out.println(">>> TIME'S UP! That last one does not count. <<<");
                break;
            }
            if (input.equals("q")) {
                System.out.println("Turn ended early.");
                break;
            } else if (input.equals("s")) {
                skipped++;
            } else {
                correct++;
            }
        }
        System.out.printf("Turn summary: %d correct, %d skipped.%n", correct, skipped);
        return correct;
    }

    private static void printScoreboard(String[] teams, int[] scores) {
        System.out.println();
        System.out.println("Scoreboard:");
        for (int t = 0; t < teams.length; t++) {
            System.out.printf("  %-20s %3d%n", teams[t], scores[t]);
        }
    }

    private static void announceWinner(String[] teams, int[] scores) {
        System.out.println();
        System.out.println("=========== GAME OVER ===========");
        printScoreboard(teams, scores);
        if (teams.length == 1) {
            System.out.println("Final score: " + scores[0] + " point(s). Can you beat it next time?");
            return;
        }
        int best = 0;
        for (int s : scores) {
            best = Math.max(best, s);
        }
        List<String> winners = new ArrayList<>();
        for (int t = 0; t < teams.length; t++) {
            if (scores[t] == best) {
                winners.add(teams[t]);
            }
        }
        if (winners.size() == 1) {
            System.out.println("Winner: " + winners.get(0) + "!");
        } else {
            System.out.println("It's a tie between: " + String.join(", ", winners) + "!");
        }
    }

    private static int readInt(String prompt, int min, int max) {
        while (true) {
            System.out.print(prompt);
            String line = IN.nextLine().trim();
            try {
                int value = Integer.parseInt(line);
                if (value >= min && value <= max) {
                    return value;
                }
            } catch (NumberFormatException ignored) {
            }
            System.out.printf("Please enter a number between %d and %d.%n", min, max);
        }
    }

    private static void clearScreen() {
        for (int i = 0; i < 40; i++) {
            System.out.println();
        }
    }

    /** Shuffled words; no word repeats until every word has been used once. */
    private static class Deck {
        private final List<String> words;
        private int index;

        Deck(List<String> words) {
            this.words = new ArrayList<>(words);
            Collections.shuffle(this.words);
        }

        String next() {
            if (index >= words.size()) {
                Collections.shuffle(words);
                index = 0;
            }
            return words.get(index++);
        }
    }
}
