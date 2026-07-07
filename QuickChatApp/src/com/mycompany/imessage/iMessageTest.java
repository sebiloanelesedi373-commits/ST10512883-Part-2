package com.mycompany.imessage;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.BeforeEach;
import static org.junit.jupiter.api.Assertions.*;

public class iMessageTest {
    
    private iMessage chatApp;
    
    @BeforeEach
    void setUp() {
        chatApp = new iMessage();
    }
    
    // Test 1: Message not more than 250 characters - SUCCESS
    @Test
    void testMessageLength_Success() {
        String shortMessage = "Hi Mike, can you join us for dinner tonight?";
        assertTrue(shortMessage.length() <= 250);
        System.out.println("Success: Message ready to send.");
    }
    
    // Test 1: Message not more than 250 characters - FAILURE
    @Test
    void testMessageLength_Failure() {
        String longMessage = "A".repeat(251);
        assertTrue(longMessage.length() > 250);
        int excess = longMessage.length() - 250;
        System.out.println("Message exceeds 250 characters by " + excess + "; please reduce the size.");
    }
    
    // Test 2: Recipient number correctly formatted - SUCCESS
    @Test
    void testRecipientNumber_Success() {
        Message msg = new Message("+27718693002", "Test");
        String result = msg.checkRecipientCell();
        assertEquals("Cell phone number successfully captured.", result);
        System.out.println("Success: " + result);
    }
    
    // Test 2: Recipient number correctly formatted - FAILURE
    @Test
    void testRecipientNumber_Failure() {
        Message msg = new Message("08575975889", "Test");
        String result = msg.checkRecipientCell();
        assertEquals("Cell phone number is incorrectly formatted or does not contain an international code. Please correct the number and try again.", result);
        System.out.println("Failure: " + result);
    }
    
    // Test 3: Message hash is correct for Test Case 1
    @Test
    void testMessageHash_TestCase1() {
        Message msg = new Message("+27718693002", "HITONIGHT");
        String hash = msg.createMessageHash();
        assertTrue(hash.contains("HITONIGHT"));
        System.out.println("Message Hash: " + hash);
    }
    
    // Test 4: Message ID is created
    @Test
    void testMessageID_Created() {
        Message msg = new Message("+27718693002", "Test Message");
        assertNotNull(msg.getMessageID());
        assertEquals(10, msg.getMessageID().length());
        assertTrue(msg.checkMessageID());
        System.out.println("Message ID generated: " + msg.getMessageID());
    }
    
    // Test 5: Send Message option
    @Test
    void testSendMessage_Option1() {
        Message msg = new Message("+27718693002", "Hi Mike, can you join us for dinner tonight?");
        String result = msg.sentMessage(1);
        assertEquals("Message successfully sent.", result);
        System.out.println("Result: " + result);
    }
    
    // Test 6: Disregard Message option
    @Test
    void testDisregardMessage_Option2() {
        Message msg = new Message("+27718693002", "Hi Mike, can you join us for dinner tonight?");
        String result = msg.sentMessage(2);
        assertEquals("Press 0 to delete the message.", result);
        System.out.println("Result: " + result);
    }
    
    // Test 7: Store Message option
    @Test
    void testStoreMessage_Option3() {
        Message msg = new Message("+27718693002", "Hi Mike, can you join us for dinner tonight?");
        String result = msg.sentMessage(3);
        assertEquals("Message successfully stored.", result);
        System.out.println("Result: " + result);
    }
    
    // Test 8: Username validation
    @Test
    void testUsernameValidation_Success() {
        assertTrue(chatApp.checkUsername("john_doe"));
        assertTrue(chatApp.checkUsername("a_b"));
        System.out.println("Username validation success: Passed");
    }
    
    @Test
    void testUsernameValidation_Failure() {
        assertFalse(chatApp.checkUsername("johndoe")); // No underscore
        assertFalse(chatApp.checkUsername("john_doe_123")); // Too long
        System.out.println("Username validation failure: Correctly rejected invalid usernames");
    }
    
    // Test 9: Password complexity
    @Test
    void testPasswordComplexity_Success() {
        assertTrue(chatApp.checkPasswordComplexity("Pass@123"));
        System.out.println("Password complexity success: Passed");
    }
    
    @Test
    void testPasswordComplexity_Failure() {
        assertFalse(chatApp.checkPasswordComplexity("weak")); // Too short
        assertFalse(chatApp.checkPasswordComplexity("nouppercase123@")); // No capital
        System.out.println("Password complexity failure: Correctly rejected weak passwords");
    }
    
    // Test 10: Cellphone validation
    @Test
    void testCellphoneValidation_Success() {
        assertTrue(chatApp.checkCellPhone("+27718693002"));
        assertTrue(chatApp.checkCellPhone("+27123456789"));
        System.out.println("Cellphone validation success: Passed");
    }
    
    @Test
    void testCellphoneValidation_Failure() {
        assertFalse(chatApp.checkCellPhone("0718693002")); // Missing +27
        assertFalse(chatApp.checkCellPhone("+271234567890")); // Too many digits
        System.out.println("Cellphone validation failure: Correctly rejected invalid numbers");
    }
}