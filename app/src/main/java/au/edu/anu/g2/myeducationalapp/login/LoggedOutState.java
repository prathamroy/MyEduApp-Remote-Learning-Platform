package au.edu.anu.g2.myeducationalapp.login;

import static android.content.Context.MODE_PRIVATE;
import android.content.Context;
import android.content.SharedPreferences;
import com.google.firebase.auth.FirebaseAuth;

public class LoggedOutState implements LoginState {
    private final FirebaseAuth auth;
    private final Context context;

    public LoggedOutState(FirebaseAuth auth, Context context) {
        this.auth = auth;
        this.context = context;
    }

    @Override
    public boolean login(String email, String password, String userID) {
        // Remember the login session
        SharedPreferences sharedPrefs = context.getSharedPreferences("myeduapp_login", MODE_PRIVATE);
        if (sharedPrefs != null) {
            SharedPreferences.Editor editor = context.getSharedPreferences("myeduapp_login", MODE_PRIVATE).edit();
            editor.putString("email", email);
            editor.putString("username", email);
            editor.putString("password", password);
            editor.putString("userID", userID);
            editor.apply();
        }
        return true;
    }

    @Override
    public boolean logout() {
        return false;
    }
}
