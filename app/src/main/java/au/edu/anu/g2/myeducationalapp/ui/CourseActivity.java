package au.edu.anu.g2.myeducationalapp.ui;

import android.graphics.drawable.ColorDrawable;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.Button;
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

        // Define the layout of each entry in the list of enrolled courses
        ArrayAdapter<Course> adapter =
                new ArrayAdapter<>(this, android.R.layout.simple_list_item_1, enrolledCoursesList[0]) {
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
                String courseCreditString = getString(R.string.course_credit) + course.getCreditPoints();

                courseCode.setText(course.getFullCode());
                courseName.setText(course.getName());
                courseCredit.setText(courseCreditString);

                return convertView;
            }
        };
        
        // Open the withdrawal from course dialogue box when an item is clicked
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

                    String newDialogueText = getString(R.string.are_you_sure)
                            + "\n" + getString(R.string.course) + ": " + course.getFullCode();
                    dialogueText.setText(newDialogueText);

                    cancelButton.setOnClickListener(new View.OnClickListener() {
                        @Override
                        public void onClick(View v) {
                            dialogue.dismiss();
                        }
                    });

                    // Define the behaviour when the buttons on the dialogue box are clicked 
                    withdrawButton.setOnClickListener(new View.OnClickListener() {
                        @Override
                        public void onClick(View v) {
                            FirebaseFirestore db = FirebaseFirestore.getInstance();
                            String currentUser = LoginSystem.getLoginSystem(getApplicationContext()).getCurrentUser();
                            db.collection("RegisteredUsers")
                                    .whereEqualTo("email", currentUser)
                                    .get().addOnSuccessListener(
                                            withdraw(course, dialogue, enrolledCoursesList, position, adapter));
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
                .addOnSuccessListener(new OnSuccessListener<>() {
                    @Override
                    public void onSuccess(QuerySnapshot queryDocumentSnapshots) {
                        for (DocumentSnapshot d : queryDocumentSnapshots) {
                            List<String> courses = (List<String>) d.get("enrolledCourses");
                            if (courses != null && !courses.isEmpty()) {
                                Collections.sort(courses);
                                for (String c : courses) {
                                    db.collection("Courses").document(c).get()
                                            .addOnSuccessListener(new OnSuccessListener<>() {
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
                                                    Course course = new Course(name, discipline,
                                                            code, null, creditPointsValue,
                                                            null, null, null);
                                                    enrolledCoursesList[0].add(course);
                                                    adapter.notifyDataSetChanged();
                                                }
                                            });
                                }
                            }
                            break;
                        }
                    }
                });
    }

    /**
     * Perform withdrawal from the chosen course and update the record on Firestore.
     * @param course the course to be withdrawn
     * @param dialogue the current "Withdraw from Course" dialogue box
     * @param enrolledCoursesList current list of enrolled courses
     * @param position the position of the entry in the list of enrolled courses displayed
     * @param adapter adapter for the list of enrolled courses
     * @return listener for the button to withdraw from a course
     */
    @NonNull
    private OnSuccessListener<QuerySnapshot> withdraw(Course course, AlertDialog dialogue,
                                                      List<Course>[] enrolledCoursesList,
                                                      int position, ArrayAdapter<Course> adapter) {
        return new OnSuccessListener<>() {
            @Override
            public void onSuccess(QuerySnapshot queryDocumentSnapshots) {
                if (!queryDocumentSnapshots.isEmpty()) {
                    for (DocumentSnapshot ds : queryDocumentSnapshots.getDocuments()) {
                        DocumentReference df = ds.getReference();
                        df.update("enrolledCourses",
                                        FieldValue
                                                .arrayRemove(course.getFullCode()))
                                .addOnCompleteListener(
                                        withdrawFromCourse(dialogue,
                                                enrolledCoursesList,
                                                position,
                                                adapter));
                    }
                }
            }
        };
    }

    /**
     * Helper method to define the listener for the dialogue box.
     * @param dialogue dialogue box for withdrawal from course
     * @param enrolledCoursesList the list of enrolled courses shown on the frontend
     * @param position position of the chosen course to be withdrawn in the list
     * @param adapter adapter for the course list
     * @return the listener for withdrawal from the course
     */
    @NonNull
    private OnCompleteListener<Void> withdrawFromCourse(AlertDialog dialogue,
                                                        List<Course>[] enrolledCoursesList,
                                                        int position,
                                                        ArrayAdapter<Course> adapter) {
        return new OnCompleteListener<>() {
            @Override
            public synchronized void onComplete(@NonNull Task<Void> task) {
                if (task.isSuccessful()) {
                    Toast.makeText(getApplicationContext(),
                            getString(R.string.withdrawal_successful), Toast.LENGTH_SHORT).show();
                    dialogue.dismiss();
                    // Withdrawal from course
                    enrolledCoursesList[0].remove(position);
                    adapter.notifyDataSetChanged();
                } else {
                    Toast.makeText(getApplicationContext(),
                            getString(R.string.withdrawal_failure), Toast.LENGTH_SHORT).show();
                }
            }
        };
    }
}
