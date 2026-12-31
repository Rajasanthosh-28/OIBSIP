import java.util.Random;
import java.util.Scanner;

public class NumberGuessingGame {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        Random random = new Random();

        int round = 1;
        int totalWins = 0;

        while (true) {

            System.out.println("\n================================");
            System.out.println("       NUMBER GUESSING GAME");
            System.out.println("================================");

            System.out.println("\nSelect Difficulty:");
            System.out.println("1. Easy   (1-50, 10 Attempts)");
            System.out.println("2. Medium (1-100, 7 Attempts)");
            System.out.println("3. Hard   (1-200, 5 Attempts)");

            System.out.print("\nEnter your choice: ");

            if (!sc.hasNextInt()) {
                System.out.println("Invalid input! Enter a number.");
                sc.next();
                continue;
            }

            int choice = sc.nextInt();

            int maxNumber;
            int maxAttempts;

            if (choice == 1) {
                maxNumber = 50;
                maxAttempts = 10;
            } else if (choice == 2) {
                maxNumber = 100;
                maxAttempts = 7;
            } else if (choice == 3) {
                maxNumber = 200;
                maxAttempts = 5;
            } else {
                System.out.println("Invalid difficulty choice!");
                continue;
            }

            int number = random.nextInt(maxNumber) + 1;
            int attempts = 0;
            boolean won = false;

            System.out.println("\nRound: " + round);
            System.out.println("Guess a number between 1 and " + maxNumber);

            while (attempts < maxAttempts) {

                System.out.print("\nEnter your guess: ");

                if (!sc.hasNextInt()) {
                    System.out.println("Please enter a valid number!");
                    sc.next();
                    continue;
                }

                int guess = sc.nextInt();

                if (guess < 1 || guess > maxNumber) {
                    System.out.println("Enter a number between 1 and " + maxNumber);
                    continue;
                }

                attempts++;

                System.out.println("Attempt: " + attempts + "/" + maxAttempts);

                if (guess > number) {
                    System.out.println("Too High!");
                } else if (guess < number) {
                    System.out.println("Too Low!");
                } else {
                    System.out.println("Correct! You Won!");
                    won = true;
                    totalWins++;
                    break;
                }

                System.out.println("Attempts Remaining: " +
                        (maxAttempts - attempts));
            }

            if (!won) {
                System.out.println("\nYou Lost!");
                System.out.println("Correct Number: " + number);
            }

            System.out.println("\n---------- ROUND SUMMARY ----------");

            if (won) {
                System.out.println("Round " + round +
                        " - Guessed in " + attempts + " attempts");
            } else {
                System.out.println("Round " + round + " - Not completed");
            }

            System.out.print("\nPlay Again? (yes/no): ");
            String playAgain = sc.next();

            if (playAgain.equalsIgnoreCase("no")) {
                System.out.println("\nTotal Rounds: " + round);
                System.out.println("Total Wins: " + totalWins);
                System.out.println("Thank you for playing!");
                break;
            }

            if (!playAgain.equalsIgnoreCase("yes")) {
                System.out.println("Invalid choice. Exiting game.");
                break;
            }

            round++;
        }

        sc.close();
    }
}