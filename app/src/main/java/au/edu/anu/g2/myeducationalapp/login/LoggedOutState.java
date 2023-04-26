package au.edu.anu.g2.myeducationalapp.login;

import static android.content.Context.MODE_PRIVATE;

import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.widget.Toast;

import androidx.annotation.NonNull;

import com.google.android.gms.tasks.OnCompleteListener;
import com.google.android.gms.tasks.Task;
import com.google.firebase.auth.AuthResult;
import com.google.firebase.auth.FirebaseAuth;
import com.google.firebase.auth.FirebaseUser;

import java.util.Objects;

import au.edu.anu.g2.myeducationalapp.DashboardActivity;
import au.edu.anu.g2.myeducationalapp.LoginActivity;

public class LoggedOutState implements LoginState {
    private final FirebaseAuth auth;
    private final Context context;

    public LoggedOutState(FirebaseAuth auth, Context context) {
        this.auth = auth;
        this.context = context;
    }

    @Override
    public boolean login(String email, String password) {
        final boolean[] isSuccessful = new boolean[1];

        auth.signInWithEmailAndPassword(email, password)
                .addOnCompleteListener(new OnCompleteListener<AuthResult>() {
                    @Override
                    public void onComplete(@NonNull Task<AuthResult> task) {
                        if (task.isSuccessful()) {
//                            Toast.makeText(LoginActivity.this, "Login Successful!", Toast.LENGTH_SHORT).show();
                            FirebaseUser user = auth.getCurrentUser();
                            assert user != null;

                            // Remember the login session
                            SharedPreferences.Editor editor = context.getSharedPreferences("myeduapp_login", MODE_PRIVATE).edit();
                            editor.putString("email", email);
                            editor.putString("username", user.getEmail());
                            editor.putString("password", password);
                            editor.apply();
                            isSuccessful[0] = true;
                        } else {
//                            Toast.makeText(LoginActivity.this, "Something went wrong :( "
//                                    + Objects.requireNonNull(task.getException()).getMessage(), Toast.LENGTH_SHORT).show();
                            isSuccessful[0] = false;
                        }
                    }
                });

        return isSuccessful[0];
    }

    @Override
    public void logout() {
    }
}
