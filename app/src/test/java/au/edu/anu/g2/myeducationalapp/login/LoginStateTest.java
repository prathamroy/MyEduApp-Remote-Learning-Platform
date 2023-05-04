package au.edu.anu.g2.myeducationalapp.login;

import android.content.Context;
import com.google.firebase.auth.FirebaseAuth;
import org.junit.Before;
import org.junit.Test;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;
import static org.junit.Assert.*;

public class LoginStateTest {
    @Mock private FirebaseAuth mockAuth;
    @Mock private Context mockContext;
    private LoginState loginState;

    @Before
    public void setup() {
        try {
            MockitoAnnotations.openMocks(this);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    /**
     * LoggedInState as an instance implementing LoginState.
     */
    @Test
    public void testLoggedInState() {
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
