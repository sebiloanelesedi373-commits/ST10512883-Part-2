package quickchatapp;

import java.util.Scanner;
import java.util.regex.Pattern;
import java.util.Random;
import java.util.ArrayList;
import java.util.List;

// ==================== MESSAGE CLASS ====================
class Message {
    private final String messageID;
    private final String messageHash;
    private final String recipientNumber;
    private final String messageContent;
    private static int totalMessagesSent = 0;
    
    // Constructor
    public Message(String recipientNumber, String messageContent) {
        this.recipientNumber = recipientNumber;
        this.messageContent = messageContent;
        this.messageID = generateMessageID();
        this.messageHash = createMessageHash();
    }
    
    // Method 1: Check Message ID (not more than 10 characters)
    public boolean checkMessageID() {
        return messageID != null && messageID.length() <= 10;
    }
    
    // Method 2: Check Recipient Cell Number
    public String checkRecipientCell() {
        Pattern pattern = Pattern.compile("^\\+27[0-9]{9}$");
        if (pattern.matcher(recipientNumber).matches()) {
            return "Cell phone number successfully captured.";
        } else {
            return "Cell phone number is incorrectly formatted or does not contain an international code. Please correct the number and try again.";
        }
    }
    
    // Method 3: Create Message Hash( java's bulit-in methode that coverts string into integer)
    public String createMessageHash() {
        int hash = messageContent.hashCode();
        return String.format("%02X", Math.abs(hash) % 256) + ":0:" + 
               (messageContent.length() > 10 ? messageContent.substring(0, 10) : messageContent);
    }
    
    // Helper: Generate random 10-digit Message ID
    private String generateMessageID() {
        Random rand = new Random();
        return String.format("%010d", Math.abs(rand.nextLong() % 10000000000L));
    }
    
    // Method 4: Send/Store/Disregard Message
    public String sentMessage(int choice) {
        switch(choice) {
            case 1:
                totalMessagesSent++;
                return "Message successfully sent.";
            case 2:
                return "Press 0 to delete the message.";
            case 3:
                return "Message successfully stored.";
            default:
                return "Invalid option.";
        }
    }
    
    // Method 5: Print Message Details
    public String printMessage() {
        return "Message ID: " + messageID + 
               ", Message Hash: " + messageHash + 
               ", Recipient: " + recipientNumber + 
               ", Message: " + messageContent;
    }
    
    // Method 6: Return Total Messages Sent
    public static int returnTotalMessages() {
        return totalMessagesSent;
    }
    
    // Getters
    public String getMessageID() { return messageID; }
    public String getMessageHash() { return messageHash; }
    public String getRecipientNumber() { return recipientNumber; }
    public String getMessageContent() { return messageContent; }
}

// ==================== IMESSAGE CLASS ====================
public class iMessage {
    private String firstName;
    private String lastName;
    private String cellphone;
    private String username;
    private String password;
    private boolean isLoggedIn;
    private List<Message> sentMessages;
    private int maxMessages;

    // Constructor
    public iMessage() {
        this.firstName = "";
        this.lastName = "";
        this.cellphone = "";
        this.username = "";
        this.password = "";
        this.isLoggedIn = false;
        this.sentMessages = new ArrayList<>();
        this.maxMessages = 0;
    }

    // Username validation
    public Boolean checkUsername(String username) {
        return username.contains("_") && username.length() <= 5;
    }

    // Password validation
    public Boolean checkPasswordComplexity(String password) {
        boolean hasMinLength = password.length() >= 8;
        boolean hasCapital = Pattern.compile("[A-Z]").matcher(password).find();
        boolean hasNumber = Pattern.compile("[0-9]").matcher(password).find();
        boolean hasSpecial = Pattern.compile("[!@#$%^&*(),.?\":{}|<>]").matcher(password).find();
        
        return hasMinLength && hasCapital && hasNumber && hasSpecial;
    }

    // Cellphone validation
    public Boolean checkCellPhone(String cellphone) {
        Pattern pattern = Pattern.compile("^\\+27[0-9]{1,10}$");
        return pattern.matcher(cellphone).matches();
    }

    // Register user
    public String registerUser(String firstName, String lastName, String cellphone, 
                               String username, String password) {
        if (!checkUsername(username)) {
            return "Username must contain an underscore and be no more than 5 characters.";
        }
        if (!checkPasswordComplexity(password)) {
            return "Password must contain at least 8 characters, a capital letter, a number, and a special character.";
        }
        if (!checkCellPhone(cellphone)) {
            return "Cellphone number must contain the international country code (+27) followed by the number which is no more than 10 digits long.";
        }

        this.firstName = firstName;
        this.lastName = lastName;
        this.cellphone = cellphone;
        this.username = username;
        this.password = password;
        return "Registration successful! You can now login.";
    }

    // Login user
    public Boolean loginUser(String username, String password) {
        if (this.username != null && this.username.equals(username) && this.password.equals(password)) {
            this.isLoggedIn = true;
            return true;
        }
        return false;
    }

    // Return login status message
    public String returnLoginStatus() {
        if (isLoggedIn) {
            return "Welcome " + firstName + " " + lastName + " it is great to see you again.";
        } else {
            return "Username or password incorrect, please try again.";
        }
    }
    
    // Check if user is registered
    public boolean isRegistered() {
        return username != null && !username.isEmpty();
    }
    
    // Check if user is logged in
    public boolean isLoggedIn() {
        return isLoggedIn;
    }
    
    // Set max messages
    public void setMaxMessages(int max) {
        this.maxMessages = max;
    }
    
    // Send a new message
    public String sendNewMessage(String recipient, String content, int actionChoice) {
        // Check message length (max 250 characters)
        if (content.length() > 250) {
            int excess = content.length() - 250;
            return "Message exceeds 250 characters by " + excess + "; please reduce the size.";
        }
        
        // Create message object
        Message msg = new Message(recipient, content);
        
        // Check recipient cell format
        String cellCheck = msg.checkRecipientCell();
        if (!cellCheck.equals("Cell phone number successfully captured.")) {
            return cellCheck;
        }
        
        // Check message ID
        if (!msg.checkMessageID()) {
            return "Message ID generation failed.";
        }
        
        // Process the message based on user choice
        String result = msg.sentMessage(actionChoice);
        
        // Store if sent or stored
        if (actionChoice == 1 || actionChoice == 3) {
            sentMessages.add(msg);
        }
        
        return result + "\n" + msg.printMessage();
    }
    
    // Show recent messages
    public String showRecentMessages() {
        if (sentMessages.isEmpty()) {
            return "No messages sent yet.";
        }
        
        StringBuilder allMessages = new StringBuilder("Recent Messages:\n");
        for (int i = 0; i < sentMessages.size(); i++) {
            allMessages.append((i+1) + ". " + sentMessages.get(i).printMessage() + "\n");
        }
        return allMessages.toString();
    }
    
    // Get total messages sent
    public int getTotalMessagesSent() {
        return Message.returnTotalMessages();
    }

    // ==================== MAIN METHOD ====================
    public static void main(String[] args) {
        try (Scanner scanner = new Scanner(System.in)) {
            iMessage loginSystem = new iMessage();
            int choice;
            
            System.out.println("==============================");
            System.out.println("   WELCOME TO QUICKCHAT       ");
            System.out.println("==============================");
            
            // ========== REGISTRATION PHASE ==========
            System.out.println("\n--- REGISTRATION ---");
            System.out.print("Enter first name: ");
            String firstName = scanner.nextLine();
            
            System.out.print("Enter last name: ");
            String lastName = scanner.nextLine();
            
            System.out.print("Enter cellphone (+27 followed by max 10 digits): ");
            String cellphone = scanner.nextLine();
            
            System.out.print("Enter username (contains '_', max 5 chars): ");
            String username = scanner.nextLine();
            
            System.out.print("Enter password (min 8 chars, 1 capital, 1 number, 1 special): ");
            String password = scanner.nextLine();
            
            System.out.println("\n---------------------------------");
            String regMessage = loginSystem.registerUser(firstName, lastName, cellphone, username, password);
            System.out.println(regMessage);
            System.out.println("=================================");
            
            // ========== LOGIN PHASE ==========
            if (regMessage.startsWith("Registration successful")) {
                System.out.println("\n--- LOGIN ---");
                System.out.print("Enter username: ");
                String loginUsername = scanner.nextLine();
                
                System.out.print("Enter password: ");
                String loginPassword = scanner.nextLine();
                
                System.out.println("\n---------------------------------");
                boolean loginSuccess = loginSystem.loginUser(loginUsername, loginPassword);
                System.out.println(loginSystem.returnLoginStatus());
                System.out.println("=================================");
                
                if (loginSuccess) {
                    System.out.println("\n✓ You are now logged in to QuickChat!");
                    
                    // Ask how many messages
                    System.out.print("\nHow many messages do you wish to send? ");
                    while (!scanner.hasNextInt()) {
                        System.out.print("Please enter a valid number: ");
                        scanner.next();
                    }
                    int numMessages = scanner.nextInt();
                    scanner.nextLine();
                    loginSystem.setMaxMessages(numMessages);
                    
                    // ========== MESSAGING MENU ==========
                    do {
                        System.out.println("\n--- QUICKCHAT MENU ---");
                        System.out.println("1. Send Messages");
                        System.out.println("2. Show recently sent messages");
                        System.out.println("3. Quit");
                        System.out.print("Enter your choice (1, 2, or 3): ");
                        
                        while (!scanner.hasNextInt()) {
                            System.out.print("Invalid input. Please enter 1, 2, or 3: ");
                            scanner.next();
                        }
                        choice = scanner.nextInt();
                        scanner.nextLine();
                        
                        switch(choice) {
                            case 1:
                                // Send messages loop
                                for (int i = 0; i < numMessages; i++) {
                                    System.out.println("\n=================================");
                                    System.out.println("     MESSAGE " + (i+1) + " of " + numMessages);
                                    System.out.println("=================================");
                                    
                                    System.out.print("Enter recipient number (+27 format, e.g., +27718693002): ");
                                    String recipient = scanner.nextLine();
                                    
                                    System.out.print("Enter your message (max 250 characters): ");
                                    String message = scanner.nextLine();
                                    
                                    System.out.println("\n--- OPTIONS ---");
                                    System.out.println("1. Send Message");
                                    System.out.println("2. Disregard Message (Press 0 to delete)");
                                    System.out.println("3. Store Message to send later");
                                    System.out.print("Choose option (1-3): ");
                                    
                                    int msgChoice;
                                    while (true) {
                                        while (!scanner.hasNextInt()) {
                                            System.out.print("Please enter 1, 2, or 3: ");
                                            scanner.next();
                                        }
                                        msgChoice = scanner.nextInt();
                                        scanner.nextLine();
                                        if (msgChoice >= 1 && msgChoice <= 3) break;
                                        System.out.print("Invalid. Please enter 1, 2, or 3: ");
                                    }
                                    
                                    String result = loginSystem.sendNewMessage(recipient, message, msgChoice);
                                    System.out.println("\n" + result);
                                    System.out.println("=================================");
                                }
                                
                                // Display total messages sent
                                System.out.println("\n=================================");
                                System.out.println("   TOTAL MESSAGES SENT: " + loginSystem.getTotalMessagesSent());
                                System.out.println("=================================");
                                System.out.print("\nPress Enter to continue...");
                                scanner.nextLine();
                                break;
                                
                            case 2:
                                System.out.println("\n=================================");
                                System.out.println(loginSystem.showRecentMessages());
                                System.out.println("=================================");
                                System.out.print("\nPress Enter to continue...");
                                scanner.nextLine();
                                break;
                                
                            case 3:
                                System.out.println("\n=================================");
                                System.out.println("Thank you for using QuickChat!");
                                System.out.println("Goodbye!");
                                System.out.println("=================================");
                                break;
                                
                            default:
                                System.out.println("\nInvalid choice. Please enter 1, 2, or 3.");
                        }
                    } while (choice != 3);
                    
                } else {
                    System.out.println("Login failed. Please restart the application.");
                }
            } else {
                System.out.println("Registration failed. Please restart the application.");
            }
        }
    }
}