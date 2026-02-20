package com;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
import java.util.Scanner;

public class BSTApplication {

    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);
        BinarySearchTree bst = new BinarySearchTree();

        int choice = 0;

        while (choice != 6) {

            System.out.println("\nBINARY SEARCH TREE");
            System.out.println("1. Insert");
            System.out.println("2. Search");
            System.out.println("3. Delete");
            System.out.println("4. Inorder Traversal");
            System.out.println("5. Preorder Traversal");
            System.out.println("6. Exit");
            System.out.print("Choose option: ");

            choice = input.nextInt();

            if (choice == 1) {

                System.out.print("Enter value to insert: ");
                int value = input.nextInt();
                bst.root = bst.insert(bst.root, value);

            }
            else if (choice == 2) {

                System.out.print("Enter value to search: ");
                int value = input.nextInt();

                if (bst.search(bst.root, value)) {
                    System.out.println("Value found in tree.");
                } else {
                    System.out.println("Value not found.");
                }

            }
            else if (choice == 3) {

                System.out.print("Enter value to delete: ");
                int value = input.nextInt();
                bst.root = bst.delete(bst.root, value);

                System.out.println("Deletion completed.");

            }
            else if (choice == 4) {

                System.out.println("Inorder Traversal:");
                bst.inorder(bst.root);
                System.out.println();

            }
            else if (choice == 5) {

                System.out.println("Preorder Traversal:");
                bst.preorder(bst.root);
                System.out.println();

            }
            else if (choice == 6) {

                System.out.println("BST Program Closed.");

            }
            else {

                System.out.println("Invalid Option.");
            }
        }
    }
}
