package au.edu.anu.g2.myeducationalapp.p2p;

import android.util.Log;

import com.google.android.gms.tasks.OnSuccessListener;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.Tasks;
import com.google.firebase.firestore.DocumentSnapshot;
import com.google.firebase.firestore.FirebaseFirestore;
import com.google.firebase.firestore.QueryDocumentSnapshot;
import com.google.firebase.firestore.QuerySnapshot;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Objects;
import java.util.concurrent.ExecutionException;

/**
 * @author Divyam
 * @feature [P2P-DM], [P2P-Block], [P2P-Restrict]
 */
public class Sender implements Subject{
    private final ArrayList<String> receivers = new ArrayList<>();
    private String currentReceiver;
    private final FirebaseFirestore db = FirebaseFirestore.getInstance();
    private String currentMessage;
    private final String senderId;
    private final ArrayList<String> enrolledCourses;

    public Sender(String senderId) {
        this.senderId = senderId;
        enrolledCourses = new ArrayList<>();
        setEnrollments();
    }

    /**
     * Set the receiver ID for the current receiver.
     * @param receiverId Firebase ID for the receiver
     */
    public void setCurrentReceiver(String receiverId) {
        this.currentReceiver = receiverId;
    }

    /**
     * Add the desired person, given their ID, to the list of receivers.
     * @param receiverId Firebase ID of the person to be added
     */
    @Override
    public void attachReceiver(String receiverId) {
        receivers.add(receiverId);
    }

    /**
     * Removed the desired person, given their ID, from the list of receivers.
     * @param receiverId Firebase ID of the person to be removed
     */
    @Override
    public void detachReceiver(String receiverId) {
        receivers.remove(receiverId);
    }

    /**
     * Create a new message and notify the receiver that a new message is available.
     * @param message content of the message
     */
    public void sendingMessage(String message) {
        this.currentMessage = message;
        notifyReceivers();
    }

    /**
     * Notify the receiver that a new message is available.
     */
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

    /**
     * Block a user.
     */
    public void blockUser() {
        HashMap<String, Object> blocked = new HashMap<>();
        blocked.put("senderId", getSenderId());
        blocked.put("receiverId", currentReceiver);
        db.collection("BlockedUsers").add(blocked);
        detachReceiver(currentReceiver);
    }

    /**
     * Unblock a user.
     */
    public void unblockUser() {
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

    /**
     * @param receiverId Firebase ID of the receiver
     * @return whether the current user is blocked by the intended recipient.
     */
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
                        throw Objects.requireNonNull(task1.getException());
                    }
                });
        return Tasks.await(task);
    }

    /**
     * @param receiverId Firebase ID of the receiver
     * @return whether the current user has blocked the intended recipient.
     */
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
                        throw Objects.requireNonNull(task1.getException());
                    }
                });
        return Tasks.await(task);
    }

    /**
     * Set the email address of the message recipient.
     * @param receivingUserEmail email address of the intended recipient
     */
    public void setReceivingUserEmail(String receivingUserEmail) {
    }

    /**
     * @return Firebase ID of the sender
     */
    public String getSenderId() {
        return senderId;
    }

    /**
     * Retrieve the active course enrolments of the users.
     */
    void setEnrollments() {
        db.collection("RegisteredUsers")
                .document(senderId)
                .get()
                .addOnSuccessListener(new OnSuccessListener<DocumentSnapshot>() {
                    @Override
                    public void onSuccess(DocumentSnapshot documentSnapshot) {
                        if (documentSnapshot.exists()) {
                            List<String> courses =
                                    (List<String>) documentSnapshot.get("enrolledCourses");
                            if (courses != null) {
                                Collections.sort(courses);
                                if (courses.isEmpty()) {
                                    enrolledCourses.add("No active enrolments");
                                } else {
                                    enrolledCourses.addAll(courses);
                                }
                            }
                        } else {
                            Log.d("TAG", "Document does not exist");
                        }
                    }
                });
    }

    /**
     * Look for common course enrolments between the sender and the recipient.
     * @return whether the two users have common course enrolments
     */
    public boolean checkAnyCommonEnrolment() throws ExecutionException, InterruptedException {
        setEnrollments();
        Task<Boolean> task = db.collection("RegisteredUsers")
                .document(currentReceiver)
                .get()
                .continueWith(task1 -> {
                    if (task1.isSuccessful()) {
                        DocumentSnapshot documentSnapshot = task1.getResult();
                        if (documentSnapshot.exists()) {
                            List<String> courses =
                                    (List<String>) documentSnapshot.get("enrolledCourses");
                            if (courses != null) {
                                Collections.sort(courses);
                                ArrayList<String> receiverEnrollment = new ArrayList<>();
                                if (courses.isEmpty()) {
                                    receiverEnrollment.add("No active enrolments");
                                } else {
                                    receiverEnrollment.addAll(courses);
                                }
                                for (String course : enrolledCourses) {
                                    if (receiverEnrollment.contains(course)) {
                                        return true;
                                    }
                                }
                            }
                        } else {
                            Log.d("TAG", "Document does not exist");
                        }
                    } else {
                        throw Objects.requireNonNull(task1.getException());
                    }
                    return false;
                });

        return Tasks.await(task);
    }

    /**
     * Check whether the current user has enable P2P restriction.
     * @return whether the current user has enable P2P restriction
     */
    public boolean hasEnabledRestriction() throws ExecutionException, InterruptedException {
        Task<Boolean> task = db.collection("RegisteredUsers")
                .document(senderId)
                .get()
                .continueWith(task1 -> {
                    if (task1.isSuccessful()) {
                        DocumentSnapshot documentSnapshot = task1.getResult();
                        if (documentSnapshot.exists()) {
                            String restrictionEnabled = documentSnapshot.getString("restrictionEnabled");
                            return Boolean.parseBoolean(restrictionEnabled);
                        } else {
                            Log.d("TAG", "Document does not exist");
                        }
                    } else {
                        throw Objects.requireNonNull(task1.getException());
                    }
                    return null;
                });
        return Tasks.await(task);
    }

    public boolean hasReceiverEnabledRestriction(String receiverId) throws ExecutionException, InterruptedException {
        Task<Boolean> task = db.collection("RegisteredUsers")
                .document(receiverId)
                .get()
                .continueWith(task1 -> {
                    if (task1.isSuccessful()) {
                        DocumentSnapshot documentSnapshot = task1.getResult();
                        if (documentSnapshot.exists()) {
                            String restrictionEnabled = documentSnapshot.getString("restrictionEnabled");
                            return Boolean.parseBoolean(restrictionEnabled);

                        } else {
                            Log.d("TAG", "Document does not exist");
                        }
                    } else {
                        throw Objects.requireNonNull(task1.getException());
                    }
                    return null;
                });
        return Tasks.await(task);
    }
}
