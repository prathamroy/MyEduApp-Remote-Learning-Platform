package au.edu.anu.g2.myeducationalapp.data;

import static android.content.ContentValues.TAG;

import android.util.Log;

import androidx.annotation.NonNull;

import com.google.android.gms.tasks.OnCompleteListener;
import com.google.android.gms.tasks.Task;
import com.google.firebase.firestore.DocumentReference;
import com.google.firebase.firestore.DocumentSnapshot;
import com.google.firebase.firestore.FirebaseFirestore;
import com.google.firebase.firestore.QueryDocumentSnapshot;
import com.google.firebase.firestore.QuerySnapshot;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

public class Course {
    private final String name;
    private final Discipline discipline;
    private final int code;
    private final int creditPoints;

    public Course(String name, String discipline, int code, int creditPoints) {
        this.name = name;
        this.discipline = Discipline.toDiscipline(discipline);
        this.code = code;
        this.creditPoints = creditPoints;
    }

    public static Course getCourse(String code) {
        final Course[] rtn = {null};
        FirebaseFirestore db = FirebaseFirestore.getInstance();
        DocumentReference docRef = db.collection("Courses").document(code);
        docRef.get().addOnCompleteListener(new OnCompleteListener<DocumentSnapshot>() {
            @Override
            public void onComplete(@NonNull Task<DocumentSnapshot> task) {
                if (task.isSuccessful()) {
                    DocumentSnapshot document = task.getResult();
                    if (document.exists()) {
                        rtn[0] = new Course(
                                document.getString("name"),
                                document.getString("discipline"),
                                Objects.requireNonNull(document.getLong("code")).intValue(),
                                Objects.requireNonNull(document.getLong("creditPoints")).intValue()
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

    public static List<String> getAllCourseCode(){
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

    public static List<Course> getAllCourses(){
        FirebaseFirestore db = FirebaseFirestore.getInstance();
        List<Course> rtn = new ArrayList<>();
        db.collection("Courses")
                .get()
                .addOnCompleteListener(new OnCompleteListener<QuerySnapshot>() {
                    @Override
                    public void onComplete(@NonNull Task<QuerySnapshot> task) {
                        if (task.isSuccessful()) {
                            for (QueryDocumentSnapshot document : task.getResult()) {
                                rtn.add(new Course(
                                        document.getString("name"),
                                        document.getString("discipline"),
                                        Objects.requireNonNull(document.getLong("code")).intValue(),
                                        Objects.requireNonNull(document.getLong("creditPoints")).intValue()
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

    public String getName() {
        return name;
    }

    public Discipline getDiscipline() {
        return discipline;
    }

    public int getCode() {
        return code;
    }

    public int getCreditPoints() {
        return creditPoints;
    }

    public enum Discipline {
        COMP, MATH, ENGN, LAWS, CBEA, INTR, MGMT, STAT, ARTH, BIOL, CHEM, PHYS, PSYC, FINM, INFS, EMET;

        public static Discipline toDiscipline(String str) {
            switch (str) {
                case "COMP":
                    return COMP;
                case "MATH":
                    return MATH;
                case "ENGN":
                    return ENGN;
                case "LAWS":
                    return LAWS;
                case "CBEA":
                    return CBEA;
                case "INTR":
                    return INTR;
                case "MGMT":
                    return MGMT;
                case "STAT":
                    return STAT;
                case "ARTH":
                    return ARTH;
                case "BIOL":
                    return BIOL;
                case "CHEM":
                    return CHEM;
                case "PHYS":
                    return PHYS;
                case "PSYC":
                    return PSYC;
                case "FINM":
                    return FINM;
                case "INFS":
                    return INFS;
                case "EMET":
                    return EMET;
                default:
                    return null;
            }
        }
    }
}
