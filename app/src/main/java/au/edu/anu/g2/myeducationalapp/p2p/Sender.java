package au.edu.anu.g2.myeducationalapp.p2p;

import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.Tasks;
import com.google.firebase.firestore.FirebaseFirestore;
import com.google.firebase.firestore.QueryDocumentSnapshot;
import com.google.firebase.firestore.QuerySnapshot;

import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;
import java.util.concurrent.ExecutionException;

import au.edu.anu.g2.myeducationalapp.login.LoginSystem;

public class Sender implements Subject{
    private ArrayList<String> receivers= new ArrayList<>();
    private String currentReceiver;
    private final FirebaseFirestore db = FirebaseFirestore.getInstance();
    private String currentMessage;
    private String senderId;
    private LoginSystem loginSystem;
    private String receivingUserEmail;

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
    public void blockUser(){
        HashMap<String, Object> blocked = new HashMap<>();
        blocked.put("senderId", getSenderId());
        blocked.put("receiverId", currentReceiver);
        db.collection("BlockedUsers").add(blocked);
        detachReceiver(currentReceiver);
    }
    public void unblockUser(){
        if(!receivers.contains(currentReceiver)) {
            attachReceiver(currentReceiver);
        }
        db.collection("BlockedUsers")
                .whereEqualTo("senderId", getSenderId())
                .whereEqualTo("receiverId", currentReceiver)
                .get()
                .addOnSuccessListener(queryDocumentSnapshots -> {
                    for (QueryDocumentSnapshot documentSnapshot : queryDocumentSnapshots) {
                        documentSnapshot.getReference().delete();
                    }
                })
                .addOnFailureListener(e -> {
                    // Handle any errors
                    System.out.println("FAILED");
                });
    }
    public boolean isBlocked(String receiverId) throws ExecutionException, InterruptedException {
        Task<Boolean> task = db.collection("BlockedUsers")
                .whereEqualTo("receiverId", getSenderId())
                .whereEqualTo("senderId", receiverId)
                .get()
                .continueWith(task1 -> {
                    if (task1.isSuccessful()) {
                        QuerySnapshot querySnapshot = task1.getResult();
                        return !querySnapshot.isEmpty();
                    } else {
                        throw task1.getException();
                    }
                });
        return Tasks.await(task);
    }
    public boolean hasBlocked(String receiverId) throws ExecutionException, InterruptedException {
        Task<Boolean> task = db.collection("BlockedUsers")
                .whereEqualTo("senderId", getSenderId())
                .whereEqualTo("receiverId", receiverId)
                .get()
                .continueWith(task1 -> {
                    if (task1.isSuccessful()) {
                        QuerySnapshot querySnapshot = task1.getResult();
                        return !querySnapshot.isEmpty();
                    } else {
                        throw task1.getException();
                    }
                });
        return Tasks.await(task);
    }
    public String getReceivingUserEmail() {
        return receivingUserEmail;
    }
    public void setReceivingUserEmail(String receivingUserEmail) {
        this.receivingUserEmail = receivingUserEmail;
    }
    public String getCurrentReceiver() {
        return currentReceiver;
    }
    public String getSenderId() {
        return senderId;
    }
}
