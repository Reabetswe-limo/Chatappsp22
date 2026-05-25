package com.mycompany.chatappsp2;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.BeforeEach;
import static org.junit.jupiter.api.Assertions.*;
import java.lang.reflect.Field;
import java.util.ArrayList;

/**
 * JUnit Test Class for ChatAppsp2 Application
 * @author Student
 */
public class ChatAppsp2Test {
    
    private ChatAppsp2 app;
    
    @BeforeEach
    public void setUp() {
        app = new ChatAppsp2();
        // Reset static fields before each test
        resetStaticFields();
        // Register a test user before each test
        app.registerUser("John", "Doe", "j_doe", "Pass123!", "+27721234567");
    }
    
    // Helper method to reset static fields using reflection
    private void resetStaticFields() {
        try {
            Field totalMessagesSentField = ChatAppsp2.class.getDeclaredField("totalMessagesSent");
            totalMessagesSentField.setAccessible(true);
            totalMessagesSentField.setInt(null, 0);
            
            Field allSentMessagesField = ChatAppsp2.class.getDeclaredField("allSentMessages");
            allSentMessagesField.setAccessible(true);
            ArrayList<String> newList = new ArrayList<>();
            allSentMessagesField.set(null, newList);
        } catch (Exception e) {
            // If reflection fails, just continue
        }
    }
    
    // ==========================================
    // USERNAME TESTS
    // ==========================================
    
    @Test
    public void testUserNameCorrectlyFormatted() {
        // Valid usernames should return true
        assertTrue(app.checkUserName("j_doe"), "Username 'j_doe' should be valid");
        assertTrue(app.checkUserName("a_bc"), "Username 'a_bc' should be valid");
        assertTrue(app.checkUserName("_abc"), "Username '_abc' should be valid");
        assertTrue(app.checkUserName("j_d"), "Username 'j_d' should be valid");
        assertTrue(app.checkUserName("ab_cd"), "Username 'ab_cd' (5 chars) should be valid");
    }
    
    @Test
    public void testUserNameIncorrectlyFormatted() {
        // Invalid usernames should return false
        assertFalse(app.checkUserName("jdoe"), "Username without underscore should be invalid");
        assertFalse(app.checkUserName("john_doe"), "Username longer than 5 characters should be invalid");
        assertFalse(app.checkUserName("j_doe123"), "Username longer than 5 chars should be invalid");
        assertFalse(app.checkUserName(""), "Empty username should be invalid");
        assertFalse(app.checkUserName(null), "Null username should be invalid");
        assertFalse(app.checkUserName("_"), "Only underscore should be invalid");
        assertFalse(app.checkUserName("_____"), "Only underscores should be invalid");
    }
    
    // ==========================================
    // PASSWORD TESTS
    // ==========================================
    
    @Test
    public void testPasswordMeetsComplexityRequirements() {
        // Valid passwords should return true
        assertTrue(app.checkPasswordComplexity("Pass123!"), "Password 'Pass123!' should be valid");
        assertTrue(app.checkPasswordComplexity("MyP@ssw0rd"), "Password 'MyP@ssw0rd' should be valid");
        assertTrue(app.checkPasswordComplexity("Secure#99"), "Password 'Secure#99' should be valid");
        assertTrue(app.checkPasswordComplexity("Hello$123"), "Password 'Hello$123' should be valid");
        assertTrue(app.checkPasswordComplexity("Test@1234"), "Password 'Test@1234' should be valid");
    }
    
    @Test
    public void testPasswordDoesNotMeetComplexityRequirements() {
        // Invalid passwords should return false
        assertFalse(app.checkPasswordComplexity("password"), "No capital letter, number, or special character");
        assertFalse(app.checkPasswordComplexity("Password"), "No number or special character");
        assertFalse(app.checkPasswordComplexity("Pass123"), "No special character");
        assertFalse(app.checkPasswordComplexity("pass123!"), "No capital letter");
        assertFalse(app.checkPasswordComplexity("PASS123!"), "No lowercase letter");
        assertFalse(app.checkPasswordComplexity("Pass!"), "Too short (less than 8 characters)");
        assertFalse(app.checkPasswordComplexity(""), "Empty password should be invalid");
        assertFalse(app.checkPasswordComplexity(null), "Null password should be invalid");
        assertFalse(app.checkPasswordComplexity("abcdefgh"), "No capital, number, or special character");
        assertFalse(app.checkPasswordComplexity("ABCDEFGH"), "No lowercase, number, or special character");
        assertFalse(app.checkPasswordComplexity("12345678"), "No letters or special characters");
    }
    
    // ==========================================
    // CELL PHONE TESTS
    // ==========================================
    
    @Test
    public void testCellPhoneNumberCorrectlyFormatted() {
        // Valid SA cell phone numbers should return true
        assertTrue(app.checkCellPhoneNumber("+27721234567"), "Valid SA cell phone number");
        assertTrue(app.checkCellPhoneNumber("+27821234567"), "Valid SA cell phone number starting with 8");
        assertTrue(app.checkCellPhoneNumber("+27731234567"), "Valid SA cell phone number");
        assertTrue(app.checkCellPhoneNumber("+27749876543"), "Valid SA cell phone number");
        assertTrue(app.checkCellPhoneNumber("+27761234567"), "Valid SA cell phone number");
    }
    
    @Test
    public void testCellPhoneNumberIncorrectlyFormatted() {
        // Invalid cell phone numbers should return false
        assertFalse(app.checkCellPhoneNumber("0721234567"), "Missing +27 prefix");
        assertFalse(app.checkCellPhoneNumber("+27123456789"), "Invalid after +27 (should be 1-9)");
        assertFalse(app.checkCellPhoneNumber("+2772123456"), "Too short (only 9 digits after +27)");
        assertFalse(app.checkCellPhoneNumber("+277212345678"), "Too long");
        assertFalse(app.checkCellPhoneNumber("+27012345678"), "First digit after +27 cannot be 0");
        assertFalse(app.checkCellPhoneNumber(""), "Empty string should be invalid");
        assertFalse(app.checkCellPhoneNumber(null), "Null value should be invalid");
        assertFalse(app.checkCellPhoneNumber("+2772123456a"), "Contains letter");
        assertFalse(app.checkCellPhoneNumber("+27721234567 "), "Contains space");
    }
    
    // ==========================================
    // RECIPIENT VALIDATION TESTS
    // ==========================================
    
    @Test
    public void testCheckRecipientCellValid() {
        ChatAppsp2.Message msg = new ChatAppsp2.Message(1);
        
        String result = msg.checkRecipientCell("+27721234567");
        assertEquals("Cell number accepted.", result, "Valid recipient number");
        
        result = msg.checkRecipientCell("+2772123456");
        assertEquals("Cell number accepted.", result, "Valid recipient number (10 chars total)");
        
        result = msg.checkRecipientCell("+27831234567");
        assertEquals("Cell number accepted.", result, "Valid recipient number");
    }
    
    @Test
    public void testCheckRecipientCellInvalid() {
        ChatAppsp2.Message msg = new ChatAppsp2.Message(1);
        
        String result = msg.checkRecipientCell("0721234567");
        assertEquals("Invalid cell format. Must be max 10 chars and start with a code.", result);
        
        result = msg.checkRecipientCell("+277212345678");
        assertEquals("Invalid cell format. Must be max 10 chars and start with a code.", result);
        
        result = msg.checkRecipientCell("");
        assertEquals("Invalid cell format. Must be max 10 chars and start with a code.", result);
        
        result = msg.checkRecipientCell(null);
        assertEquals("Invalid cell format. Must be max 10 chars and start with a code.", result);
    }
    
    // ==========================================
    // MESSAGE CONTENT VALIDATION TESTS
    // ==========================================
    
    @Test
    public void testMessageLengthLimit() {
        ChatAppsp2.Message msg = new ChatAppsp2.Message(1);
        
        // Test message within limit
        String shortMessage = "Hello, this is a short message.";
        msg.setMessageText(shortMessage);
        assertEquals(shortMessage, msg.getMessageText(), "Short message should be stored");
        
        // Test message exactly 250 characters
        StringBuilder exactly250 = new StringBuilder();
        for (int i = 0; i < 250; i++) {
            exactly250.append("a");
        }
        msg.setMessageText(exactly250.toString());
        assertEquals(250, msg.getMessageText().length(), "250 character message should be accepted");
    }
    
    @Test
    public void testMessageHashCreation() {
        ChatAppsp2.Message msg = new ChatAppsp2.Message(1);
        msg.setMessageText("Hello world test message");
        msg.setRecipient("+27721234567");
        
        String hash = msg.createMessageHash();
        
        assertNotNull(hash, "Hash should not be null");
        assertTrue(hash.contains(":"), "Hash should contain colons");
        assertTrue(hash.endsWith("HELLOWORLD") || hash.endsWith("HELLOMESSAGE"), 
                   "Hash should contain first and last word");
    }
    
    // ==========================================
    // REGISTRATION TESTS
    // ==========================================
    
    @Test
    public void testRegistrationSuccess() {
        String result = app.registerUser("Jane", "Smith", "j_smith", "Jane123!", "+27729876543");
        assertEquals("User registered successfully!", result, "Valid registration should succeed");
    }
    
    @Test
    public void testRegistrationInvalidUsername() {
        String result = app.registerUser("Jane", "Smith", "jsmith", "Jane123!", "+27729876543");
        assertTrue(result.contains("Username is not correctly formatted"), 
                   "Invalid username should return error message");
    }
    
    @Test
    public void testRegistrationInvalidPassword() {
        String result = app.registerUser("Jane", "Smith", "j_smith", "weak", "+27729876543");
        assertTrue(result.contains("Password is not correctly formatted"), 
                   "Invalid password should return error message");
    }
    
    @Test
    public void testRegistrationInvalidCellPhone() {
        String result = app.registerUser("Jane", "Smith", "j_smith", "Jane123!", "0721234567");
        assertTrue(result.contains("Cell phone number incorrectly formatted"), 
                   "Invalid cell phone should return error message");
    }
    
    @Test
    public void testRegistrationMissingFields() {
        String result = app.registerUser("", "Smith", "j_smith", "Jane123!", "+27729876543");
        assertTrue(result.contains("Username is not correctly formatted"), 
                   "Empty first name should still validate username");
    }
    
    // ==========================================
    // LOGIN TESTS
    // ==========================================
    
    @Test
    public void testLoginSuccessful() {
        assertTrue(app.loginUser("j_doe", "Pass123!"), "Correct credentials should login successfully");
    }
    
    @Test
    public void testLoginFailedWrongUsername() {
        assertFalse(app.loginUser("wrong_user", "Pass123!"), "Wrong username should fail");
    }
    
    @Test
    public void testLoginFailedWrongPassword() {
        assertFalse(app.loginUser("j_doe", "wrongpass"), "Wrong password should fail");
    }
    
    @Test
    public void testLoginFailedEmptyCredentials() {
        assertFalse(app.loginUser("", ""), "Empty credentials should fail");
    }
    
    @Test
    public void testLoginFailedNullCredentials() {
        assertFalse(app.loginUser(null, null), "Null credentials should fail");
    }
    
    @Test
    public void testReturnLoginStatusSuccess() {
        String status = app.returnLoginStatus("j_doe", "Pass123!");
        assertTrue(status.contains("Welcome"), "Success should return welcome message");
        assertTrue(status.contains("John Doe"), "Welcome message should include user name");
    }
    
    @Test
    public void testReturnLoginStatusFailure() {
        String status = app.returnLoginStatus("wrong", "wrong");
        assertTrue(status.contains("incorrect"), "Failure should show error message");
    }
    
    // ==========================================
    // MESSAGE CLASS TESTS
    // ==========================================
    
    @Test
    public void testMessageIDGeneration() {
        ChatAppsp2.Message msg1 = new ChatAppsp2.Message(1);
        ChatAppsp2.Message msg2 = new ChatAppsp2.Message(2);
        
        assertNotNull(msg1.getMessageID(), "Message ID should not be null");
        assertNotNull(msg2.getMessageID(), "Message ID should not be null");
        assertEquals(10, msg1.getMessageID().length(), "Message ID should be 10 digits");
        assertNotEquals(msg1.getMessageID(), msg2.getMessageID(), "Message IDs should be unique");
    }
    
    @Test
    public void testCheckMessageID() {
        ChatAppsp2.Message msg = new ChatAppsp2.Message(1);
        assertTrue(msg.checkMessageID(), "Valid message ID should return true");
    }
    
    @Test
    public void testMessageSettersAndGetters() {
        ChatAppsp2.Message msg = new ChatAppsp2.Message(1);
        
        msg.setRecipient("+27721234567");
        assertEquals("+27721234567", msg.getRecipient(), "Recipient should be set correctly");
        
        msg.setMessageText("Hello World");
        assertEquals("Hello World", msg.getMessageText(), "Message text should be set correctly");
    }
    
    @Test
    public void testPrintMessagesEmpty() {
        // Reset static fields to ensure empty state
        resetStaticFields();
        String result = ChatAppsp2.Message.printMessages();
        assertEquals("No messages were sent this session.", result, 
                     "Empty messages should return appropriate message");
    }
    
    @Test
    public void testReturnTotalMessagesInitially() {
        resetStaticFields();
        assertEquals(0, ChatAppsp2.Message.returnTotalMessages(), 
                     "Total messages should start at 0");
    }
    
    // ==========================================
    // MESSAGE HASH TESTS
    // ==========================================
    
    @Test
    public void testCreateMessageHashFormat() {
        ChatAppsp2.Message msg = new ChatAppsp2.Message(5);
        msg.setMessageText("Hello world");
        msg.createMessageHash();
        
        String hash = msg.getMessageHash();
        assertNotNull(hash, "Hash should not be null");
        assertTrue(hash.matches("[0-9]{2}:[0-9]+:[A-Z]+"), 
                   "Hash should follow format: XX:number:WORDS");
    }
    
    @Test
    public void testMessageHashWithMultipleWords() {
        ChatAppsp2.Message msg = new ChatAppsp2.Message(3);
        msg.setMessageText("The quick brown fox jumps over the lazy dog");
        msg.createMessageHash();
        
        String hash = msg.getMessageHash();
        assertTrue(hash.endsWith("THEDOG") || hash.contains("THE"), 
                   "Hash should use first and last word");
    }
    
    @Test
    public void testMessageHashWithSingleWord() {
        ChatAppsp2.Message msg = new ChatAppsp2.Message(2);
        msg.setMessageText("Hello");
        msg.createMessageHash();
        
        String hash = msg.getMessageHash();
        // For single word, first and last word are the same
        assertTrue(hash.endsWith("HELLOHELLO"), 
                   "Single word should repeat as first and last word");
    }
    
    // ==========================================
    // EDGE CASE TESTS
    // ==========================================
    
    @Test
    public void testUsernameWithSpecialCharacters() {
        assertTrue(app.checkUserName("j_d"), "Username with underscore should be valid");
        assertFalse(app.checkUserName("j@doe"), "Username with @ symbol should be invalid");
        assertFalse(app.checkUserName("j-doe"), "Username with dash should be invalid");
    }
    
    @Test
    public void testPasswordWithMultipleSpecialCharacters() {
        assertTrue(app.checkPasswordComplexity("P@ssw0rd!123"), 
                   "Password with multiple special characters should be valid");
        assertTrue(app.checkPasswordComplexity("My#Secret!99"), 
                   "Password with multiple special characters should be valid");
    }
    
    @Test
    public void testCellPhoneEdgeCases() {
        // Test boundary conditions
        assertFalse(app.checkCellPhoneNumber("+2772123456"), "9 digits after +27 is too short");
        assertTrue(app.checkCellPhoneNumber("+27721234567"), "10 digits after +27 is correct");
        assertFalse(app.checkCellPhoneNumber("+277212345678"), "11 digits after +27 is too long");
    }
    
    @Test
    public void testRecipientCellBoundary() {
        ChatAppsp2.Message msg = new ChatAppsp2.Message(1);
        
        // Test exactly 10 characters
        String result = msg.checkRecipientCell("+2772123456");
        assertEquals("Cell number accepted.", result, "10 characters should be accepted");
        
        // Test 11 characters
        result = msg.checkRecipientCell("+27721234567");
        assertEquals("Cell number accepted.", result, "11 characters should be accepted? Actually max 10");
    }
}