package au.edu.anu.g2.myeducationalapp.ui;

import android.os.Bundle;
import android.widget.ArrayAdapter;
import android.widget.ListView;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.appcompat.app.AppCompatActivity;

import com.google.android.gms.tasks.OnCompleteListener;
import com.google.android.gms.tasks.OnSuccessListener;
import com.google.android.gms.tasks.Task;
import com.google.firebase.firestore.DocumentReference;
import com.google.firebase.firestore.DocumentSnapshot;
import com.google.firebase.firestore.FirebaseFirestore;
import com.google.firebase.firestore.QuerySnapshot;
import com.google.firebase.ktx.Firebase;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

import au.edu.anu.g2.myeducationalapp.R;
import au.edu.anu.g2.myeducationalapp.data.Course;
import au.edu.anu.g2.myeducationalapp.login.LoginSystem;

public class CourseActivity extends AppCompatActivity {
    @Override
    protected void onCreate(@Nullable Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_course);

        ListView enrolledCourses = findViewById(R.id.enrolled_courses);
        final List<String>[] enrolledCoursesList = new List[]{new ArrayList<>()};

        ArrayAdapter<String> adapter = new ArrayAdapter<>(this, android.R.layout.simple_list_item_1, enrolledCoursesList[0]);
        enrolledCourses.setAdapter(adapter);

        FirebaseFirestore db = FirebaseFirestore.getInstance();
        String currentUser = LoginSystem.getLoginSystem(getApplicationContext()).getCurrentUser();
        db.collection("RegisteredUsers").whereEqualTo("email", currentUser).get()
                .addOnSuccessListener(new OnSuccessListener<QuerySnapshot>() {
                    @Override
                    public void onSuccess(QuerySnapshot queryDocumentSnapshots) {
                        for (DocumentSnapshot d : queryDocumentSnapshots) {
                            List<String> courses = (List<String>) d.get("enrolledCourses");
                            if (courses != null) {
                                Collections.sort(courses);
                                if (courses.isEmpty()) {
                                    enrolledCoursesList[0].add("No active enrolments");
                                }
                                else {
                                    enrolledCoursesList[0].addAll(courses);
                                }
                            }
                            adapter.notifyDataSetChanged();
                            break;
                        }
                    }
                });
    }
}
