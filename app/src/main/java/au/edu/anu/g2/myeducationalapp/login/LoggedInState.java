package au.edu.anu.g2.myeducationalapp.login;

import static android.content.Context.MODE_PRIVATE;

import android.content.Context;
import android.content.SharedPreferences;

import com.google.firebase.auth.FirebaseAuth;

public class LoggedInState implements LoginState {
    private final FirebaseAuth auth;
    private final Context context;

    public LoggedInState(FirebaseAuth auth, Context context) {
        this.auth = auth;
        this.context = context;
    }

    @Override
    public boolean login(String email, String password) {
        return true;
    }

    @Override
    public boolean logout() {
        SharedPreferences.Editor editor = context.getSharedPreferences("myeduapp_login", MODE_PRIVATE).edit();
        editor.remove("email");
        editor.remove("username");
        editor.remove("password");
        editor.apply();
        auth.signOut();
        return true;
    }
}
