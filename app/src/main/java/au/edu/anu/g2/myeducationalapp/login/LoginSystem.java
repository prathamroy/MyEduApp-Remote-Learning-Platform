package au.edu.anu.g2.myeducationalapp.login;

import static android.content.Context.MODE_PRIVATE;

import android.content.Context;
import android.content.SharedPreferences;
import android.util.Log;
import android.widget.Toast;

import androidx.annotation.NonNull;

import com.google.firebase.auth.FirebaseAuth;

import java.io.Serializable;
import java.util.Objects;

import au.edu.anu.g2.myeducationalapp.MainActivity;

public class LoginSystem implements Serializable {
    // Instance of the central login system
    private static LoginSystem loginSystem;
    // Keeps track of the current login state
    private LoginState loginState;
    // Ensures that the login system and the states consistently uses the same authentication API
    private static FirebaseAuth auth;

    public static void init(Context context) {
        loginSystem = new LoginSystem(auth, context);
    }

    private LoginSystem(FirebaseAuth auth, @NonNull Context context) {
        LoginSystem.auth = auth;

        // loads the saved login session, if any
        SharedPreferences prefs = context.getSharedPreferences("myeduapp_login", MODE_PRIVATE);
        String email = prefs.getString("email", null);
        String password = prefs.getString("password", null);
        String user = prefs.getString("username", null);

        // If FirebaseAuth has the logged in session, update the state
        if (auth != null) {
            if (auth.getCurrentUser() != null) {
                loginState = new LoggedInState(auth, context);
            } else {
                loginState = new LoggedOutState(auth, context);
            }
        }
        else {
            throw new RuntimeException("LoginSystem: Firebase API is null");
        }

        // If FirebaseAuth does not have a current user but there is a saved session, log in
        if (email != null && password != null && user != null) {
            loginState = new LoggedInState(auth, context);
            loginState.login(email, password);
        }
    }

    public static LoginSystem getLoginSystem(Context context) {
        if (loginSystem == null) {
            loginSystem = new LoginSystem(auth, context);
        }
        return loginSystem;
    }

    public boolean isLoggedIn() {
        return loginState instanceof LoggedInState;
    }

    public boolean login(String email, String password, Context context) {
        if (loginState instanceof LoggedInState) {
            throw new RuntimeException("login: Already logged in");
        }

        LoginState newLoginState = new LoggedInState(auth, context);
        // Attempt login and determine whether the login session can be updated
        if (newLoginState.login(email, password)) {
            loginState = newLoginState;
            return true;
        }
        else {
            return false;
        }
    }

    public void logout(Context context) {
        loginState.logout();
        SharedPreferences.Editor editor = context.getSharedPreferences("myeduapp_login", MODE_PRIVATE).edit();
        editor.remove("email");
        editor.remove("username");
        editor.remove("password");
        editor.apply();
        auth.signOut();
        loginState = new LoggedOutState(auth, context);
    }

    public String getCurrentUser() {
        if (isLoggedIn()) {
            return Objects.requireNonNull(auth.getCurrentUser()).getEmail();
        }
        else {
            return null;
        }
    }
}
