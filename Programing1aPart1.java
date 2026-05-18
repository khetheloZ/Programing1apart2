package com.mycompany.programing1apart2;

import java.util.Scanner;

public class Programing1aPart1 {

    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);
        Login userAccount = null;

        System.out.println("=============================");
        System.out.println("  Welcome to QuickChat App   ");
        System.out.println("=============================");

        while (true) {
            System.out.println("\n--- MAIN MENU ---");
            System.out.println("1. Register");
            System.out.println("2. Login");
            System.out.println("3. Exit");
            System.out.print("Your choice: ");
            String choice = input.nextLine().trim();

            switch (choice) {
                case "1":
                    System.out.print("Enter First Name: ");
                    String fName = input.nextLine().trim();

                    System.out.print("Enter Last Name: ");
                    String lName = input.nextLine().trim();

                    System.out.print("Enter Username (must contain '_' and be max 5 chars): ");
                    String user = input.nextLine().trim();

                    System.out.print("Enter Password (min 8 chars, 1 capital, 1 number, 1 special): ");
                    String pass = input.nextLine().trim();

                    System.out.print("Enter Cell Number with international code (e.g. +27831234567): ");
                    String cell = input.nextLine().trim();

                    userAccount = new Login(user, pass, fName, lName, cell);
                    System.out.println("\n" + userAccount.registerUser());
                    break;

                case "2":
                    if (userAccount == null) {
                        System.out.println("No account found. Please register first.");
                    } else {
                        System.out.print("Enter Username: ");
                        String loginUser = input.nextLine().trim();

                        System.out.print("Enter Password: ");
                        String loginPass = input.nextLine().trim();

                        boolean success = userAccount.loginUser(loginUser, loginPass);
                        System.out.println("\n" + userAccount.returnLoginStatus(success));

                        if (success) {
                            runChatMenu(input);
                        }
                    }
                    break;

                case "3":
                    System.out.println("Goodbye!");
                    input.close();
                    return;

                default:
                    System.out.println("Invalid option. Please enter 1, 2, or 3.");
                    break;
            }
        }
    }

    private static void runChatMenu(Scanner input) {
        System.out.println("\nWelcome to QuickChat.");

        System.out.print("How many messages would you like to send? ");
        int numMessages;
        try {
            numMessages = Integer.parseInt(input.nextLine().trim());
        } catch (NumberFormatException e) {
            System.out.println("Invalid number. Returning to main menu.");
            return;
        }

        for (int i = 0; i < numMessages; i++) {
            System.out.println("\n--- Message " + (i + 1) + " of " + numMessages + " ---");

            // Boolean flag controls whether this message slot is complete
            boolean messageDone = false;

            while (!messageDone) {
                System.out.println("\n1) Send Messages");
                System.out.println("2) Show recently sent messages");
                System.out.println("3) Quit");
                System.out.print("Your choice: ");
                String menuChoice = input.nextLine().trim();

                switch (menuChoice) {
                    case "1":
                        System.out.print("Enter recipient number (with international code e.g. +27...): ");
                        String recipient = input.nextLine().trim();

                        System.out.print("Enter your message (max 250 characters): ");
                        String messageText = input.nextLine().trim();

                        // Validate message length
                        if (messageText.length() > 250) {
                            int over = messageText.length() - 250;
                            System.out.println("Please enter a message of less than 250 characters.");
                            System.out.println("Message exceeds 250 characters by " + over
                                    + "; please reduce the size.");
                            break; // stay in while loop — re-prompt same message slot
                        }

                        Message msg = new Message(i + 1, recipient, messageText);

                        // Validate recipient cell number
                        String cellCheck = msg.checkRecipientCell();
                        System.out.println(cellCheck);

                        if (!cellCheck.equals("Cell phone number successfully captured.")) {
                            break; // stay in while loop — re-prompt same message slot
                        }

                        System.out.println("Message ID generated: " + msg.getMessageID());
                        System.out.println("Message Hash:         " + msg.getMessageHash());

                        // Pass the shared Scanner — never create a new one inside sentMessage()
                        String result = msg.sentMessage(input);
                        System.out.println(result);

                        System.out.println("\nMessage ID:   " + msg.getMessageID());
                        System.out.println("Message Hash: " + msg.getMessageHash());
                        System.out.println("Recipient:    " + msg.getRecipient());
                        System.out.println("Message:      " + msg.getMessage());

                        messageDone = true; // advance for-loop to next message slot
                        break;

                    case "2":
                        // Show all recently sent messages
                        if (Message.getSentMessages().isEmpty()) {
                            System.out.println("No messages sent yet.");
                        } else {
                            System.out.println("\n--- Recently Sent Messages ---");
                            for (int j = 0; j < Message.getSentMessages().size(); j++) {
                                System.out.println((j + 1) + ". " + Message.getSentMessages().get(j));
                            }
                        }
                        break;

                    case "3":
                        System.out.println("\nTotal messages sent: " + Message.getSentMessages().size());
                        return;

                    default:
                        System.out.println("Invalid option. Please enter 1, 2, or 3.");
                        break;
                }
            }
        }

        System.out.println("\nTotal messages sent: " + Message.getSentMessages().size());
    }
}
