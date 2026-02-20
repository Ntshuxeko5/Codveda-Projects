package com;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
import java.util.ArrayList;
import java.util.Scanner;

public class EmployeeManagementSystem {

    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);
        ArrayList<Employee> employees = new ArrayList<>();

        int choice = 0;

        while (choice != 5) {

            System.out.println("\n--- EMPLOYEE MANAGEMENT SYSTEM ---");
            System.out.println("1. Add Employee");
            System.out.println("2. View Employees");
            System.out.println("3. Update Employee");
            System.out.println("4. Delete Employee");
            System.out.println("5. Exit");
            System.out.print("Choose option: ");

            choice = input.nextInt();

            if (choice == 1) {

                System.out.print("Enter ID: ");
                int id = input.nextInt();
                input.nextLine();

                System.out.print("Enter Name: ");
                String name = input.nextLine();

                System.out.print("Enter Salary: ");
                double salary = input.nextDouble();

                employees.add(new Employee(id, name, salary));
                System.out.println("Employee Added Successfully.");

            }
            else if (choice == 2) {

                if (employees.isEmpty()) {
                    System.out.println("No employees found.");
                } else {
                    for (Employee emp : employees) {
                        emp.displayEmployee();
                    }
                }

            }
            else if (choice == 3) {

                System.out.print("Enter Employee ID to Update: ");
                int id = input.nextInt();
                input.nextLine();

                boolean found = false;

                for (Employee emp : employees) {
                    if (emp.getId() == id) {

                        System.out.print("Enter New Name: ");
                        String newName = input.nextLine();

                        System.out.print("Enter New Salary: ");
                        double newSalary = input.nextDouble();

                        emp.setName(newName);
                        emp.setSalary(newSalary);

                        System.out.println("Employee Updated.");
                        found = true;
                        break;
                    }
                }

                if (!found) {
                    System.out.println("Employee Not Found.");
                }

            }
            else if (choice == 4) {

                System.out.print("Enter Employee ID to Delete: ");
                int id = input.nextInt();

                boolean removed = false;

                for (int i = 0; i < employees.size(); i++) {
                    if (employees.get(i).getId() == id) {
                        employees.remove(i);
                        System.out.println("Employee Deleted.");
                        removed = true;
                        break;
                    }
                }

                if (!removed) {
                    System.out.println("Employee Not Found.");
                }

            }
            else if (choice == 5) {
                System.out.println("System Closed.");
            }
            else {
                System.out.println("Invalid Option.");
            }
        }
    }
}
