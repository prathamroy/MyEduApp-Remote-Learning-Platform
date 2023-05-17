package au.edu.anu.g2.myeducationalapp.login;

import org.junit.Before;
import org.junit.Test;
import org.mockito.ArgumentCaptor;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;
import org.mockito.invocation.InvocationOnMock;
import org.mockito.stubbing.Answer;

import static org.junit.Assert.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.anyString;
import static org.mockito.ArgumentMatchers.eq;
import static org.mockito.Mockito.doAnswer;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;
import static android.content.Context.MODE_PRIVATE;

import android.content.Context;
import android.content.SharedPreferences;
import com.google.firebase.auth.FirebaseAuth;
import com.google.firebase.ktx.Firebase;

import java.util.HashMap;
import java.util.Map;

public class LoggedInStateTest {
    @Mock private static Context mockContext;
    @Mock private static FirebaseAuth mockAuth;
    @Mock private static SharedPreferences mockSharedPrefs;
    @Mock private static SharedPreferences.Editor mockEditor;
    private LoggedInState loggedInState;
    private static final Map<String, String> sharedPrefs = new HashMap<>();

    /**
     * Create mock instances of Firebase API and Android app context for testing.
     */
    @Before
    public void mockInstances() {
        MockitoAnnotations.openMocks(this);
        loggedInState = new LoggedInState(mockContext);

        // Simulate SharedPreferences with the Map sharedPrefs
        when(mockContext.getSharedPreferences("myeduapp_login", MODE_PRIVATE)).thenReturn(mockSharedPrefs);
        when(mockSharedPrefs.getString(eq("email"), eq(null))).thenReturn(sharedPrefs.get("email"));
        when(mockSharedPrefs.edit()).thenReturn(mockEditor);

        // Simulate editing SharedPreferences by removing elements from the Map
        doAnswer(new Answer<Void>() {
            @Override
            public Void answer(InvocationOnMock invocation) {
                String key = invocation.getArgument(0);
                sharedPrefs.remove(key);
                return null;
            }
        }).when(mockEditor).remove(anyString());

        // Create an ArgumentCaptor to capture the key passed to getString()
        ArgumentCaptor<String> keyCaptor = ArgumentCaptor.forClass(String.class);

        // Define the behavior for the getString() method
        when(mockSharedPrefs.getString(keyCaptor.capture(), anyString())).thenAnswer(new Answer<String>() {
            @Override
            public String answer(InvocationOnMock invocation) throws Throwable {
                // Get the key captured by the ArgumentCaptor
                String key = keyCaptor.getValue();
                // Return the value from the sharedPrefs map
                return sharedPrefs.get(key);
            }
        });
    }

    /**
     * Ensure login is not possible in a logged-in state.
     */
    @Test
    public void testLogin() {
        String email = "comp2100@anu.edu.au";
        String password = "12345678";
        assertFalse(loggedInState.login(email, password, ""));
    }

    /**
     * Ensure logout is possible in a logged-in state.
     * The credentials in the SharedPreferences API should be removed.
     */
    @Test
    public void testLogout() {
        // Simulate that there are saved credentials in SharedPreferences
        sharedPrefs.put("email", "comp2100@anu.edu.au");
        sharedPrefs.put("password", "12345678");
        assertTrue(loggedInState.logout());
        // The credentials should be removed
        assertNull(sharedPrefs.get("email"));
        assertNull(sharedPrefs.get("password"));
    }
}
