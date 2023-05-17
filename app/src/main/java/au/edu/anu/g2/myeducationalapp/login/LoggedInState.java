package au.edu.anu.g2.myeducationalapp.login;

import static android.content.Context.MODE_PRIVATE;
import android.content.Context;
import android.content.SharedPreferences;
import com.google.firebase.auth.FirebaseAuth;

/**
 * @author Alvin
 * @feature Basic feature 1 (login)
 */
public class LoggedInState implements LoginState {
    private final Context context;

    public LoggedInState(Context context) {
        this.context = context;
    }

    /**
     * A login is not possible when the user has already done so.
     *
     * @param email email address of the user
     * @param password password of the user
     * @param userID Firebase ID of the user
     * @return always false, as the action is not valid
     */
    @Override
    public boolean login(String email, String password, String userID) {
        return false;
    }

    /**
     * Perform logout and clear the attributes in the SharePreferences API.
     * @return true when no exceptions are thrown
     */
    @Override
    public boolean logout() {
        SharedPreferences sharedPrefs =
                context.getSharedPreferences("myeduapp_login", MODE_PRIVATE);
        if (sharedPrefs != null) {
            SharedPreferences.Editor editor =
                    context.getSharedPreferences("myeduapp_login", MODE_PRIVATE).edit();
            if (editor != null) {
                editor.remove("email");
                editor.remove("password");
                editor.remove("userID");
                editor.apply();
            }
        }
        FirebaseAuth.getInstance().signOut();
        return true;
    }
}
