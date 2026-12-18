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

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("=============================");
        System.out.println("    Welcome to CHARADES!");
        System.out.println("=============================");

        boolean running = true;

        while (running) {
            System.out.println();
            System.out.println("Main menu");
            System.out.println("1. List categories");
            System.out.println("2. Quit");
            System.out.print("Choose an option: ");

            String choice = scanner.nextLine();

            if (choice.equals("1")) {
                listCategories();
            } else if (choice.equals("2")) {
                running = false;
            } else {
                System.out.println("Please type 1 or 2.");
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
}
