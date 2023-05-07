package au.edu.anu.g2.myeducationalapp.p2p;

import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Date;

public class Chat implements Comparable<Chat>{
    private String message;
    private String senderID;
    private String receiverID;
    private Date time;

    SimpleDateFormat dateFormat = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");


    public Chat(String message, String senderID, String receiverID, Date time) throws ParseException {
        this.message = message;
        this.senderID = senderID;
        this.receiverID = receiverID;
        this.time = time;
    }

    public String getMessage() {
        return message;
    }

    public void setMessage(String message) {
        this.message = message;
    }

    public Date getTime() {
        return time;
    }
    public String getSenderID() {
        return senderID;
    }

    public void setSenderID(String senderID) {
        this.senderID = senderID;
    }

    public String getReceiverID() {
        return receiverID;
    }

    public void setReceiverID(String receiverID) {
        this.receiverID = receiverID;
    }

    @Override
    public int compareTo(Chat chat) {
        return this.time.compareTo(chat.getTime());
    }
}
