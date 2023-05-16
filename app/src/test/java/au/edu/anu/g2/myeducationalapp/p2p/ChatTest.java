package au.edu.anu.g2.myeducationalapp.p2p;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertTrue;

import org.junit.Before;
import org.junit.Test;

import java.util.Date;

public class ChatTest {
    private static String message;
    private static Chat chat;
    private static Date time;
    private static String senderID;
    private static String receiverID;

    @Before
    public void setup() {
        message = "Testing string";
        time = new Date();
        senderID = "sender123";
        receiverID = "recipient123";
        chat = new Chat(message, senderID, receiverID, time);
    }

    @Test
    public void testGetMessage() {
        assertEquals(message, chat.getMessage());
    }

    @Test
    public void testGetTime() {
        assertEquals(time, chat.getTime());
    }

    @Test
    public void testGetSenderID() {
        assertEquals(senderID, chat.getSenderID());
    }

    @Test
    public void testCompareTo() {
        Date earlierTime = new Date(1000);
        Date laterTime = new Date(2000);
        Chat chat1 = new Chat(message, senderID, receiverID, earlierTime);
        Chat chat2 = new Chat(message, senderID, receiverID, laterTime);
        assertTrue(chat1.compareTo(chat2) < 0);
        assertTrue(chat2.compareTo(chat1) > 0);
        assertEquals(0, chat1.compareTo(chat1));
    }
}
