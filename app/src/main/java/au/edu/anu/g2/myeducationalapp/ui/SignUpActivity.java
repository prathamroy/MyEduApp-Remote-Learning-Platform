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

import java.util.ArrayList;
import java.util.HashMap;

import au.edu.anu.g2.myeducationalapp.R;
import au.edu.anu.g2.myeducationalapp.login.LoginSystem;

public class SignUpActivity extends AppCompatActivity {
    private FirebaseAuth auth;
    private EditText signupEmail, signupPassword, signupFirstName, signUpLastName, signUpTel;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_sign_up);

        auth = FirebaseAuth.getInstance();
        signupEmail = findViewById(R.id.signup_email);
        signupPassword = findViewById(R.id.signup_password);
        signupFirstName = findViewById(R.id.signup_first_name);
        signUpLastName = findViewById(R.id.signup_last_name);
        signUpTel = findViewById(R.id.signup_tel);
        Button signupButton = findViewById(R.id.signup_button);
        TextView loginRedirectText = findViewById(R.id.login_redirect_text);

        // user clicks on sign up button
        signupButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                String email = signupEmail.getText().toString().trim();
                String password = signupPassword.getText().toString();
                String firstName = signupFirstName.getText().toString().trim();
                String lastName = signUpLastName.getText().toString().trim();
                String tel = signUpTel.getText().toString().trim();

                if (email.isEmpty()
                        || (!email.endsWith("gmail.com") && !email.endsWith("anu.edu.au"))
                        || !Patterns.EMAIL_ADDRESS.matcher(email).matches()) {
                    signupEmail.setError(getString(R.string.email_valid));
                }
                else if (password.isEmpty() || password.length() < 8) {
                    signupPassword.setError(getString(R.string.passwd_valid_signup));
                }
                else if (firstName.isEmpty()) {
                    signupFirstName.setError(getString(R.string.first_name_valid));
                }
                else if (lastName.isEmpty()) {
                    signUpLastName.setError(getString(R.string.last_name_valid));
                }
                else if (tel.isEmpty() || !telIsValid(tel)) {
                    signUpTel.setError(getString(R.string.tel_valid));
                }
                else {
                    // Convert the phone number into Australian national format
                    if (tel.startsWith("+614")) {
                        tel = "0" + tel.substring(4);
                    }

                    final String finalTel = tel;
                    auth.createUserWithEmailAndPassword(email, password)
                            .addOnCompleteListener(new OnCompleteListener<AuthResult>() {
                        @Override
                        public void onComplete(@NonNull Task<AuthResult> task) {
                            if (task.isSuccessful()) {
                                Toast.makeText(SignUpActivity.this, getString(R.string.reg_successful),
                                        Toast.LENGTH_SHORT).show();
                                FirebaseUser user = auth.getCurrentUser();
                                Intent intent = new Intent(SignUpActivity.this, DashboardActivity.class);
                                intent.addFlags(Intent.FLAG_ACTIVITY_CLEAR_TASK | Intent.FLAG_ACTIVITY_NEW_TASK);
                                assert user != null;
                                intent.putExtra("user", user.getEmail());

                                // Store credentials in Firestore DB
                                FirebaseFirestore db = FirebaseFirestore.getInstance();
                                HashMap<String, Object> userData = new HashMap<>();

                                userData.put("email", email);
                                userData.put("password", password);
                                userData.put("firstName", firstName);
                                userData.put("lastName", lastName);
                                userData.put("phoneNumber", finalTel);
                                userData.put("enrolledCourses", new ArrayList<>());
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
                                Toast.makeText(SignUpActivity.this,
                                        getString(R.string.sth_went_wrong),
                                        Toast.LENGTH_SHORT).show();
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

    /**
     * Determines whether the phone number should be accepted.
     * An Australian mobile phone number in national or international format is accepted.
     * @param tel phone number as a String
     * @return whether the phone number should be accepted
     */
    private static boolean telIsValid(String tel) {
        if (tel.startsWith("+614") && tel.length() == 12) {
            return true;
        }
        else {
            return tel.startsWith("04") && tel.length() == 10;
        }
    }
}
