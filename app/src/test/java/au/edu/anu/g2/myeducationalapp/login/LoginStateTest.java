package au.edu.anu.g2.myeducationalapp.login;

import android.content.Context;
import com.google.firebase.auth.FirebaseAuth;
import org.junit.Test;
import org.mockito.Mockito;
import static org.junit.Assert.*;

public class LoginStateTest {
    LoginState loginState;

    /**
     * LoggedInState as an instance implementing LoginState.
     */
    @Test
    public void testLoggedInState() {
        FirebaseAuth mockAuth = Mockito.mock(FirebaseAuth.class);
        Context mockContext = Mockito.mock(Context.class);

        try {
            loginState = new LoggedInState(mockAuth, mockContext);
        } catch (Exception e) {
            e.printStackTrace();
        } finally {
            assertNotNull(loginState);
            assertTrue(loginState instanceof LoggedInState);
        }
    }

    /**
     * LoggedOutState as an instance implementing LoginState.
     */
    @Test
    public void testLoggedOutState() {
        FirebaseAuth mockAuth = Mockito.mock(FirebaseAuth.class);
        Context mockContext = Mockito.mock(Context.class);

        try {
            loginState = new LoggedOutState(mockAuth, mockContext);
        } catch (Exception e) {
            e.printStackTrace();
        } finally {
            assertNotNull(loginState);
            assertTrue(loginState instanceof LoggedOutState);
        }
    }
}
