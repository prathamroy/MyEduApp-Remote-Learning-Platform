package au.edu.anu.g2.myeducationalapp.login;

import static android.content.Context.MODE_PRIVATE;
import android.content.Context;
import android.content.SharedPreferences;

import androidx.annotation.NonNull;

import com.google.android.gms.tasks.OnCompleteListener;
import com.google.android.gms.tasks.Task;
import com.google.firebase.auth.AuthResult;
import com.google.firebase.auth.FirebaseAuth;

import java.util.Objects;

public class LoginSystem {
    // Instance of the central login system
    private static LoginSystem loginSystem;
    // Keeps track of the current login state
    private LoginState loginState;
    // Ensures that the login system and the states consistently uses the same authentication API
    private static FirebaseAuth auth;

    /**
     * Initialise the login system based on the Firebase authenticaton status and the current
     * Android app context, which provides access to SharedPreferences.
     * @param context current Android app context
     */
    public static void init(FirebaseAuth auth, Context context) {
        loginSystem = new LoginSystem(auth, context);
    }

    /**
     * Constructor for the login system. Only for use by init().
     * @param auth Firebase authentication management API
     * @param context current Android app context
     */
    private LoginSystem(FirebaseAuth auth, @NonNull Context context) {
        LoginSystem.auth = auth;

        // loads the saved login session, if any
        SharedPreferences prefs = context.getSharedPreferences("myeduapp_login", MODE_PRIVATE);

        String email = null, password = null, user = null;
        if (prefs != null) {
            email = prefs.getString("email", null);
            password = prefs.getString("password", null);
            user = prefs.getString("username", null);
        }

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

    /**
     * Retrieve the login system which is used throughout the app.
     * @param context current Android app context
     * @return the central login system
     */
    public static LoginSystem getLoginSystem(Context context) {
        if (loginSystem == null) {
            init(auth, context);
        }
        return loginSystem;
    }

    /**
     * Indicates whether the app has an active logged-in session.
     * @return whether the user has logged in
     */
    public boolean isLoggedIn() {
        return loginState instanceof LoggedInState;
    }

    /**
     * Log in with the given credentials and update the state of the login system.
     * @param email email address of the user
     * @param password password hash of the user
     * @param context current Android app context
     * @return True when the login is successful. False otherwise.
     */
    public boolean login(String email, String password, Context context) {
        if (isLoggedIn()) {
            return false;
        }

        loginState.login(email, password);

        // Attempt login and determine whether the login session can be updated
        auth.signInWithEmailAndPassword(email, password)
                .addOnCompleteListener(new OnCompleteListener<AuthResult>() {
                    @Override
                    public void onComplete(@NonNull Task<AuthResult> task) {
                        if (task.isSuccessful()) {
                            loginState = new LoggedInState(auth, context);
                        }
                    }
                });

        return true;
    }

    /**
     * Log out from the current active session.
     * @param context current Android app context
     * @return True when the log out is performed. False when there is no active session.
     */
    public boolean logout(Context context) {
        if (isLoggedIn()) {
            // Update the saved login credentials from Android SharedPreferences API
            SharedPreferences.Editor editor = context.getSharedPreferences("myeduapp_login", MODE_PRIVATE).edit();
            editor.remove("email");
            editor.remove("username");
            editor.remove("password");
            editor.apply();
            auth.signOut();
            loginState = new LoggedOutState(auth, context);
            return true;
        }
        else {
            return false;
        }
    }

    /**
     * Indicates the user of the current active session.
     * @return email address of the active user
     */
    public String getCurrentUser() {
        if (isLoggedIn()) {
            return Objects.requireNonNull(auth.getCurrentUser()).getEmail();
        }
        else {
            return null;
        }
    }
}
