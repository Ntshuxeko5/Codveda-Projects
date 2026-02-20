package com;

import java.util.Scanner;
import java.util.Random;

public class NumberGuessingGame {

    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);
        Random random = new Random();

        int number = random.nextInt(10) + 1; // 1–10
        int attempts = 0;
        int maxAttempts = 5;
        int guess = 0;

        System.out.println("--- NUMBER GUESSING GAME ---");
        System.out.println("Guess a number between 1 and 10.");
        System.out.println("You have 5 attempts.");

        while (guess != number && attempts < maxAttempts) {

            System.out.print("Enter your guess: ");
            guess = input.nextInt();
            attempts++;

            if (guess > number) {
                System.out.println("Too high!");
            }
            else if (guess < number) {
                System.out.println("Too low!");
            }
            else {
                System.out.println("Correct! You guessed the number.");
            }
        }

        if (guess != number) {
            System.out.println("Game Over. The correct number was: " + number);
        }
    }
}
