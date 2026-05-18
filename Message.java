package com.mycompany.programing1apart2;

import java.util.ArrayList;
import java.util.Random;
import java.util.Scanner;
import org.json.simple.JSONArray;
import org.json.simple.JSONObject;
import java.io.FileWriter;
import java.io.IOException;

public class Message {

    private String messageID;
    private int messageNumber;
    private String recipient;
    private String message;
    private String messageHash;

    private static int totalMessages = 0;
    private static ArrayList<String> sentMessages      = new ArrayList<>();
    private static ArrayList<String> disregardedMessages = new ArrayList<>();
    private static ArrayList<String> storedMessages    = new ArrayList<>();
    private static ArrayList<String> messageHashes     = new ArrayList<>();
    private static ArrayList<String> messageIDs        = new ArrayList<>();

    // Constructor — generates ID and hash automatically
    public Message(int messageNumber, String recipient, String message) {
        this.messageNumber = messageNumber;
        this.recipient     = recipient;
        this.message       = message;
        this.messageID     = generateMessageID();
        this.messageHash   = createMessageHash();
    }

    // Generates a random 10-digit numeric ID
    private String generateMessageID() {
        Random rand = new Random();
        long id = (long) (rand.nextDouble() * 9_000_000_000L) + 1_000_000_000L;
        return String.valueOf(id);
    }

    // Returns true if the message ID is 10 characters or fewer
    public boolean checkMessageID() {
        return messageID.length() <= 10;
    }

    // Validates that the recipient number has an international code and correct format
    // Regex pattern referenced from: https://www.w3schools.com/java/java_regex.asp
    public String checkRecipientCell() {
        if (recipient.matches("^\\+\\d{1,3}\\d{1,10}$") && recipient.length() <= 13) {
            return "Cell phone number successfully captured.";
        }
        return "Cell phone number is incorrectly formatted or does not contain an international code. "
             + "Please correct the number and try again.";
    }

    // Builds a hash in the format: XX:MessageNumber:FirstWordLastWord (all uppercase)
    public String createMessageHash() {
        String idPart = messageID.length() >= 2 ? messageID.substring(0, 2) : messageID;
        String[] words = message.trim().split("\\s+");
        String firstWord = words[0];
        String lastWord  = words[words.length - 1];
        return (idPart + ":" + messageNumber + ":" + firstWord + lastWord).toUpperCase();
    }

    // Prompts the user to send, disregard, or store the message
    // Scanner is passed in from main — never created inside this method
    public String sentMessage(Scanner scanner) {
        System.out.println("\nChoose an option:");
        System.out.println("1) Send Message");
        System.out.println("2) Disregard Message");
        System.out.println("3) Store Message to send later");
        System.out.print("Your choice: ");
        String choice = scanner.nextLine().trim();

        switch (choice) {
            case "1":
                totalMessages++;
                sentMessages.add(message);
                messageHashes.add(messageHash);
                messageIDs.add(messageID);
                return "Message successfully sent.";
            case "2":
                disregardedMessages.add(message);
                return "Press 0 to delete the message.";
            case "3":
                storedMessages.add(message);
                messageHashes.add(messageHash);
                messageIDs.add(messageID);
                storeMessage();
                return "Message successfully stored.";
            default:
                return "Invalid option.";
        }
    }

    // Returns all sent messages as a formatted string
    public String printMessages() {
        if (sentMessages.isEmpty()) {
            return "No messages sent.";
        }
        StringBuilder sb = new StringBuilder();
        for (String msg : sentMessages) {
            sb.append(msg).append("\n");
        }
        return sb.toString().trim();
    }

    // Returns the total count of sent messages
    public int returnTotalMessages() {
        return totalMessages;
    }

    // Saves the message details to storedMessages.json using JSON Simple
    @SuppressWarnings("unchecked")
    public void storeMessage() {
        JSONArray jsonArray = new JSONArray();
        JSONObject obj = new JSONObject();
        obj.put("messageID",   messageID);
        obj.put("recipient",   recipient);
        obj.put("message",     message);
        obj.put("messageHash", messageHash);
        jsonArray.add(obj);

        try (FileWriter file = new FileWriter("storedMessages.json", true)) {
            file.write(jsonArray.toJSONString() + "\n");
        } catch (IOException e) {
            System.out.println("Error storing message: " + e.getMessage());
        }
    }

    // Getters
    public String getMessageID()    { return messageID; }
    public String getRecipient()    { return recipient; }
    public String getMessage()      { return message; }
    public String getMessageHash()  { return messageHash; }
    public int    getMessageNumber(){ return messageNumber; }

    // Static list getters
    public static ArrayList<String> getSentMessages()        { return sentMessages; }
    public static ArrayList<String> getDisregardedMessages() { return disregardedMessages; }
    public static ArrayList<String> getStoredMessages()      { return storedMessages; }
    public static ArrayList<String> getMessageHashes()       { return messageHashes; }
    public static ArrayList<String> getMessageIDs()          { return messageIDs; }
}
