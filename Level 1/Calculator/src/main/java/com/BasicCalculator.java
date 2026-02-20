package com;
import java.util.Scanner;
//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class BasicCalculator {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        int endProgram = 0;

        while (endProgram != 5) {

            System.out.println("\n---BASIC CALCULATOR ---");
            System.out.println("1. Addition");
            System.out.println("2. Subtraction");
            System.out.println("3. Multiplication");
            System.out.println("4. Division");
            System.out.println("5. Exit");
            System.out.print("Choose an operation (1-5): ");

            int choice = input.nextInt();

            if (choice == 5) {
                System.out.println("---Calculator Closed.---");
                break;
            }

            System.out.print("Enter first number: ");
            double num1 = input.nextDouble();

            System.out.print("Enter second number: ");
            double num2 = input.nextDouble();

            double result;

            if (choice == 1) {
                result = num1 + num2;
                System.out.println("Result: " + result);

            } else if (choice == 2) {
                result = num1 - num2;
                System.out.println("Result: " + result);

            } else if (choice == 3) {
                result = num1 * num2;
                System.out.println("Result: " + result);

            } else if (choice == 4) {

                if (num2 == 0) {
                    System.out.println("Error: Cannot divide by zero.");
                } else {
                    result = num1 / num2;
                    System.out.println("Result: " + result);
                }

            } else {
                System.out.println("Invalid choice. Try again.");
            }
        }
    }
}