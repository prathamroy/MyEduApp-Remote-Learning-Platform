package au.edu.anu.g2.myeducationalapp;

import static android.content.ContentValues.TAG;

import android.util.Log;

import androidx.annotation.NonNull;

import com.google.android.gms.tasks.OnCompleteListener;
import com.google.android.gms.tasks.Task;
import com.google.firebase.auth.FirebaseAuth;
import com.google.firebase.firestore.DocumentReference;
import com.google.firebase.firestore.DocumentSnapshot;
import com.google.firebase.firestore.FirebaseFirestore;

import java.util.List;
import java.util.Objects;

public class Class {
    String name;
    Course course;
    List<User> students;
    List<User> tutors;
    List<User> convenors;

    public Class(String name, Course course, List<User> students, List<User> tutors, List<User> convenors) {
        this.name = name;
        this.course = course;
        this.students = students;
        this.tutors = tutors;
        this.convenors = convenors;
    }

    public static Class getClass(String className) {
        final Class[] rtn = {null};
        FirebaseFirestore db = FirebaseFirestore.getInstance();
        DocumentReference docRef = db.collection("Classes").document(className);
        docRef.get().addOnCompleteListener(new OnCompleteListener<DocumentSnapshot>() {
            @Override
            public void onComplete(@NonNull Task<DocumentSnapshot> task) {
                if (task.isSuccessful()) {
                    DocumentSnapshot document = task.getResult();
                    if (document.exists()) {
                        rtn[0] = new Class(
                                Course.getCourse(document.getReference("course")),
                                ((List<String>) document.get("students")).stream().map(User::getUser).toList()
                                (List<String>) document.get("tutors"),
                                (List<String>) document.get("convenors"));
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
}
