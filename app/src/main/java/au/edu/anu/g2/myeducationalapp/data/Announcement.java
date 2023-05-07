package au.edu.anu.g2.myeducationalapp.data;

import static android.content.ContentValues.TAG;

import android.util.Log;

import androidx.annotation.NonNull;

import com.google.android.gms.tasks.OnCompleteListener;
import com.google.android.gms.tasks.Task;
import com.google.firebase.firestore.DocumentReference;
import com.google.firebase.firestore.DocumentSnapshot;
import com.google.firebase.firestore.FirebaseFirestore;
import com.google.firebase.firestore.Query;
import com.google.firebase.firestore.QueryDocumentSnapshot;
import com.google.firebase.firestore.QuerySnapshot;

import java.util.List;

public class Announcement {
    private Class aClass;
    private String title;
    private String content;

    public Announcement(Class aClass, String title, String content) {
        this.aClass = aClass;
        this.title = title;
        this.content = content;
    }

    public static void postAnnouncement(User user, Class aClass, String title, String content) {

    }

    public static Announcement getLatestAnnouncement(Class aClass) {
        final Announcement[] rtn = {null};
        FirebaseFirestore db = FirebaseFirestore.getInstance();
        db.collection("Announcements")
                .whereEqualTo("class", aClass)
                .orderBy("timestamp").limit(1).
                get().addOnCompleteListener(new OnCompleteListener<QuerySnapshot>() {
            @Override
            public void onComplete(@NonNull Task<QuerySnapshot> task) {
                if (task.isSuccessful()) {
                    DocumentSnapshot document = task.getResult().getDocuments().get(0);
                    rtn[0] = document.toObject(Announcement.class);
                }
                else {
                    Log.d(TAG, "get failed with ", task.getException());
                }
            }
        });
        return rtn[0];
    }
}
