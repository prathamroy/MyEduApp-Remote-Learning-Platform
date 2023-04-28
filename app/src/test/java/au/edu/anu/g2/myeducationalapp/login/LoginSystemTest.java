package au.edu.anu.g2.myeducationalapp.login;

import static org.junit.Assert.*;
import android.content.Context;
import com.google.firebase.auth.FirebaseAuth;
import org.junit.BeforeClass;
import org.junit.Test;
import org.mockito.Mockito;

public class LoginSystemTest {
    private static Context context;

    /**
     * Set up a testing environment.
     */
    @BeforeClass
    public static void loginSystemSetup() {
        FirebaseAuth auth = Mockito.mock(FirebaseAuth.class);
        context = Mockito.mock(Context.class);

        // Create a user in the mock Firebase API
        auth.createUserWithEmailAndPassword("comp2100@anu.edu.au", "12345678");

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
}
