package au.edu.anu.g2.myeducationalapp.login;

import static org.junit.Assert.*;
import static org.mockito.Mockito.mock;
import org.junit.Before;
import org.junit.Test;
import android.content.Context;
import com.google.firebase.auth.FirebaseAuth;

public class LoggedOutStateTest {
    private LoggedOutState loggedOutState;

    /**
     * Create mock instances of Firebase API and Android app context for testing.
     */
    @Before
    public void mockInstances() {
        Context mockContext = mock(Context.class);
        FirebaseAuth mockAuth = mock(FirebaseAuth.class);
        this.loggedOutState = new LoggedOutState(mockAuth, mockContext);
    }

    /**
     * Ensure logout is not possible in a logged-out state.
     */
    @Test
    public void testLogout() {
        assertFalse(loggedOutState.logout());
    }
}
