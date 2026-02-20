package com;

import java.util.Scanner;

public class LibraryApplication {

    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);
        LibraryService service = new LibraryService();

        int choice = 0;

        while (choice != 5) {

            System.out.println("\nLIBRARY MANAGEMENT SYSTEM");
            System.out.println("1. Add Book");
            System.out.println("2. View Books");
            System.out.println("3. Borrow Book");
            System.out.println("4. Return Book");
            System.out.println("5. Exit");
            System.out.print("Choose option: ");

            choice = input.nextInt();
            input.nextLine();

            if (choice == 1) {

                System.out.print("Enter Book Title: ");
                String title = input.nextLine();

                System.out.print("Enter Author Name: ");
                String author = input.nextLine();

                service.addBook(title, author);

            }
            else if (choice == 2) {

                service.viewBooks();

            }
            else if (choice == 3) {

                System.out.print("Enter Book ID to Borrow: ");
                int id = input.nextInt();
                service.borrowBook(id);

            }
            else if (choice == 4) {

                System.out.print("Enter Book ID to Return: ");
                int id = input.nextInt();
                service.returnBook(id);

            }
            else if (choice == 5) {

                System.out.println("Library System Closed.");

            }
            else {

                System.out.println("Invalid Option.");
            }
        }
    }
}
