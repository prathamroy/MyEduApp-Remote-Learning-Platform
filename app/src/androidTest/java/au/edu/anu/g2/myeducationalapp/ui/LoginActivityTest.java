package au.edu.anu.g2.myeducationalapp.ui;

import static androidx.test.espresso.Espresso.onView;
import static androidx.test.espresso.action.ViewActions.*;
import static androidx.test.espresso.assertion.ViewAssertions.matches;
import static androidx.test.espresso.matcher.ViewMatchers.*;
import androidx.test.espresso.NoMatchingViewException;
import androidx.test.espresso.matcher.ViewMatchers;
import androidx.test.ext.junit.rules.ActivityScenarioRule;
import androidx.test.ext.junit.runners.AndroidJUnit4;
import org.junit.*;
import org.junit.runner.RunWith;

import au.edu.anu.g2.myeducationalapp.MainActivity;
import au.edu.anu.g2.myeducationalapp.R;

@RunWith(AndroidJUnit4.class)
public class LoginActivityTest {
    @Rule
    public ActivityScenarioRule<MainActivity> scenario = new ActivityScenarioRule<>(MainActivity.class);

    @Before
    public void setup() throws InterruptedException {
        // If the app has a logged-in session, log out for a fresh start
        try {
            Thread.sleep(8400);
            onView(ViewMatchers.withId(R.id.get_started)).check(matches(isDisplayed()));
        } catch (NoMatchingViewException e) {
            onView(withId(R.id.logout_button)).perform(click());
            Thread.sleep(8400);
        }
        // Launch the login screen
        onView(withId(R.id.get_started)).perform(click());
    }

    // Valid login with COMP2100
    @Test
    public void testValidLogin() {
        onView(withId(R.id.login_email)).perform(replaceText("comp2100@anu.edu.au"));
        onView(withId(R.id.login_password)).perform(replaceText("comp2100"));
        onView(withId(R.id.login_button)).perform(click());

        // Ensure that the user's email address is displayed in DashboardActivity
        onView(withText("comp2100@anu.edu.au")).check(matches(isDisplayed()));
    }

    // Invalid login with registered COMP2100 email address but incorrect password
    @Test
    public void testInvalidLoginANU() {
        onView(withId(R.id.login_email)).perform(typeText("comp2100@anu.edu.au"));
        onView(withId(R.id.login_password)).perform(typeText("12345678"));
        onView(withId(R.id.login_button)).perform(click());

        // Ensure that the login is unsuccessful and that the app stays on the login page
        onView(withId(R.id.login_email)).check(matches(isDisplayed()));
        onView(withId(R.id.login_password)).check(matches(isDisplayed()));
    }

    // Invalid login with unregistered Gmail address
    @Test
    public void testInvalidLoginGmail() {
        onView(withId(R.id.login_email)).perform(typeText("hello@gmail.com"));
        onView(withId(R.id.login_password)).perform(typeText("12345678"));
        onView(withId(R.id.login_button)).perform(click());

        // Ensure that the login is unsuccessful and that the app stays on the login page
        onView(withId(R.id.login_email)).check(matches(isDisplayed()));
        onView(withId(R.id.login_password)).check(matches(isDisplayed()));
        onView(withId(R.id.login_button)).check(matches(isDisplayed()));
    }

    // Login attempts with invalid email address: empty string
    @Test
    public void testInvalidEmptyEmailAddress() {
        // Empty email address
        onView(withId(R.id.login_email)).perform(typeText(""));
        onView(withId(R.id.login_password)).perform(typeText("12345678"));
        onView(withId(R.id.login_button)).perform(click());

        // Ensure that the login is unsuccessful and that the app stays on the login page
        onView(withId(R.id.login_email)).check(matches(isDisplayed()));
        onView(withId(R.id.login_password)).check(matches(isDisplayed()));
        onView(withId(R.id.login_button)).check(matches(isDisplayed()));
    }

    // Login attempts with invalid email address: not ending with anu.edu.au or gmail.com
    @Test
    public void testInvalidEmailAddress() {
        // Empty email address
        onView(withId(R.id.login_email)).perform(typeText("abc"));
        onView(withId(R.id.login_password)).perform(typeText("12345678"));
        onView(withId(R.id.login_button)).perform(click());

        // Ensure that the login is unsuccessful and that the app stays on the login page
        onView(withId(R.id.login_email)).check(matches(isDisplayed()));
        onView(withId(R.id.login_password)).check(matches(isDisplayed()));
        onView(withId(R.id.login_button)).check(matches(isDisplayed()));
    }
}
