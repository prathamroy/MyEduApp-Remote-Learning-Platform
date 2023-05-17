package au.edu.anu.g2.myeducationalapp.login;

import static android.content.Context.MODE_PRIVATE;
import android.content.Context;
import android.content.SharedPreferences;

/**
 * @author Alvin
 * @feature Basic feature 1 (login)
 */
public class LoggedOutState implements LoginState {
    private final Context context;

    public LoggedOutState(Context context) {
        this.context = context;
    }

    /**
     * Perform the login and save the credentials to the SharedPreferences API.
     * @param email email address of the user
     * @param password password of the user
     * @param userID Firebase ID of the user
     * @return true when no exceptions are thrown
     */
    @Override
    public boolean login(String email, String password, String userID) {
        // Remember the login session
        SharedPreferences sharedPrefs =
                context.getSharedPreferences("myeduapp_login", MODE_PRIVATE);
        if (sharedPrefs != null) {
            SharedPreferences.Editor editor =
                    context.getSharedPreferences("myeduapp_login", MODE_PRIVATE).edit();
            editor.putString("email", email);
            editor.putString("password", password);
            editor.putString("userID", userID);
            editor.apply();
        }
        return true;
    }

    /**
     * Logout is not possible as there is no active login session.
     * @return always false as the action is not valid
     */
    @Override
    public boolean logout() {
        return false;
    }
}
