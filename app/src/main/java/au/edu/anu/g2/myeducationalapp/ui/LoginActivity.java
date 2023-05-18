package au.edu.anu.g2.myeducationalapp.ui;

import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;
import android.graphics.drawable.ColorDrawable;
import android.os.Bundle;
import androidx.annotation.NonNull;
import android.content.Intent;
import android.text.TextUtils;
import android.util.Patterns;
import android.view.View;
import android.widget.*;
import com.google.android.gms.tasks.OnCompleteListener;
import com.google.android.gms.tasks.Task;
import com.google.firebase.auth.AuthResult;
import com.google.firebase.auth.FirebaseAuth;
import com.google.firebase.auth.FirebaseUser;
import com.google.firebase.firestore.DocumentReference;
import com.google.firebase.firestore.DocumentSnapshot;
import com.google.firebase.firestore.FirebaseFirestore;
import com.google.firebase.messaging.FirebaseMessaging;
import android.content.SharedPreferences;

import au.edu.anu.g2.myeducationalapp.R;
import au.edu.anu.g2.myeducationalapp.login.LoginSystem;

public class LoginActivity extends AppCompatActivity {
    private EditText loginEmail, loginPassword;
    private FirebaseAuth auth;
    private SharedPreferences preferences;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_login);

        // Load the SharedPreferences API and the Firebase Authentication instance
        preferences = getApplicationContext().getSharedPreferences("myeduapp_login", MODE_PRIVATE);
        auth = FirebaseAuth.getInstance();

        loginEmail = findViewById(R.id.login_email);
        loginPassword = findViewById(R.id.login_password);
        Button loginButton = findViewById(R.id.login_button);
        TextView signupRedirectText = findViewById(R.id.sign_up_redirect_text);
        TextView forgotPassword = findViewById(R.id.forgot_password);

        // User clicks on Login button
        loginButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                String email = loginEmail.getText().toString();
                String password = loginPassword.getText().toString();

                // Sanity check login credentials
                if (email.isEmpty()
                        || (!email.endsWith("gmail.com") && !email.endsWith("anu.edu.au"))
                        || !Patterns.EMAIL_ADDRESS.matcher(email).matches()) {
                    loginEmail.setError(getString(R.string.email_valid));
                }
                else if (password.isEmpty()) {
                    loginPassword.setError(getString(R.string.passwd_valid));
                }
                else {
                    signIn(email, password);
                }
            }
        });

        // Redirect to signup page
        signupRedirectText.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                startActivity(new Intent(LoginActivity.this, SignUpActivity.class));
            }
        });

        // if user wants to change password
        forgotPassword.setOnClickListener(new View.OnClickListener() {
            // Open up a dialog box for entering email
            @Override
            public void onClick(View view) {
                AlertDialog.Builder builder = new AlertDialog.Builder(LoginActivity.this);
                View dialogView = getLayoutInflater().inflate(R.layout.dialogue_forgot, null);
                EditText emailBox = dialogView.findViewById(R.id.emailBox);

                builder.setView(dialogView);
                AlertDialog dialog = builder.create();

                dialogView.findViewById(R.id.reset_button).setOnClickListener(new View.OnClickListener() {
                    // if user clicks on reset, send the reset email
                    @Override
                    public void onClick(View view) {
                        String userEmail = emailBox.getText().toString();

                        // check for email validity
                        if (TextUtils.isEmpty(userEmail) && !Patterns.EMAIL_ADDRESS.matcher(userEmail).matches()){
                            Toast.makeText(LoginActivity.this, getString(R.string.enter_email), Toast.LENGTH_SHORT).show();
                            return;
                        }
                        else if (!userEmail.endsWith("anu.edu.au") && !userEmail.endsWith("gmail.com")) {
                            Toast.makeText(LoginActivity.this, getString(R.string.email_valid), Toast.LENGTH_SHORT).show();
                            return;
                        }
                        FirebaseAuth.getInstance().sendPasswordResetEmail(userEmail)
                                .addOnCompleteListener(new OnCompleteListener<Void>() {
                            @Override
                            public void onComplete(@NonNull Task<Void> task) {
                                Toast.makeText(LoginActivity.this, getString(R.string.forgot_passwd_msg), Toast.LENGTH_SHORT).show();
                                dialog.dismiss();
                            }
                        });
                    }
                });

                // terminate if user clicks cancel
                dialogView.findViewById(R.id.cancel_button).setOnClickListener(new View.OnClickListener() {
                    @Override
                    public void onClick(View view) {
                        dialog.dismiss();
                    }
                });
                if (dialog.getWindow() != null) {
                    dialog.getWindow().setBackgroundDrawable(new ColorDrawable(0));
                }
                dialog.show();
            }
        });
    }

    /**
     * Sign in with the given credentials with connection to Firebase.
     * @param email email address of the user
     * @param password password of the user
     */
    private void signIn(String email, String password) {
        // Try signing in the user
        auth.signInWithEmailAndPassword(email, password)
                .addOnCompleteListener(new OnCompleteListener<AuthResult>() {
                    @Override
                    public void onComplete(@NonNull Task<AuthResult> task) {
                        if (task.isSuccessful()) {
                            Toast.makeText(LoginActivity.this, getString(R.string.login_successful), Toast.LENGTH_SHORT).show();
                            FirebaseUser user = auth.getCurrentUser();
                            Intent intent = new Intent(LoginActivity.this, DashboardActivity.class);
                            intent.addFlags(Intent.FLAG_ACTIVITY_CLEAR_TASK | Intent.FLAG_ACTIVITY_NEW_TASK);
                            assert user != null;

                            // Remember the login session
                            FirebaseFirestore db = FirebaseFirestore.getInstance();
                            db.collection("RegisteredUsers")
                                    .whereEqualTo("email", email)
                                    .get()
                                    .addOnCompleteListener(task1 -> {
                                        DocumentSnapshot ds = task1.getResult().getDocuments().get(0);
                                        LoginSystem.getLoginSystem(getApplicationContext())
                                                .login(email, password, ds.getId(), getApplicationContext());
                                        getToken();
                                        intent.putExtra("user", user.getEmail());
                                        startActivity(intent);
                                        finish();
                                    });
                        }
                        else {
                            Toast.makeText(LoginActivity.this,
                                    getString(R.string.sth_went_wrong),
                                    Toast.LENGTH_SHORT).show();
                        }
                    }
                });
    }

    /**
     * Get the token for the current user and update the record to SharedPreferences API.
     */
    private void getToken(){
        FirebaseMessaging.getInstance().getToken().addOnSuccessListener(this::updateToken);
    }

    /**
     * Update the Firestore token for the user.
     * @param token new token String
     */
    private void updateToken(String token){
        FirebaseFirestore db = FirebaseFirestore.getInstance();
        DocumentReference documentReference = db.collection("RegisteredUsers")
                .document(
                        preferences.getString("userID", null)
                );
        documentReference.update("token", token);
    }
}
