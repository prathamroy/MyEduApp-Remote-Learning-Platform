package au.edu.anu.g2.myeducationalapp.ui;

import android.os.Bundle;
import android.widget.Adapter;
import android.widget.ArrayAdapter;
import android.widget.CompoundButton;
import android.widget.ListView;
import android.widget.Switch;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.appcompat.app.AppCompatActivity;

import com.google.android.gms.tasks.OnCompleteListener;
import com.google.android.gms.tasks.OnSuccessListener;
import com.google.android.gms.tasks.Task;
import com.google.firebase.firestore.DocumentChange;
import com.google.firebase.firestore.DocumentReference;
import com.google.firebase.firestore.DocumentSnapshot;
import com.google.firebase.firestore.FirebaseFirestore;
import com.google.firebase.firestore.Query;
import com.google.firebase.firestore.QuerySnapshot;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Objects;

import au.edu.anu.g2.myeducationalapp.R;
import au.edu.anu.g2.myeducationalapp.login.LoginSystem;

public class StudentActivity extends AppCompatActivity {
    @Override
    protected void onCreate(@Nullable Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_student);
        LoginSystem loginSystem = LoginSystem.getLoginSystem(getApplicationContext());

        TextView firstName = findViewById(R.id.student_first_name);
        TextView lastName = findViewById(R.id.student_last_name);
        TextView phoneNumber = findViewById(R.id.student_tel);
        TextView emailAddress = findViewById(R.id.student_email);
        ListView programEnrolment = findViewById(R.id.enrolment_list);
        Switch switchButton = findViewById(R.id.p2pRestrictSwitch);

        Query query = FirebaseFirestore.getInstance()
                .collection("RegisteredUsers")
                .whereEqualTo("email", loginSystem.getCurrentUser());
        query.get().addOnCompleteListener(new OnCompleteListener<QuerySnapshot>() {
            @Override
            public void onComplete(@NonNull Task<QuerySnapshot> task) {
                if (task.isSuccessful()) {
                    QuerySnapshot querySnapshot = task.getResult();
                    if (querySnapshot != null) {
                        DocumentSnapshot documents = querySnapshot.getDocuments().get(0);
                        firstName.setText(documents.getString("firstName"));
                        lastName.setText(documents.getString("lastName"));
                        phoneNumber.setText(documents.getString("phoneNumber"));
                        emailAddress.setText(loginSystem.getCurrentUser());
                        switchButton.setChecked(Boolean.parseBoolean(documents.getString("restrictionEnabled")));
                    }
                }
            }
        });

        final List<String> finalCourses = new ArrayList<>();
        ArrayAdapter<String> adapter = new ArrayAdapter<>(this, android.R.layout.simple_list_item_1, finalCourses);
        programEnrolment.setAdapter(adapter);

        FirebaseFirestore db = FirebaseFirestore.getInstance();
        String currentUser = LoginSystem.getLoginSystem(getApplicationContext()).getCurrentUser();
        db.collection("RegisteredUsers").whereEqualTo("email", currentUser)
                .get().addOnSuccessListener(new OnSuccessListener<QuerySnapshot>() {
            @Override
            public void onSuccess(QuerySnapshot queryDocumentSnapshots) {
                for (DocumentSnapshot d : queryDocumentSnapshots) {
                    List<String> courses = (List<String>) d.get("enrolledCourses");
                    if (courses != null) {
                        Collections.sort(courses);
                        if (courses.isEmpty()) {
                            finalCourses.add("No active enrolments");
                        }
                        else {
                            finalCourses.addAll(courses);
                        }
                    }
                    adapter.notifyDataSetChanged();
                    break;
                }
            }
        });
            switchButton.setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener() {
                @Override
                public void onCheckedChanged(CompoundButton buttonView, boolean isChecked) {
                    if (isChecked) {
                        DocumentReference documentReference = db.collection("RegisteredUsers")
                                .document(loginSystem.getCurrentUserID(getApplicationContext()));
                        documentReference.update("restrictionEnabled", "true");
                    } else {
                        DocumentReference documentReference = db.collection("RegisteredUsers")
                                .document(loginSystem.getCurrentUserID(getApplicationContext()));
                        documentReference.update("restrictionEnabled", "false");
                    }
                }
            });
    }
}
