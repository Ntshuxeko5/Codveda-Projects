package com;

import java.util.Scanner;

public class BankingApplication {

    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        System.out.print("Enter Account Holder Name: ");
        String name = input.nextLine();

        System.out.print("Enter Initial Balance: ");
        double initialBalance = input.nextDouble();

        BankAccount account = new BankAccount(name, initialBalance);

        int choice = 0;

        while (choice != 4) {

            System.out.println("\n--- SIMPLE BANKING SYSTEM ---");
            System.out.println("1. Deposit");
            System.out.println("2. Withdraw");
            System.out.println("3. Check Balance");
            System.out.println("4. Exit");
            System.out.print("Choose option: ");

            choice = input.nextInt();

            if (choice == 1) {

                System.out.print("Enter Deposit Amount: ");
                double amount = input.nextDouble();
                account.deposit(amount);

            }
            else if (choice == 2) {

                System.out.print("Enter Withdrawal Amount: ");
                double amount = input.nextDouble();
                account.withdraw(amount);

            }
            else if (choice == 3) {

                account.checkBalance();

            }
            else if (choice == 4) {

                System.out.println("Thank you for using the banking system.");

            }
            else {

                System.out.println("Invalid Option.");
            }
        }
    }
}
