package au.edu.anu.g2.myeducationalapp.data;

import static android.content.ContentValues.TAG;

import android.util.Log;

import androidx.annotation.NonNull;

import com.google.android.gms.tasks.OnCompleteListener;
import com.google.android.gms.tasks.Task;
import com.google.firebase.firestore.DocumentReference;
import com.google.firebase.firestore.DocumentSnapshot;
import com.google.firebase.firestore.FirebaseFirestore;

import java.util.List;

public class Class {
    private final String name;
    private final Course course;
    private final List<User> students;
    private final List<User> tutors;
    private final List<User> convenors;

    public Class(String name, Course course, List<User> students, List<User> tutors, List<User> convenors) {
        this.name = name;
        this.course = course;
        this.students = students;
        this.tutors = tutors;
        this.convenors = convenors;
    }

    /**
     * Retrive the Class object corresponding to the class name.
     * @param className name of the class
     * @return Class object corresponding the class name
     */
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
                                className,
                                Course.getCourse(document.getReference().getId(), null),
                                document.get("students", List.class),
                                document.get("tutors", List.class),
                                document.get("convenors", List.class)
                        );
                    }
                    else {
                        Log.d(TAG, "No such document");
                    }
                }
                else {
                    Log.d(TAG, "get failed with ", task.getException());
                }
            }
        });
        return rtn[0];
    }
}
