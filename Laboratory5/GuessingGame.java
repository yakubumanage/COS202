/*YAKUBU TIMOTHY SOLOMON
CIS/CSS/24/006
CYBER SECURITY*/
/*
 * Laboratory 5
 * Task 5.7: Number Guessing Game
 * Description: This program generates a random number
 * between 1 and 100 and allows the user to guess it.
 * It provides hints until the correct number is guessed.
 */
package Laboratory5;

import java.util.Scanner;

public class GuessingGame {
    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        int secretNumber = (int) (Math.random() * 100) + 1;
        int guess;
        int attempts = 0;

        System.out.println("Welcome to the Number Guessing Game!");
        System.out.println("Guess a number between 1 and 100.");

        do {
            System.out.print("Enter your guess: ");
            guess = input.nextInt();

            attempts++;

            if (guess < secretNumber) {
                System.out.println("Too low! Try again.");
            } else if (guess > secretNumber) {
                System.out.println("Too high! Try again.");
            } else {
                System.out.println("Congratulations! You guessed correctly.");
                System.out.println("Number of attempts: " + attempts);
            }

        } while (guess != secretNumber);

        input.close();
    }
}