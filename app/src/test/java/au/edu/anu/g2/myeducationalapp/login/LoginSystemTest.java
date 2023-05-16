package au.edu.anu.g2.myeducationalapp.login;

import static org.junit.Assert.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.when;

import android.content.Context;
import com.google.firebase.auth.FirebaseAuth;
import com.google.firebase.ktx.Firebase;

import org.junit.Before;
import org.junit.Test;
import org.mockito.Mock;
import org.mockito.Mockito;
import org.mockito.MockitoAnnotations;

public class LoginSystemTest {
    @Mock private static LoginSystem loginSystem;
    @Mock private static FirebaseAuth auth;
    @Mock private static Context context;

    /**
     * Set up a testing environment.
     */
    @Before
    public void loginSystemSetup() {
        MockitoAnnotations.openMocks(this);
        LoginSystem.init(auth, context);
    }

    /**
     * Ensures that the singleton login system instance is not null when getLoginSystem is invoked.
     */
    @Test
    public void testInit() {
        assertNotNull(LoginSystem.getLoginSystem(context));
    }

    /**
     * Ensure that the singleton design implies there is only one login system instance.
     */
    @Test
    public void testSingleton() {
        LoginSystem.getLoginSystem(context);
        Context context1 = Mockito.mock(Context.class);
        assertNotEquals(context, context1);
        assertEquals(LoginSystem.getLoginSystem(context), LoginSystem.getLoginSystem(context1));
    }

    /**
     * Logout not available when not logged in.
     */
    @Test
    public void testInvalidLogout() {
        assertFalse(LoginSystem.getLoginSystem(context).logout(context));
    }

    /**
     * Log in and assert that the state is updated.
     */
    @Test
    public void testLogin() {
        assertTrue(LoginSystem.getLoginSystem(context).login("comp2100@anu.edu.au", "12345678", "abcdef", context));
        assertTrue(LoginSystem.getLoginSystem(context).isLoggedIn());
    }

    /**
     * Login not available when already logged in.
     */
    @Test
    public void testDoubleLogin() {
        LoginSystem.getLoginSystem(context).login("comp2100@anu.edu.au", "12345678", "abcdef", context);
        assertFalse(LoginSystem.getLoginSystem(context).login("comp2100@anu.edu.au", "12345678", "abcdef", context));
    }

    /**
     * Log out and assert that the state is updated.
     */
    @Test
    public void testLogout() {
        LoginSystem.getLoginSystem(context).login("comp2100@anu.edu.au", "12345678", "abcdef", context);
        assertTrue(LoginSystem.getLoginSystem(context).logout(context));
    }
}
