package com.mycompany.arraydata;

import java.util.ArrayList;
import java.util.Scanner;

public class ArrayData {

    public static void mainMenu() {
        System.out.println("::: MAIN MENU :::\n"
                + "[1]. Create/register users \n"
                + "[2]. List users \n"
                + "[3]. Search user \n"
                + "[4]. Update user \n"
                + "[5]. Delete user \n"
                + "[6]. Exit \n"
                + ".::: Press an option: ");
    }

    public static void main(String[] args) {
        Scanner data = new Scanner(System.in);

        ArrayList<String> identNumbers = new ArrayList<>();
        ArrayList<String> firstNames = new ArrayList<>();
        ArrayList<String> lastNames = new ArrayList<>();
        ArrayList<String> emails = new ArrayList<>();
        ArrayList<Integer> ages = new ArrayList<>();
        String firstname, lastname, email, key, ident_number;
        int age, opt;
        boolean menu_status = true;

        while (menu_status) {
            mainMenu();
            opt = data.nextInt();
            data.nextLine();

            switch (opt) {
                case 1:
                    System.out.println("::: REGISTER NEW USER :::");
                    System.out.println("\nUser Nro.: " + (firstNames.size() + 1));

                    System.out.println("Identification number: ");
                    ident_number = data.nextLine();
                    System.out.println("First name: ");
                    firstname = data.nextLine();
                    System.out.println("Last name: ");
                    lastname = data.nextLine();
                    System.out.println("Email: ");
                    email = data.nextLine();
                    System.out.println("Age: ");
                    age = data.nextInt();
                    data.nextLine();

                    identNumbers.add(ident_number);
                    firstNames.add(firstname);
                    lastNames.add(lastname);
                    emails.add(email);
                    ages.add(age);
                    System.out.println("\nUser has been registered successfully !!!");
                    System.out.println("\nPress any key to back to main menu.");
                    key = data.nextLine();
                    break;

                case 2:
                    System.out.println("Total users: " + firstNames.size());
                    if (firstNames.size() == 0) {
                        System.out.println("No users !!!");
                    } else {
                        for (int j = 0; j < firstNames.size(); j++) {
                            System.out.println("User " + (j + 1) + ": "
                                    + identNumbers.get(j) + " | "
                                    + firstNames.get(j) + " | "
                                    + lastNames.get(j) + " | "
                                    + emails.get(j) + " | "
                                    + ages.get(j));
                        }
                    }
                    System.out.println("\nPress any key to back to main menu.");
                    key = data.nextLine();
                    break;

                case 3:
                    System.out.println("::: SEARCH USER :::");
                    System.out.println("Enter identification number to search: ");
                    ident_number = data.nextLine();

                    int foundIndex = -1;
                    for (int j = 0; j < identNumbers.size(); j++) {
                        if (identNumbers.get(j).equals(ident_number)) {
                            foundIndex = j;
                            break;
                        }
                    }

                    if (foundIndex == -1) {
                        System.out.println("User not found!");
                    } else {
                        System.out.println("\nUser found:");
                        System.out.println("ID: "        + identNumbers.get(foundIndex));
                        System.out.println("First name: " + firstNames.get(foundIndex));
                        System.out.println("Last name: "  + lastNames.get(foundIndex));
                        System.out.println("Email: "      + emails.get(foundIndex));
                        System.out.println("Age: "        + ages.get(foundIndex));
                    }
                    System.out.println("\nPress any key to back to main menu.");
                    key = data.nextLine();
                    break;

                case 4:
                    System.out.println("::: UPDATE USER :::");
                    System.out.println("Enter identification number to update: ");
                    ident_number = data.nextLine();

                    int updateIndex = -1;
                    for (int j = 0; j < identNumbers.size(); j++) {
                        if (identNumbers.get(j).equals(ident_number)) {
                            updateIndex = j;
                            break;
                        }
                    }

                    if (updateIndex == -1) {
                        System.out.println("User not found!");
                    } else {
                        System.out.println("New first name (current: " + firstNames.get(updateIndex) + "): ");
                        firstNames.set(updateIndex, data.nextLine());

                        System.out.println("New last name (current: " + lastNames.get(updateIndex) + "): ");
                        lastNames.set(updateIndex, data.nextLine());

                        System.out.println("New email (current: " + emails.get(updateIndex) + "): ");
                        emails.set(updateIndex, data.nextLine());

                        System.out.println("New age (current: " + ages.get(updateIndex) + "): ");
                        ages.set(updateIndex, data.nextInt());
                        data.nextLine();

                        System.out.println("\nUser updated successfully!");
                    }
                    System.out.println("\nPress any key to back to main menu.");
                    key = data.nextLine();
                    break;

                case 5:
                    System.out.println("::: DELETE USER :::");
                    System.out.println("Enter identification number to delete: ");
                    ident_number = data.nextLine();

                    int deleteIndex = -1;
                    for (int j = 0; j < identNumbers.size(); j++) {
                        if (identNumbers.get(j).equals(ident_number)) {
                            deleteIndex = j;
                            break;
                        }
                    }

                    if (deleteIndex == -1) {
                        System.out.println("User not found");
                    } else {
                        System.out.println("Are you sure you want to delete "
                                + firstNames.get(deleteIndex) + " " + lastNames.get(deleteIndex)
                                + "? (yes/no): ");
                        String confirm = data.nextLine();
                        if (confirm.equalsIgnoreCase("yes")) {
                            identNumbers.remove(deleteIndex);
                            firstNames.remove(deleteIndex);
                            lastNames.remove(deleteIndex);
                            emails.remove(deleteIndex);
                            ages.remove(deleteIndex);
                            System.out.println("\nUser deleted successfully !!!");
                        } else {
                            System.out.println("Deletion cancelled.");
                        }
                    }
                    System.out.println("\nPress any key to back to main menu.");
                    key = data.nextLine();
                    break;

                case 6:
                    System.out.println("Goodbye!");
                    menu_status = false;
                    break;

                default:
                    System.out.println("Invalid option. Try again.");
                    break;
            }
        }
    }
}