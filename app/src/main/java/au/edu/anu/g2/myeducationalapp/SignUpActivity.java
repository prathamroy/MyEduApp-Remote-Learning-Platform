package au.edu.anu.g2.myeducationalapp;

import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;

import android.content.SharedPreferences;
import android.annotation.SuppressLint;
import android.content.Intent;
import android.content.res.Configuration;
import android.os.Bundle;
import android.util.Patterns;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;
import com.google.android.gms.tasks.OnCompleteListener;
import com.google.android.gms.tasks.Task;
import com.google.firebase.auth.AuthResult;
import com.google.firebase.auth.FirebaseAuth;
import com.google.firebase.auth.FirebaseUser;
import com.google.firebase.firestore.FirebaseFirestore;

import java.util.HashMap;
import java.util.Objects;
import java.util.concurrent.atomic.AtomicReference;
import au.edu.anu.g2.myeducationalapp.login.LoginSystem;

public class SignUpActivity extends AppCompatActivity {
    private FirebaseAuth auth;
    private EditText signupEmail;
    private EditText signupPassword;
    private Button signupButton;
    private TextView loginRedirectText;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_sign_up);

        auth = FirebaseAuth.getInstance();
        signupEmail = findViewById(R.id.signup_email);
        signupPassword = findViewById(R.id.signup_password);
        signupButton = findViewById(R.id.signup_button);
        loginRedirectText = findViewById(R.id.loginRedirectText);

        // user clicks on sign up button
        signupButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                String email = signupEmail.getText().toString();
                String password = signupPassword.getText().toString();

                if (email.isEmpty()
                        || (!email.endsWith("gmail.com") && !email.endsWith("anu.edu.au"))
                        || !Patterns.EMAIL_ADDRESS.matcher(email).matches()) {
                    signupEmail.setError("Please ensure that email is not null and valid (must be a Gmail or ANU address)");
                }
                else if (password.isEmpty()
                        || password.length() < 8) {
                    signupPassword.setError("Please ensure that the password is not empty and is at least 8 characters long");
                }
                else {
                    auth.createUserWithEmailAndPassword(email, password).addOnCompleteListener(new OnCompleteListener<AuthResult>() {
                        @Override
                        public void onComplete(@NonNull Task<AuthResult> task) {
                            if (task.isSuccessful()) {
                                Toast.makeText(SignUpActivity.this, "Successfully Registered! Welcome to myEduApp",
                                        Toast.LENGTH_SHORT).show();
                                FirebaseUser user = auth.getCurrentUser();
                                Intent intent = new Intent(SignUpActivity.this, DashboardActivity.class);
                                intent.addFlags(Intent.FLAG_ACTIVITY_CLEAR_TASK | Intent.FLAG_ACTIVITY_NEW_TASK);
                                assert user != null;
                                intent.putExtra("user", user.getEmail());

                                // Remember the login session
                                AtomicReference<String> userID = new AtomicReference<>();
                                SharedPreferences preferences = getSharedPreferences("myeduapp_login", MODE_PRIVATE);
                                SharedPreferences.Editor editor = preferences.edit();


                                // Store credentials in firestore db
                                FirebaseFirestore db = FirebaseFirestore.getInstance();
                                HashMap<String,Object> userData = new HashMap<>();

                                userData.put("email",email);
                                userData.put("password",password);
                                db.collection("RegisteredUsers").add(userData)
                                        .addOnSuccessListener(documentReference -> {
                                            editor.putString("userID", documentReference.getId());
                                            editor.putString("email", email);
                                            editor.putString("password", password);
                                            editor.apply();
                                            Toast.makeText(SignUpActivity.this, preferences.getAll().toString(),Toast.LENGTH_SHORT).show();
                                            startActivity(intent);
                                            finish();
                                        });


                            }
                            else {
                                Toast.makeText(SignUpActivity.this, "Something went wrong :( "
                                        + Objects.requireNonNull(task.getException()).getMessage(), Toast.LENGTH_SHORT).show();
                            }
                        }
                    });
                }
            }
        });

        // Redirect back to login
        loginRedirectText.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                finish();
            }
        });
    }
}
