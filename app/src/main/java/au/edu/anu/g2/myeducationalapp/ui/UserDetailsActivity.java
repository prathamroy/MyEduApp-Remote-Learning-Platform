package au.edu.anu.g2.myeducationalapp.ui;

import androidx.appcompat.app.AppCompatActivity;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.ArrayAdapter;
import android.widget.ImageButton;
import android.widget.ListView;
import android.widget.TextView;

import com.google.android.gms.tasks.OnSuccessListener;
import com.google.firebase.firestore.DocumentSnapshot;
import com.google.firebase.firestore.FirebaseFirestore;
import com.google.firebase.firestore.QuerySnapshot;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

import au.edu.anu.g2.myeducationalapp.R;
import au.edu.anu.g2.myeducationalapp.data.User;

public class UserDetailsActivity extends AppCompatActivity {
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_user_details);

        User user = getIntent().getSerializableExtra("chosen_user", User.class);
        TextView firstNameText = findViewById(R.id.student_first_name);
        TextView lastNameText = findViewById(R.id.student_last_name);
        TextView emailAddress = findViewById(R.id.student_email);
        ListView enrolledPrograms = findViewById(R.id.user_details_enrolment_list);
        ImageButton msgButton = findViewById(R.id.p2p_user_button);

        firstNameText.setText(user.getFirstName());
        lastNameText.setText(user.getLastName());
        emailAddress.setText(user.getEmail());

        final List<String> finalCourses = new ArrayList<>(); // list of enrolled courses by the user
        ArrayAdapter<String> adapter =
                new ArrayAdapter<>(this, android.R.layout.simple_list_item_1, finalCourses);
        enrolledPrograms.setAdapter(adapter);

        // Retrieve the user details from Firestore
        FirebaseFirestore db = FirebaseFirestore.getInstance();
        db.collection("RegisteredUsers").whereEqualTo("email", user.getEmail())
                .get().addOnSuccessListener(new OnSuccessListener<>() {
                    @Override
                    public void onSuccess(QuerySnapshot queryDocumentSnapshots) {
                        for (DocumentSnapshot d : queryDocumentSnapshots) {
                            List<String> courses = (List<String>) d.get("enrolledCourses");
                            if (courses != null) {
                                Collections.sort(courses);
                                if (courses.isEmpty()) {
                                    finalCourses.add(getString(R.string.no_active_enrolments));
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

        // Redirect to the conversation thread with the user when the chat icon is clicked
        msgButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(UserDetailsActivity.this, ConversationActivity.class);
                intent.putExtra("clicked_user", user);
                intent.addFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP);
                startActivity(intent);
                finish();
            }
        });
    }
}
