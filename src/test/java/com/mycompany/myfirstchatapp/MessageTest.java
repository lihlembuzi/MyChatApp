/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/UnitTests/JUnit5TestClass.java to edit this template
 */
package com.mycompany.myfirstchatapp;

import org.json.JSONArray;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.AfterAll;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

/**
 *
 * @author nlihl
 */
public class MessageTest {
  

    Message instance = new Message();

    // ===== TEST DATA 1: From your image =====
    @Test
    public void testTask1_MessageHash_AndSend() {
        String messageId = "0012345678"; // fixed ID so hash matches rubric
        String recipient = "+27718693002";
        String message = "Hi Mike, can you join us for dinner tonight?";

        // Test hash generation
        String hash = instance.createMsgHash(messageId, recipient, message);
        assertEquals("00:+27718693002:HITONIGHT", hash);

        // Test Send option - message under 250 chars
        String sendResult = instance.SentMessage(message, messageId, hash, recipient);
        assertEquals("Message ready to send.", sendResult);
    }

    // ===== TEST DATA 2: From your image =====
    @Test
    public void testTask2_InvalidRecipient_AndDiscard() {
        String messageId = "1112345678";
        String recipient = "08575675889"; // invalid - missing +27
        String message = "Hi Keegan, did you receive the payment?";

        // Test recipient format failure
        String recipientResult = instance.checkRecipientCell(recipient);
        assertEquals("Cell phone number is incorrectly formatted or does not contain an international code. Please correct the number and try again.", recipientResult);

        // Test Discard option - SentMessage should still work but we test length
        String hash = instance.createMsgHash(messageId, recipient, message);
        String sendResult = instance.SentMessage(message, messageId, hash, recipient);
        assertEquals("Message ready to send.", sendResult);
    }

    // ===== Message Length Tests - Rubric Requirement =====
    @Test
    public void testMessageLength_Success() {
        String result = instance.SentMessage("Hello", "1234567890", "12:+27123456789:HELLO", "+27123456789");
        assertEquals("Message ready to send.", result);
    }

    @Test
    public void testMessageLength_Failure() {
        String longMsg = "A".repeat(255); // 255 chars = 5 over limit
        String result = instance.SentMessage(longMsg, "1234567890", "12:+27123456789:AAAAA", "+27123456789");
        assertEquals("Message exceeds 250 characters by 5; please reduce the size.", result);
    }

    // ===== Recipient Format Tests - Rubric Requirement =====
    @Test
    public void testRecipientCell_Success() {
        String result = instance.checkRecipientCell("+27123456789");
        assertEquals("Cell phone number successfully captured.", result);
    }

    @Test
    public void testRecipientCell_Failure() {
        String result = instance.checkRecipientCell("0812345678"); // missing +27
        assertEquals("Cell phone number is incorrectly formatted or does not contain an international code. Please correct the number and try again.", result);
    }

    // ===== Message Hash Test - Rubric Example =====
    @Test
    public void testCreateMsgHash_RubricExample() {
        String result = instance.createMsgHash("0012345678", "+27123456789", "Hi tonight");
        assertEquals("00:+27123456789:HITONIGHT", result);
    }

    // ===== Message ID Test =====
    @Test
    public void testCreateMessageId_Length() {
        String result = instance.createMessageId();
        assertEquals(10, result.length());
        assertTrue(result.matches("\\d{10}")); // only digits
    }

    // ===== Total Messages Counter Test =====
    @Test
    public void testReturnTotalMessage() {
        Message testInstance = new Message(); // fresh instance
        int result1 = testInstance.returnTotalMessage(); // 1
        int result2 = testInstance.returnTotalMessage(); // 2
        assertEquals(2, result2);
    }
}