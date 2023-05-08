package au.edu.anu.g2.myeducationalapp.p2p;

import com.google.firebase.firestore.FirebaseFirestore;
import com.google.firebase.firestore.ListenerRegistration;

import java.io.StringReader;
import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;

import au.edu.anu.g2.myeducationalapp.login.LoginSystem;

public class Sender implements Subject{

    private ArrayList<String> receivers= new ArrayList<>();
    private String currentReceiver;
    private final FirebaseFirestore db = FirebaseFirestore.getInstance();
    private String currentMessage;
    private String senderId;
    private LoginSystem loginSystem;

    public Sender(LoginSystem loginSystem, String senderId) {
        this.loginSystem = loginSystem;
        this.senderId = senderId;
    }
    public void setCurrentReceiver(String receiverId){
        this.currentReceiver = receiverId;
    }

    @Override
    public void attachReceiver(String receiverId) {
        receivers.add(receiverId);
    }

    @Override
    public void detachReceiver(String receiverId) {
        if(receivers.contains(receiverId)){
            receivers.remove(receiverId);
        }
    }
    public void sendingMessage(String message){
        this.currentMessage = message;
        notifyReceivers();
    }
    @Override
    public void notifyReceivers() {
        for(String receiverId: receivers) {
            HashMap<String, Object> chat = new HashMap<>();
            chat.put("senderId", senderId);
            chat.put("receiverId", receiverId);
            chat.put("message", currentMessage);
            chat.put("time", new Date());
            db.collection("AllChats").add(chat);
            System.out.println("MSG SENT!!"+ currentMessage + receiverId);
        }
    }

    public String getCurrentReceiver() {
        return currentReceiver;
    }

    public String getSenderId() {
        return senderId;
    }
}
