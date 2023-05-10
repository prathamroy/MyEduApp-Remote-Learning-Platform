package au.edu.anu.g2.myeducationalapp.login;

import static android.content.Context.MODE_PRIVATE;
import static org.junit.Assert.*;
import static org.mockito.ArgumentMatchers.anyString;
import static org.mockito.ArgumentMatchers.eq;
import static org.mockito.Mockito.doAnswer;
import static org.mockito.Mockito.when;

import org.junit.Before;
import org.junit.Test;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;
import org.mockito.invocation.InvocationOnMock;
import org.mockito.stubbing.Answer;

import android.content.Context;
import android.content.SharedPreferences;

import com.google.firebase.auth.FirebaseAuth;

import java.util.HashMap;
import java.util.Map;

public class LoggedOutStateTest {
    @Mock private static Context mockContext;
    @Mock private static FirebaseAuth mockAuth;
    @Mock private static SharedPreferences mockSharedPrefs;
    @Mock private static SharedPreferences.Editor mockEditor;
    private LoggedOutState loggedOutState;
    private final Map<String, String> sharedPrefs = new HashMap<>();

    /**
     * Create mock instances of Firebase API and Android app context for testing.
     */
    @Before
    public void mockInstances() {
        MockitoAnnotations.openMocks(this);
        this.loggedOutState = new LoggedOutState(mockAuth, mockContext);

        // Simulate SharedPreferences with the Map sharedPrefs
        when(mockContext.getSharedPreferences("myeduapp_login", MODE_PRIVATE)).thenReturn(mockSharedPrefs);
        when(mockSharedPrefs.getString(eq("email"), eq(null))).thenReturn(sharedPrefs.get("email"));
        when(mockSharedPrefs.edit()).thenReturn(mockEditor);

        // Simulate editing SharedPreferences by writing to the Map
        doAnswer(new Answer<Void>() {
            @Override
            public Void answer(InvocationOnMock invocation) {
                String key = invocation.getArgument(0);
                String value = invocation.getArgument(1);
                sharedPrefs.put(key, value);
                return null;
            }
        }).when(mockEditor).putString(anyString(), anyString());
    }

    @Test
    public void testLogin() {
        // Simulate that there are no credentials in SharedPreferences initially
        assertNull(sharedPrefs.get("email"));
        assertNull(sharedPrefs.get("password"));
        //loggedOutState.login("comp2100@anu.edu.au", "12345678");
        // Credentials should be saved in SharedPreferences
        assertEquals("comp2100@anu.edu.au", sharedPrefs.get("email"));
        assertEquals("12345678", sharedPrefs.get("password"));
    }

    /**
     * Ensure logout is not possible in a logged-out state.
     */
    @Test
    public void testLogout() {
        assertFalse(loggedOutState.logout());
    }
}
