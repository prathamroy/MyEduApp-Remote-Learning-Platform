package au.edu.anu.g2.myeducationalapp.login;

import org.junit.BeforeClass;
import org.junit.Test;
import static org.junit.Assert.*;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.when;
import static android.content.Context.MODE_PRIVATE;
import android.content.Context;
import android.content.SharedPreferences;
import com.google.firebase.auth.FirebaseAuth;

public class LoggedInStateTest {
    private static LoggedInState loggedInState;

    /**
     * Create mock instances of Firebase API and Android app context for testing.
     */
    @BeforeClass
    public static void mockInstances() {
        Context mockContext = mock(Context.class);
        FirebaseAuth mockAuth = mock(FirebaseAuth.class);
        SharedPreferences mockSharedPrefs = mock(SharedPreferences.class);
        assert mockSharedPrefs != null;
        loggedInState = new LoggedInState(mockAuth, mockContext);
        // define mockSharedPrefs as the SharedPreferences for the Context
        when(mockContext.getSharedPreferences("myeduapp_login", MODE_PRIVATE)).thenReturn(mockSharedPrefs);

    }

    /**
     * Ensure login is not possible in a logged-in state.
     */
    @Test
    public void testLogin() {
        String email = "comp2100@anu.edu.au";
        String password = "12345678";
        assertFalse(loggedInState.login(email, password));
    }

    /**
     * Ensure logout is possible in a logged-in state.
     * The credentials in the SharedPreferences API should be removed.
     */
    @Test
    public void testLogout() {
        assertTrue(loggedInState.logout());
    }
}
