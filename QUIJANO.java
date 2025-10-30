/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package javaapplication11;
import java.util.Scanner;

public class JavaApplication11 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        // Arrays to store usernames and passwords
        String[] usernames = new String[100];
        String[] passwords = new String[100];
        int userCount = 0; // counter for number of registered users

        boolean running = true;

        while (running) {
            // MENU LOOP
            System.out.println("\n==== LOGIN SYSTEM ====");
            System.out.println("[1] Login");
            System.out.println("[2] Register");
            System.out.println("[3] Exit");
            System.out.print("Choose an option: ");
            int choice = input.nextInt();
            input.nextLine(); // consume newline

            switch (choice) {
                case 1: // LOGIN
                    System.out.print("Enter username: ");
                    String loginUser = input.nextLine();
                    System.out.print("Enter password: ");
                    String loginPass = input.nextLine();

                    boolean found = false;
                    for (int i = 0; i < userCount; i++) {
                        if (usernames[i].equals(loginUser) && passwords[i].equals(loginPass)) {
                            System.out.println("Hello, " + loginUser + "!");
                            found = true;
                            break;
                        }
                    }

                    if (!found) {
                        System.out.println("Invalid username or password!");
                    }
                    break;

                case 2: // REGISTER
                    System.out.print("Enter new username: ");
                    String newUser = input.nextLine();

                    // Check if username already exists
                    boolean exists = false;
                    for (int i = 0; i < userCount; i++) {
                        if (usernames[i].equals(newUser)) {
                            exists = true;
                            break;
                        }
                    }

                    if (exists) {
                        System.out.println("Username already exists!");
                        break;
                    }

                    System.out.print("Enter password: ");
                    String newPass = input.nextLine();
                    System.out.print("Confirm password: ");
                    String confirmPass = input.nextLine();

                    if (!newPass.equals(confirmPass)) {
                        System.out.println("Passwords do not match!");
                    } else {
                        usernames[userCount] = newUser;
                        passwords[userCount] = newPass;
                        userCount++;
                        System.out.println("Registration successful!");
                    }
                    break;

                case 3: // EXIT
                    System.out.println("Goodbye!");
                    running = false;
                    break;

                default:
                    System.out.println("Invalid option! Please try again.");
            }
        }

        input.close();
    }
}