package au.edu.anu.g2.myeducationalapp;

import static androidx.test.espresso.Espresso.*;
import static androidx.test.espresso.action.ViewActions.*;
import static androidx.test.espresso.assertion.ViewAssertions.*;
import static androidx.test.espresso.matcher.ViewMatchers.*;
import static org.junit.Assert.assertThrows;
import android.content.pm.ActivityInfo;
import androidx.test.espresso.Espresso;
import androidx.test.espresso.NoActivityResumedException;
import androidx.test.espresso.NoMatchingViewException;
import androidx.test.ext.junit.rules.ActivityScenarioRule;
import androidx.test.ext.junit.runners.AndroidJUnit4;
import org.junit.*;
import org.junit.runner.RunWith;

@RunWith(AndroidJUnit4.class)
public class MainActivityTest {
    @Rule
    public ActivityScenarioRule<MainActivity> scenario = new ActivityScenarioRule<>(MainActivity.class);

    @Before
    public void setup() throws InterruptedException {
        // If the app has a logged-in session, log out for a fresh start
        try {
            Thread.sleep(8400);
            onView(withId(R.id.welcome)).check(matches(isDisplayed()));
        } catch (NoMatchingViewException e) {
            onView(withId(R.id.logout_button)).perform(click());
            Thread.sleep(8400);
        }
    }

    // Test the existence of "Welcome User" and the "Get Started" button after launch
    @Test
    public void testWelcomeUser() {
        onView(withText("Welcome to")).check(matches(isDisplayed()));
        onView(withId(R.id.welcome)).check(matches(isDisplayed()));
        onView(withText("My Educational App")).check(matches(isDisplayed()));
        onView(withId(R.id.my_educational_app)).check(matches(isDisplayed()));
        onView(withText("Get Started")).check(matches(isDisplayed()));
        onView(withId(R.id.get_started)).check(matches(isDisplayed()));
    }

    // Get Started button for transition from MainActivity to login screen
    @Test
    public void testGetStarted() {
        onView(withId(R.id.get_started)).check(matches(isDisplayed()));
        onView(withId(R.id.get_started)).perform(click());
        // Ensure that the login screen is displayed after clicking the "Get Started" button
        onView(withText("Forgot Password?")).check(matches(isDisplayed()));
        onView(withId(R.id.forgot_password)).check(matches(isDisplayed()));
        // Return from the login screen to the welcome screen
        Espresso.pressBack();
        onView(withId(R.id.welcome)).check(matches(isDisplayed()));
        onView(withId(R.id.get_started)).check(matches(isDisplayed()));
    }

    // Ensures that the app quits after clicking return button
    @Test
    public void testQuit() {
        assertThrows(NoActivityResumedException.class, Espresso::pressBack);
    }

    // When the phone screen orientation changes, the text boxes and buttons should remain existent
    @Test
    public void testRotate() {
        scenario.getScenario().onActivity(activity -> {
            activity.setRequestedOrientation(ActivityInfo.SCREEN_ORIENTATION_LANDSCAPE);
        });
        onView(withId(R.id.welcome)).check(matches(isDisplayed()));
        onView(withId(R.id.my_educational_app)).check(matches(isDisplayed()));
        onView(withId(R.id.get_started)).check(matches(isDisplayed()));
    }

    // Changing the rotation from landscape to portrait
    @Test
    public void testRotatePortrait() {
        scenario.getScenario().onActivity(activity -> {
            activity.setRequestedOrientation(ActivityInfo.SCREEN_ORIENTATION_LANDSCAPE);
        });
        scenario.getScenario().onActivity(activity -> {
            activity.setRequestedOrientation(ActivityInfo.SCREEN_ORIENTATION_PORTRAIT);
        });
        onView(withId(R.id.welcome)).check(matches(isDisplayed()));
        onView(withId(R.id.my_educational_app)).check(matches(isDisplayed()));
        onView(withId(R.id.get_started)).check(matches(isDisplayed()));
    }
}
