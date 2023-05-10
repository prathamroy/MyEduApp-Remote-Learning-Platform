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
import au.edu.anu.g2.myeducationalapp.transition.*;
import au.edu.anu.g2.myeducationalapp.ui.transition.CourseTransitionActivity;
import au.edu.anu.g2.myeducationalapp.ui.transition.DirectMessageTransitionActivity;
import au.edu.anu.g2.myeducationalapp.ui.transition.SearchTransitionActivity;
import au.edu.anu.g2.myeducationalapp.ui.transition.StudentTransitionActivity;

import com.google.firebase.auth.FirebaseAuth;

public class DashboardActivity extends AppCompatActivity {
    private String user;
    private Button logout;
    private ImageButton profile;
    private ImageButton courseInfo;
    private ImageButton chat;
    private ImageButton search;
    private FirebaseAuth auth;

    // Home page of the app to direct to login activity
    @SuppressLint("MissingInflatedId")
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_dashboard);

        auth = FirebaseAuth.getInstance();

        // load the logged-in user
        if (auth.getCurrentUser() != null) {
            user = auth.getCurrentUser().getEmail();
        }
        TextView currentUser = findViewById(R.id.current_user);
        if (user != null) {
            currentUser.setText(user);
        }

        LoginSystem loginSystem = LoginSystem.getLoginSystem(getApplicationContext());

        // get back to the main activity after logout
        logout = findViewById(R.id.logout_button);
        logout.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                loginSystem.logout(getApplicationContext());

                Intent intent = new Intent(DashboardActivity.this, MainActivity.class);
                intent.addFlags(Intent.FLAG_ACTIVITY_CLEAR_TASK | Intent.FLAG_ACTIVITY_NEW_TASK);
                Toast.makeText(DashboardActivity.this, "Logout successful!", Toast.LENGTH_SHORT).show();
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
    }
}
