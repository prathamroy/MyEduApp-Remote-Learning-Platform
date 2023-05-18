package au.edu.anu.g2.myeducationalapp.data;

import static android.content.ContentValues.TAG;

import android.util.Log;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;

import com.google.android.gms.tasks.OnCompleteListener;
import com.google.android.gms.tasks.Task;
import com.google.firebase.firestore.DocumentReference;
import com.google.firebase.firestore.DocumentSnapshot;
import com.google.firebase.firestore.FirebaseFirestore;
import com.google.firebase.firestore.QueryDocumentSnapshot;
import com.google.firebase.firestore.QuerySnapshot;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;

/**
 * @author Yiran Mao u7416833
 * @feature Basic feature 2 (data persistence)
 */
public class User implements Comparable<User>, Serializable {
    private final String firstName;
    private final String lastName;
    private final String email;
    private final String tel;

    public User(String firstName, String lastName, String email, String tel) {
        this.firstName = firstName;
        this.lastName = lastName;
        this.email = email;
        this.tel = tel;
    }

    public String getFirstName() {
        return firstName;
    }

    public String getLastName() {
        return lastName;
    }

    /**
     * Get the full name of the user for display.
     * @return first name and last name of the user
     */
    public String getName() {
        return firstName + " " + lastName;
    }

    /**
     * Get the full name of the user for sorting and ordering.
     * @return last name and first name of the user combined
     */
    public String getFullName() {
        return getLastName() + getFirstName();
    }

    public String getEmail() {
        return email;
    }

    public String getTel() {
        return tel;
    }

    /**
     * Retrieve the User object by the ID.
     * @param id ID of the student
     * @return the User object corresponding to the ID
     * @deprecated RegisteredUsers are used in the actual implementation
     */
    public static User getUser(String id) {
        final User[] rtn = {null};
        FirebaseFirestore db = FirebaseFirestore.getInstance();
        DocumentReference docRef = db.collection("Users").document(id);
        docRef.get().addOnCompleteListener(new OnCompleteListener<DocumentSnapshot>() {
            @Override
            public void onComplete(@NonNull Task<DocumentSnapshot> task) {
                if (task.isSuccessful()) {
                    DocumentSnapshot document = task.getResult();
                    if (document.exists()) {
                        rtn[0] = new User(
                                document.getString("firstName"),
                                document.getString("lastName"),
                                document.getString("email"),
                                document.getString("tel")
                        );
                    } else {
                        Log.d(TAG, "No such document");
                    }
                } else {
                    Log.d(TAG, "get failed with ", task.getException());
                }
            }
        });
        return rtn[0];
    }

    /**
     * Obtain a list of all user IDs.
     * @return a list of all user IDs
     * @deprecated RegisteredUsers are used in the actual implementation
     */
    public static List<String> getAllUserIDs() {
        FirebaseFirestore db = FirebaseFirestore.getInstance();
        List<String> rtn = new ArrayList<>();
        db.collection("Courses")
                .get()
                .addOnCompleteListener(new OnCompleteListener<QuerySnapshot>() {
                    @Override
                    public void onComplete(@NonNull Task<QuerySnapshot> task) {
                        if (task.isSuccessful()) {
                            for (QueryDocumentSnapshot document : task.getResult()) {
                                rtn.add(document.getId());
                                Log.d(TAG, document.getId() + " => " + document.getData());
                            }
                        } else {
                            Log.d(TAG, "Error getting documents: ", task.getException());
                        }
                    }
                });
        return rtn;
    }

    /**
     * List out all users recorded in the database.
     * @return a list of all users
     * @deprecated RegisteredUsers are used in the actual implementation
     */
    public static List<User> getAllUsers() {
        FirebaseFirestore db = FirebaseFirestore.getInstance();
        List<User> rtn = new ArrayList<>();
        db.collection("Courses")
                .get()
                .addOnCompleteListener(new OnCompleteListener<QuerySnapshot>() {
                    @Override
                    public void onComplete(@NonNull Task<QuerySnapshot> task) {
                        if (task.isSuccessful()) {
                            for (QueryDocumentSnapshot document : task.getResult()) {
                                rtn.add(new User(
                                        document.getString("firstName"),
                                        document.getString("lastName"),
                                        document.getString("email"),
                                        document.getString("tel")
                                ));
                                Log.d(TAG, document.getId() + " => " + document.getData());
                            }
                        } else {
                            Log.d(TAG, "Error getting documents: ", task.getException());
                        }
                    }
                });
        return rtn;
    }

    @Override
    public int compareTo(User o) {
        return this.getFullName().compareTo(o.getFullName());
    }

    /**
     * Two users are equal when they have the same email address. This is founded on the assumption
     * that there cannot be multiple account registered with the same email address.
     * @param obj any object to be compared with this user
     * @return whether the user and the object are equal
     */
    @Override
    public boolean equals(@Nullable Object obj) {
        if (obj instanceof User) {
            return email.equals(((User) obj).email);
        }
        else {
            return false;
        }
    }

    @Override
    public int hashCode() {
        return email.hashCode();
    }
}
