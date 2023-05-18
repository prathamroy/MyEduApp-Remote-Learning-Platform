package au.edu.anu.g2.myeducationalapp.ui;

import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;

import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;
import android.widget.Toast;

import com.google.android.gms.tasks.OnCompleteListener;
import com.google.android.gms.tasks.OnFailureListener;
import com.google.android.gms.tasks.OnSuccessListener;
import com.google.android.gms.tasks.Task;
import com.google.firebase.firestore.DocumentReference;
import com.google.firebase.firestore.FirebaseFirestore;
import com.google.firebase.firestore.QuerySnapshot;

import java.util.List;

import au.edu.anu.g2.myeducationalapp.R;
import au.edu.anu.g2.myeducationalapp.data.Course;
import au.edu.anu.g2.myeducationalapp.login.LoginSystem;

public class CourseDetailsActivity extends AppCompatActivity {
    private TextView url;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_course_details);

        Course course = getIntent().getSerializableExtra("chosen_course", Course.class);
        TextView courseCode = findViewById(R.id.course_code);
        TextView courseName = findViewById(R.id.course_name);
        TextView discipline = findViewById(R.id.discipline);
        TextView creditPoints = findViewById(R.id.credit_points);
        TextView term = findViewById(R.id.term);
        TextView offeredBy = findViewById(R.id.offered_by);
        TextView convener = findViewById(R.id.convener);
        url = findViewById(R.id.url);

        setInfo(courseCode, course.getCode());
        setInfo(courseName, course.getName());
        setInfo(discipline, String.valueOf(course.getDiscipline()));
        setInfo(creditPoints, String.valueOf(course.getCreditPoints()));
        setInfo(term, course.getTerm());
        setInfo(offeredBy, course.getCollege());
        setInfo(convener, course.getCourseConvener());
        setInfo(url, course.getUrl());

        Button enrolButton = findViewById(R.id.enrol_button);
        enrolButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                FirebaseFirestore db = FirebaseFirestore.getInstance();
                String currentUser = LoginSystem.getLoginSystem(getApplicationContext()).getCurrentUser();
                db.collection("RegisteredUsers").whereEqualTo("email", currentUser).get()
                        .addOnCompleteListener(new OnCompleteListener<>() {
                            @Override
                            public void onComplete(@NonNull Task<QuerySnapshot> task) {
                                if (task.isSuccessful()) {
                                    QuerySnapshot qs = task.getResult();
                                    if (qs != null) {
                                        DocumentReference documentRef = qs.getDocuments().get(0).getReference();

                                        // Get the current array field value
                                        List<String> array = (List<String>) qs.getDocuments().get(0).get("enrolledCourses");

                                        // Add the new element to the array
                                        if (array != null && !array.contains(course.getFullCode())) {
                                            array.add(course.getFullCode());

                                            // Update the document with the modified array
                                            updateEnrolments(documentRef, array);
                                        } else {
                                            Toast.makeText(getApplicationContext(),
                                                    getString(R.string.already_enrolled),
                                                    Toast.LENGTH_SHORT).show();
                                        }
                                    }
                                }
                            }
                        });
            }
        });

        url.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                String link = url.getText().toString();
                Intent intent = new Intent(Intent.ACTION_VIEW);
                intent.setData(Uri.parse(link));
                startActivity(intent);
            }
        });
    }

    /**
     * Update the array of enrolled courses of the user to the Firestore record
     * @param documentRef the document in the Firestore RegisteredUsers collection
     * @param array up-to-date array of enrolled courses
     */
    private void updateEnrolments(DocumentReference documentRef, List<String> array) {
        documentRef.update("enrolledCourses", array)
                .addOnSuccessListener(new OnSuccessListener<>() {
                    @Override
                    public void onSuccess(Void aVoid) {
                        // Update successful
                        Toast.makeText(getApplicationContext(), getString(R.string.enrolment_successful), Toast.LENGTH_SHORT).show();
                    }
                })
                .addOnFailureListener(new OnFailureListener() {
                    @Override
                    public void onFailure(@NonNull Exception e) {
                        // Update failed
                        Toast.makeText(getApplicationContext(), getString(R.string.enrolment_failed), Toast.LENGTH_SHORT).show();
                    }
                });
    }

    /**
     * Set the content of the TextView fields.
     * @param view the TextView with the text to be replaced
     * @param item the new text after replacement
     */
    private void setInfo(TextView view, String item) {
        try {
            view.setText(item);
        } catch (Exception e) {
            view.setText("");
        }
    }
}
