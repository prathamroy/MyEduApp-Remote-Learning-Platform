package au.edu.anu.g2.myeducationalapp.p2p;

import java.util.Date;

/**
 * @author Divyam
 * @feature [P2P-DM]
 */
public class Chat implements Comparable<Chat> {
    private final String message;
    private final String senderID;
    private final String receiverID;
    private final Date time;

    public Chat(String message, String senderID, String receiverID, Date time) {
        this.message = message;
        this.senderID = senderID;
        this.receiverID = receiverID;
        this.time = time;
    }

    public String getMessage() {
        return message;
    }

    public Date getTime() {
        return time;
    }
    public String getSenderID() {
        return senderID;
    }

    public String getReceiverID() {
        return receiverID;
    }

    /**
     * Given two messages, compare them by the date for sorting.
     * @param chat the object to be compared
     * @return the order in time of the two messages
     */
    @Override
    public int compareTo(Chat chat) {
        return this.time.compareTo(chat.getTime());
    }
}
