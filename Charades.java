import java.util.Random;
import java.util.Scanner;

public class Charades {

    // The names of the categories.
    static String[] categoryNames = {"Animals", "Movies", "Actions", "Jobs", "Sports"};

    // The words of each category, in the same order as categoryNames.
    // words[0] belongs to "Animals", words[1] to "Movies", and so on.
    static String[][] words = {
        {"Elephant", "Kangaroo", "Penguin", "Monkey", "Snake", "Giraffe", "Chicken", "Frog", "Lion", "Cat"},
        {"Titanic", "Jaws", "The Lion King", "Star Wars", "Harry Potter", "Frozen", "Shrek", "Batman"},
        {"Swimming", "Cooking", "Brushing teeth", "Driving a car", "Dancing", "Fishing", "Sleeping", "Juggling"},
        {"Doctor", "Firefighter", "Teacher", "Chef", "Pilot", "Waiter", "Farmer", "Magician"},
        {"Football", "Basketball", "Tennis", "Golf", "Bowling", "Surfing", "Karate", "Cycling"}
    };

    // One Scanner and one Random for the whole program.
    static Scanner scanner = new Scanner(System.in);
    static Random random = new Random();

    public static void main(String[] args) {
        System.out.println("=============================");
        System.out.println("    Welcome to CHARADES!");
        System.out.println("=============================");

        boolean running = true;

        while (running) {
            System.out.println();
            System.out.println("Main menu");
            System.out.println("1. Play a game");
            System.out.println("2. List categories");
            System.out.println("3. Show rules");
            System.out.println("4. Quit");

            int choice = readNumber("Choose an option: ", 1, 4);

            if (choice == 1) {
                playGame();
            } else if (choice == 2) {
                listCategories();
            } else if (choice == 3) {
                showRules();
            } else {
                running = false;
            }
        }

        System.out.println("Thanks for playing. Bye!");
        scanner.close();
    }

    // Prints every category with its number and how many words it has.
    static void listCategories() {
        System.out.println();
        System.out.println("Available categories:");

        for (int i = 0; i < categoryNames.length; i++) {
            int number = i + 1;
            String name = categoryNames[i];
            int wordCount = words[i].length;

            System.out.println(number + ". " + name + " (" + wordCount + " words)");
        }
    }

    // Prints the rules of the game.
    static void showRules() {
        System.out.println();
        System.out.println("Rules:");
        System.out.println("- Teams take turns. One player of the team is the actor.");
        System.out.println("- Only the actor looks at the screen.");
        System.out.println("- The actor acts out the word without speaking.");
        System.out.println("- Team guessed it? The actor presses Enter (+1 point).");
        System.out.println("- Type s and Enter to skip a word (no point).");
        System.out.println("- Type q and Enter to end the turn early.");
        System.out.println("- Answers after the time is up do not count.");
        System.out.println("- After the last round, the team with the most points wins.");
    }

    // Asks for the game settings, lets every team play, and shows the winner.
    static void playGame() {
        System.out.println();

        // Teams
        int teamCount = readNumber("How many teams? (2-4): ", 2, 4);
        String[] teamNames = new String[teamCount];
        int[] scores = new int[teamCount]; // every score starts at 0

        for (int i = 0; i < teamCount; i++) {
            System.out.print("Name of team " + (i + 1) + ": ");
            String name = scanner.nextLine().trim();

            if (name.isEmpty()) {
                name = "Team " + (i + 1);
            }
            teamNames[i] = name;
        }

        // Category, time and rounds
        listCategories();
        int category = readNumber("Choose a category: ", 1, categoryNames.length) - 1;
        int seconds = readNumber("Seconds per turn (15-180): ", 15, 180);
        int rounds = readNumber("How many rounds? (1-10): ", 1, 10);

        // Play all rounds. In every round, every team has one turn.
        for (int round = 1; round <= rounds; round++) {
            for (int team = 0; team < teamCount; team++) {
                System.out.println();
                System.out.println("-----------------------------");
                System.out.println("Round " + round + " of " + rounds + ": " + teamNames[team]);
                System.out.println("-----------------------------");
                System.out.print("Actor of " + teamNames[team] + ", press Enter to start the timer...");
                scanner.nextLine();

                int points = playTurn(category, seconds);
                scores[team] = scores[team] + points;
            }
            printScoreboard(teamNames, scores);
        }

        showWinner(teamNames, scores);
    }

    // Plays one turn and returns the number of correctly guessed words.
    static int playTurn(int category, int seconds) {
        // System.currentTimeMillis() is the current time in milliseconds.
        long endTime = System.currentTimeMillis() + seconds * 1000L;
        int correct = 0;
        int skipped = 0;

        while (true) {
            long millisLeft = endTime - System.currentTimeMillis();
            if (millisLeft <= 0) {
                System.out.println("TIME'S UP!");
                break;
            }

            String word = randomWord(category);

            System.out.println();
            System.out.println("Time left: " + (millisLeft / 1000) + " seconds");
            System.out.println(">>> " + word.toUpperCase() + " <<<");
            System.out.print("[Enter] = guessed, s = skip, q = end turn: ");
            String input = scanner.nextLine().trim();

            // The time may have run out while the actor was acting.
            if (System.currentTimeMillis() > endTime) {
                System.out.println("TIME'S UP! That last answer does not count.");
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

        System.out.println("Turn summary: " + correct + " correct, " + skipped + " skipped.");
        return correct;
    }

    // Returns a random word from the chosen category.
    static String randomWord(int category) {
        String[] categoryWords = words[category];
        int index = random.nextInt(categoryWords.length);
        return categoryWords[index];
    }

    // Prints every team with its points.
    static void printScoreboard(String[] teamNames, int[] scores) {
        System.out.println();
        System.out.println("Scoreboard:");

        for (int i = 0; i < teamNames.length; i++) {
            System.out.println("  " + teamNames[i] + ": " + scores[i] + " points");
        }
    }

    // Finds the team(s) with the most points and announces the winner or a tie.
    static void showWinner(String[] teamNames, int[] scores) {
        int bestScore = scores[0];
        for (int i = 1; i < scores.length; i++) {
            if (scores[i] > bestScore) {
                bestScore = scores[i];
            }
        }

        String winners = "";
        int winnerCount = 0;
        for (int i = 0; i < scores.length; i++) {
            if (scores[i] == bestScore) {
                if (winnerCount > 0) {
                    winners = winners + " and ";
                }
                winners = winners + teamNames[i];
                winnerCount++;
            }
        }

        System.out.println();
        System.out.println("========= GAME OVER =========");
        if (winnerCount == 1) {
            System.out.println("The winner is " + winners + " with " + bestScore + " points!");
        } else {
            System.out.println("It's a tie between " + winners + " with " + bestScore + " points!");
        }
    }

    // Asks until the user types a whole number between min and max, then returns it.
    static int readNumber(String question, int min, int max) {
        while (true) {
            System.out.print(question);
            String input = scanner.nextLine().trim();

            try {
                int number = Integer.parseInt(input);
                if (number >= min && number <= max) {
                    return number;
                }
            } catch (NumberFormatException e) {
                // Integer.parseInt fails when the input is not a number, for example "abc".
            }

            System.out.println("Please type a number from " + min + " to " + max + ".");
        }
    }
}
