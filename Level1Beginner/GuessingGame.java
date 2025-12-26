import java.util.Random;
import java.util.Scanner;

public class GuessingGame {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        Random random = new Random();

        int secretNumber = random.nextInt(10) + 1;
        int userGuess;

        System.out.println(" Welcome to the Number Guessing Game!");
        System.out.println("Guess a number between 1 and 10.");

        while (true) {
            System.out.print("Enter your guess: ");
            userGuess = sc.nextInt();

            if (userGuess == secretNumber) {
                System.out.println(" Congratulations! You guessed the correct number.");
                break;
            } 
            else if (userGuess < secretNumber) {
                System.out.println("Too Low! Try again.");
            } 
            else {
                System.out.println("Too High! Try again.");
            }
        }
        sc.close();
    }
}
