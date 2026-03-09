import java.util.Random;
import java.util.Scanner;

public class Guesser {

    Scanner input = new Scanner(System.in);

    public static void main(String[] args) {
        new Guesser();
    }

    public Guesser() {

        int choice = -1;

        while (choice != 0) {

            System.out.println("0) Exit");
            System.out.println("1) Human Guesser");
            System.out.println("2) Computer guesser");
            System.out.print("\nPlease enter 0-2: ");

            choice = input.nextInt();
            input.nextLine();

            if (choice == 1) {
                humanGuesser();
            } 
            else if (choice == 2) {
                computerGuesser();
            }
        }
    }

    public void humanGuesser() {

        System.out.println("human guesser");

        int number = (int)(Math.random() * 100) + 1;
        int guess = 0;
        int count = 1;

        while (guess != number) {

            System.out.print(count + ") Please enter a number: ");
            guess = input.nextInt();

            if (guess < number) {
                System.out.println("too low...");
            } 
            else if (guess > number) {
                System.out.println("too high...");
            } 
            else {
                System.out.println("got it!\n");
                System.out.println("Very good!\n");
            }

            count++;
        }

        input.nextLine();
    }

    public void computerGuesser() {

        System.out.println("computer guesser");

        int low = 1;
        int high = 100;
        int guess;
        int count = 1;

        while (true) {

            guess = (low + high) / 2;

            System.out.println(count + ") I guess " + guess);
            System.out.print("Too (H)igh, too (L)ow, or (C)orrect? ");

            String response = input.nextLine().toLowerCase();

            if (response.equals("c")) {
                break;
            } 
            else if (response.equals("h")) {
                high = guess;
            } 
            else if (response.equals("l")) {
                low = guess;
            }

            count++;
        }

        System.out.println();
    }
}
