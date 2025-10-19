import java.util.Scanner;
import java.util.Random;

public class NumberGame {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        Random random = new Random();
        int min = 1;
        int max = 100;
        boolean playAgain = true;

        while (playAgain) {
            int targetNumber = random.nextInt(max - min + 1) + min;
            int attempts = 0;
            int maxAttempts = 7; // you can change this limit as you wish
            boolean guessedCorrectly = false;

            System.out.println("Guess the number between " + min + " and " + max);

            while (attempts < maxAttempts) {
                System.out.print("Enter your guess: ");
                int userGuess = scanner.nextInt();
                attempts++;

                if (userGuess == targetNumber) {
                    System.out.println("Congratulations! You guessed the correct number in " + attempts + " attempts.");
                    guessedCorrectly = true;
                    break;
                } else if (userGuess < targetNumber) {
                    System.out.println("Too low! Try again.");
                } else {
                    System.out.println("Too high! Try again.");
                }
            }

            if (!guessedCorrectly) {
                System.out.println("Sorry! The correct number was: " + targetNumber);
            }

            System.out.println("Your score: " + (guessedCorrectly ? (maxAttempts - attempts + 1) : 0));
            System.out.print("Do you want to play another round? (yes/no): ");
            String userResponse = scanner.next();

            if (!userResponse.equalsIgnoreCase("yes")) {
                playAgain = false;
            }
        }
        scanner.close();
        System.out.println("Thank you for playing!");
    }
}
