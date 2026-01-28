package SimplePrograms;

import java.util.Random;
import java.util.Scanner;

public class RandomNumberGuesser {
    public static void main(String[] args) {
        System.out.println("Please enter your guessed number between 0 to 100");
        Scanner scan = new Scanner(System.in);
        int guessed = scan.nextInt();
        int randomNumber = generateRandom();
        if (guessed == randomNumber) {
            System.out.println("You win!!!");
        } else {
            System.out.println("Try again... Correct answer: " + randomNumber);
        }
    }

    public static int generateRandom() {
        Random random = new Random();
        return random.nextInt(101);
    }
}

// TODO: add dynamic range specified by user
// TODO: add the functionality to keep the process running without having to rerun
//       until user wants to stop
