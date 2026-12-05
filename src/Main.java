import java.util.Random;
import java.util.Scanner;

public class Main {
    private static final Scanner scanner = new Scanner(System.in);
    private static final Random random = new Random();
    private static int bestScore = Integer.MAX_VALUE;

    public static void main(String[] args) {
        System.out.println("________________________");
        System.out.println("| NUMBER GUESSING GAME |");
        System.out.println("________________________");
        System.out.println("Welcome to the Number Guessing Game!");
        System.out.println("Guess the secret number and test your luck!");

        boolean playAgain = true;
        while (playAgain) {
            playGame();
            System.out.println("\nWould you like to play again?");
            System.out.println("1. Yes");
            System.out.println("2. No");
            int choice = readInteger("Enter your choice: ", 1, 2);
            if (choice == 1) {
                playAgain = true;
            } else {
                playAgain = false;
            }
        }

        System.out.println("\n__________________________");
        System.out.println("| THANK YOU FOR PLAYING! |");
        System.out.println("__________________________");

        if (bestScore != Integer.MAX_VALUE) {
            System.out.println("Your best score: " + bestScore + " attempts");
        }
        System.out.println("Goodbye!");
        scanner.close();
    }

    private static void playGame() {
        System.out.println("\nSelect Difficulty Level:");
        System.out.println("1. Easy   (1 - 50)");
        System.out.println("2. Medium (1 - 100)");
        System.out.println("3. Hard   (1 - 200)");
        int difficulty = readInteger("Choose difficulty: ", 1, 3);
        int maxNumber;
        switch (difficulty) {
            case 1:
                maxNumber = 50;
                break;
            case 2:
                maxNumber = 100;
                break;
            case 3:
                maxNumber = 200;
                break;
            default:
                maxNumber = 100;
        }
        int secretNumber = random.nextInt(maxNumber) + 1;
        int attempts = 0;
        int guess;
        System.out.println("\nI have selected a number between 1 and " + maxNumber + ".");
        System.out.println("Try to guess the number!");
        while (true) {
            guess = readInteger("\nEnter your guess: ", 1, maxNumber);
            attempts++;
            if (guess > secretNumber) {
                System.out.println("Too High! Try a smaller number.");
            } else if (guess < secretNumber) {
                System.out.println("Too Low! Try a larger number.");
            } else {
                System.out.println("\nCongratulations! You guessed correctly!");
                System.out.println("The secret number was: " + secretNumber);
                System.out.println("Total attempts: " + attempts);
                if (attempts < bestScore) {
                    bestScore = attempts;
                    System.out.println("New Best Score!");
                }
                break;
            }
        }
    }
    private static int readInteger(String message, int min, int max) {
        while (true) {
            System.out.print(message);
            if (scanner.hasNextInt()) {
                int number = scanner.nextInt();
                if (number >= min && number <= max) {
                    return number;
                } else {
                    System.out.println(
                            "Invalid input! Enter a number between "
                                    + min + " and " + max + "."
                    );
                }
            } else {
                System.out.println("Invalid input! Please enter a valid number.");
                scanner.next();
            }
        }
    }
}