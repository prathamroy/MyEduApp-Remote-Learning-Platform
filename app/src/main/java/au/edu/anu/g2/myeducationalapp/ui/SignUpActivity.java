package au.edu.anu.g2.myeducationalapp.ui;

import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import android.content.Intent;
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

import au.edu.anu.g2.myeducationalapp.R;
import au.edu.anu.g2.myeducationalapp.login.LoginSystem;
import static au.edu.anu.g2.myeducationalapp.ui.LoginActivity.*;

public class SignUpActivity extends AppCompatActivity {
    private static final String PASSWD_VALID =
            "Please ensure that the password is not empty and is at least 8 characters long";
    private static final String REG_SUCCESSFUL =
            "Successfully Registered! Welcome to myEduApp";

    private FirebaseAuth auth;
    private EditText signupEmail, signupPassword;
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
        loginRedirectText = findViewById(R.id.login_redirect_text);

        // user clicks on sign up button
        signupButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                String email = signupEmail.getText().toString();
                String password = signupPassword.getText().toString();

                if (email.isEmpty()
                        || (!email.endsWith("gmail.com") && !email.endsWith("anu.edu.au"))
                        || !Patterns.EMAIL_ADDRESS.matcher(email).matches()) {
                    signupEmail.setError(EMAIL_VALID);
                }
                else if (password.isEmpty()
                        || password.length() < 8) {
                    signupPassword.setError(PASSWD_VALID);
                }
                else {
                    auth.createUserWithEmailAndPassword(email, password)
                            .addOnCompleteListener(new OnCompleteListener<AuthResult>() {
                        @Override
                        public void onComplete(@NonNull Task<AuthResult> task) {
                            if (task.isSuccessful()) {
                                Toast.makeText(SignUpActivity.this, REG_SUCCESSFUL,
                                        Toast.LENGTH_SHORT).show();
                                FirebaseUser user = auth.getCurrentUser();
                                Intent intent = new Intent(SignUpActivity.this, DashboardActivity.class);
                                intent.addFlags(Intent.FLAG_ACTIVITY_CLEAR_TASK | Intent.FLAG_ACTIVITY_NEW_TASK);
                                assert user != null;
                                intent.putExtra("user", user.getEmail());

                                // Store credentials in Firestore DB
                                FirebaseFirestore db = FirebaseFirestore.getInstance();
                                HashMap<String,Object> userData = new HashMap<>();

                                userData.put("email", email);
                                userData.put("password", password);
                                db.collection("RegisteredUsers").add(userData)
                                        .addOnSuccessListener(documentReference -> {
                                            LoginSystem.getLoginSystem(getApplicationContext())
                                                    .login(email, password,
                                                            documentReference.getId(),
                                                            getApplicationContext());
                                            startActivity(intent);
                                            finish();
                                        });
                            }
                            else {
                                Toast.makeText(SignUpActivity.this, STH_WENT_WRONG, Toast.LENGTH_SHORT).show();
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
