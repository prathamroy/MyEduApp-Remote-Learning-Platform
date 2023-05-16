package au.edu.anu.g2.myeducationalapp.ui;

import android.annotation.SuppressLint;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.ImageButton;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import com.google.firebase.firestore.DocumentReference;
import com.google.firebase.firestore.FieldValue;
import com.google.firebase.firestore.FirebaseFirestore;

import java.util.HashMap;

import au.edu.anu.g2.myeducationalapp.MainActivity;
import au.edu.anu.g2.myeducationalapp.R;
import au.edu.anu.g2.myeducationalapp.login.LoginSystem;
import au.edu.anu.g2.myeducationalapp.ui.transition.*;

import com.google.firebase.auth.FirebaseAuth;

public class DashboardActivity extends AppCompatActivity {
    private String user;
    private Button logout;
    private ImageButton profile, courseInfo, chat, search;
    private final FirebaseAuth auth = FirebaseAuth.getInstance();

    // Home page of the app to direct to login activity
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_dashboard);

        // Load the logged-in user
        if (auth.getCurrentUser() != null) {
            user = auth.getCurrentUser().getEmail();
        }
        TextView currentUser = findViewById(R.id.current_user);
        if (user != null) {
            currentUser.setText(user);
        }

        LoginSystem loginSystem = LoginSystem.getLoginSystem(getApplicationContext());

        // Get back to the main activity after logout
        logout = findViewById(R.id.logout_button);
        logout.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                loginSystem.logout(getApplicationContext());

                // Get back to MainActivity
                Intent intent = new Intent(DashboardActivity.this, MainActivity.class);
                intent.addFlags(Intent.FLAG_ACTIVITY_CLEAR_TASK | Intent.FLAG_ACTIVITY_NEW_TASK);
                Toast.makeText(DashboardActivity.this, "Logout successful!", Toast.LENGTH_SHORT).show();
                // Reset the credentials loaded for Firestore
                FirebaseFirestore db = FirebaseFirestore.getInstance();
                try {
                    DocumentReference documentReference = db.collection("RegisteredUsers")
                            .document(
                                    loginSystem.getCurrentUserID(getApplicationContext())
                            );
                    HashMap<String, Object> resetToken = new HashMap<>();
                    resetToken.put("token", FieldValue.delete());

                    documentReference.update(resetToken)
                            .addOnSuccessListener(unused -> {
                                loginSystem.logout(getApplicationContext());
                                startActivity(intent);
                                finish();
                            });
                } catch (NullPointerException e) {
                    loginSystem.logout(getApplicationContext());
                    startActivity(intent);
                    finish();
                }
            }
        });

        /* Buttons to transition to Activity classes for various features */

        profile = findViewById(R.id.student_button);
        profile.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Intent intent = new Intent(DashboardActivity.this, StudentTransitionActivity.class);
                intent.addFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP);
                startActivity(intent);
            }
        });

        courseInfo = findViewById(R.id.course_button);
        courseInfo.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Intent intent = new Intent(DashboardActivity.this, CourseTransitionActivity.class);
                intent.addFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP);
                startActivity(intent);
            }
        });

        chat = findViewById(R.id.p2p_button);
        chat.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Intent intent = new Intent(DashboardActivity.this, DirectMessageTransitionActivity.class);
                intent.addFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP);
                startActivity(intent);
            }
        });

        search = findViewById(R.id.search_button);
        search.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Intent intent = new Intent(DashboardActivity.this, SearchTransitionActivity.class);
                intent.addFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP);
                startActivity(intent);
            }
        });

        Button test = findViewById(R.id.test_button);
        test.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                startActivity(new Intent(DashboardActivity.this, ClassTestActivity.class));
            }
        });
    }
}
