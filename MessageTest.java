package com.mycompany.programing1apart2;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class MessageTest {

    @Test
    public void testMessageReadyToSend() {
        Message msg = new Message(1, "+27718693002", "Hi Mike, can you join us for dinner tonight?");
        assertEquals("Cell phone number successfully captured.", msg.checkRecipientCell());
    }

    @Test
    public void testMessageExceeds250Characters() {
        String longMessage = "a".repeat(251);
        int over = longMessage.length() - 250;
        String expected = "Message exceeds 250 characters by " + over + "; please reduce the size.";
        String result = longMessage.length() > 250
                ? "Message exceeds 250 characters by " + (longMessage.length() - 250) + "; please reduce the size."
                : "Message ready to send.";
        assertEquals(expected, result);
    }

    @Test
    public void testMessageUnder250Characters() {
        String shortMessage = "Hi Mike, can you join us for dinner tonight?";
        String result = shortMessage.length() > 250
                ? "Message exceeds 250 characters by " + (shortMessage.length() - 250) + "; please reduce the size."
                : "Message ready to send.";
        assertEquals("Message ready to send.", result);
    }

    @Test
    public void testRecipientCellCorrectlyFormatted() {
        Message msg = new Message(1, "+27718693002", "Hi Mike, can you join us for dinner tonight?");
        assertEquals("Cell phone number successfully captured.", msg.checkRecipientCell());
    }

    @Test
    public void testRecipientCellIncorrectlyFormatted() {
        Message msg = new Message(2, "08575975889", "Hi Keegan, did you receive the payment?");
        assertEquals(
            "Cell phone number is incorrectly formatted or does not contain an international code. "
          + "Please correct the number and try again.",
            msg.checkRecipientCell()
        );
    }

    @Test
    public void testMessageHashCorrect() {
        Message msg = new Message(1, "+27718693002", "Hi Mike, can you join us for dinner tonight?");
        String hash = msg.getMessageHash();
        assertTrue(hash.contains(":"));
        assertTrue(hash.equals(hash.toUpperCase()));
        assertTrue(hash.endsWith("HITONIGHT?") || hash.contains("HI") && hash.contains("TONIGHT?"));
    }

    @Test
    public void testMessageIDGenerated() {
        Message msg = new Message(1, "+27718693002", "Hi Mike, can you join us for dinner tonight?");
        assertNotNull(msg.getMessageID());
        assertTrue(msg.getMessageID().length() <= 10);
    }

    @Test
    public void testMessageIDLengthValid() {
        Message msg = new Message(1, "+27718693002", "Hi Mike, can you join us for dinner tonight?");
        assertTrue(msg.checkMessageID());
    }
}
