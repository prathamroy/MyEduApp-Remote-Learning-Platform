package au.edu.anu.g2.myeducationalapp.ui;

import android.graphics.drawable.ColorDrawable;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ListView;
import android.widget.TextView;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;

import com.google.android.gms.tasks.OnCompleteListener;
import com.google.android.gms.tasks.OnSuccessListener;
import com.google.android.gms.tasks.Task;
import com.google.firebase.firestore.DocumentReference;
import com.google.firebase.firestore.DocumentSnapshot;
import com.google.firebase.firestore.FieldValue;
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
        final List<Course>[] enrolledCoursesList = new List[]{new ArrayList<>()};

        ArrayAdapter<Course> adapter = new ArrayAdapter<>(this, android.R.layout.simple_list_item_1, enrolledCoursesList[0]) {
            @NonNull
            @Override
            public View getView(int position, @Nullable View convertView, @NonNull ViewGroup parent) {
                if (convertView == null) {
                    convertView = LayoutInflater.from(getContext())
                            .inflate(R.layout.list_item_course_info, parent, false);
                }

                TextView courseCode = convertView.findViewById(R.id.course_info_code);
                TextView courseName = convertView.findViewById(R.id.course_info_name);
                TextView courseCredit = convertView.findViewById(R.id.course_info_credit);

                Course course = getItem(position);
                String courseCreditString = "Course credit: " + course.getCreditPoints();

                courseCode.setText(course.getFullCode());
                courseName.setText(course.getName());
                courseCredit.setText(courseCreditString);

                return convertView;
            }
        };

        enrolledCourses.setOnItemClickListener(new AdapterView.OnItemClickListener() {
            @Override
            public void onItemClick(AdapterView<?> parent, View view, int position, long id) {
                    Course course = adapter.getItem(position);
                    AlertDialog.Builder builder = new AlertDialog.Builder(CourseActivity.this);
                    View dialogueView = getLayoutInflater().inflate(R.layout.dialogue_withdrawal, null);
                    TextView dialogueText = dialogueView.findViewById(R.id.withdraw_text);
                    Button cancelButton = dialogueView.findViewById(R.id.cancel_button);
                    Button withdrawButton = dialogueView.findViewById(R.id.withdraw_button);
                    builder.setView(dialogueView);
                    AlertDialog dialogue = builder.create();

                    String newDialogueText = getString(R.string.are_you_sure) + "\n Course: " + course.getFullCode();
                    dialogueText.setText(newDialogueText);

                    cancelButton.setOnClickListener(new View.OnClickListener() {
                        @Override
                        public void onClick(View v) {
                            dialogue.dismiss();
                        }
                    });

                    withdrawButton.setOnClickListener(new View.OnClickListener() {
                        @Override
                        public void onClick(View v) {
                            FirebaseFirestore db = FirebaseFirestore.getInstance();
                            String currentUser = LoginSystem.getLoginSystem(getApplicationContext()).getCurrentUser();
                            db.collection("RegisteredUsers").whereEqualTo("email", currentUser)
                                            .get().addOnSuccessListener(new OnSuccessListener<QuerySnapshot>() {
                                        @Override
                                        public void onSuccess(QuerySnapshot queryDocumentSnapshots) {
                                            if (!queryDocumentSnapshots.isEmpty()) {
                                                for (DocumentSnapshot ds : queryDocumentSnapshots.getDocuments()) {
                                                    DocumentReference df = ds.getReference();
                                                    df.update("enrolledCourses",
                                                            FieldValue.arrayRemove(course.getFullCode())).addOnCompleteListener(new OnCompleteListener<Void>() {
                                                        @Override
                                                        public void onComplete(@NonNull Task<Void> task) {
                                                            if (task.isSuccessful()) {
                                                                Toast.makeText(getApplicationContext(), "Successfully withdrawn from the course", Toast.LENGTH_SHORT).show();
                                                                dialogue.dismiss();
                                                                enrolledCoursesList[0].remove(position);
                                                                adapter.notifyDataSetChanged();
                                                            }
                                                            else {
                                                                Toast.makeText(getApplicationContext(), "Fail to withdraw", Toast.LENGTH_SHORT).show();
                                                            }
                                                        }
                                                    });
                                                }
                                            }
                                        }
                                    });
                        }
                    });

                    if (dialogue.getWindow() != null) {
                        dialogue.getWindow().setBackgroundDrawable(new ColorDrawable(0));
                    }
                    dialogue.show();
            }
        });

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
                                if (!courses.isEmpty()) {
                                    for (String c : courses) {
                                        db.collection("Courses").document(c).get().addOnSuccessListener(new OnSuccessListener<DocumentSnapshot>() {
                                            @Override
                                            public synchronized void onSuccess(DocumentSnapshot documentSnapshot) {
                                                String name = documentSnapshot.getString("name");
                                                String discipline = documentSnapshot.getString("discipline");
                                                Long creditPoints = documentSnapshot.getLong("creditPoints");
                                                int creditPointsValue = -1;
                                                if (creditPoints != null) {
                                                    creditPointsValue = creditPoints.intValue();
                                                }
                                                String code = documentSnapshot.getString("code");
                                                Course course = new Course(name, discipline, code, null, creditPointsValue,
                                                        null, null, null);
                                                enrolledCoursesList[0].add(course);
                                                adapter.notifyDataSetChanged();
                                            }
                                        });
                                    }
                                }
                            }
                            break;
                        }
                    }
                });
    }

    private void withdrawFromCourse(String courseFullCode) {

    }
}
