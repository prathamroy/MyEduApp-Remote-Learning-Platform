package au.edu.anu.g2.myeducationalapp.ui;

import static androidx.test.espresso.Espresso.onView;
import static androidx.test.espresso.action.ViewActions.click;
import static androidx.test.espresso.action.ViewActions.replaceText;
import static androidx.test.espresso.assertion.ViewAssertions.matches;
import static androidx.test.espresso.matcher.ViewMatchers.isDisplayed;
import static androidx.test.espresso.matcher.ViewMatchers.withId;
import static androidx.test.espresso.matcher.ViewMatchers.withText;

import static org.junit.Assert.assertThrows;

import android.content.pm.ActivityInfo;

import androidx.test.espresso.Espresso;
import androidx.test.espresso.NoActivityResumedException;
import androidx.test.espresso.NoMatchingViewException;
import androidx.test.espresso.matcher.ViewMatchers;
import androidx.test.ext.junit.rules.ActivityScenarioRule;
import androidx.test.ext.junit.runners.AndroidJUnit4;

import org.junit.Before;
import org.junit.Rule;
import org.junit.Test;
import org.junit.runner.RunWith;

import au.edu.anu.g2.myeducationalapp.MainActivity;
import au.edu.anu.g2.myeducationalapp.R;

@RunWith(AndroidJUnit4.class)
public class DashboardActivityTest {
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
        // Login with COMP2100 account credentials
        onView(withId(R.id.login_email)).perform(replaceText("comp2100@anu.edu.au"));
        onView(withId(R.id.login_password)).perform(replaceText("comp2100"));
        onView(withId(R.id.login_button)).perform(click());
        Thread.sleep(1000);
    }

    // Ensure all desired elements are displayed on the screen
    @Test
    public void testAllElementsDisplayed() {
        // Ensure the title is displayed
        onView(withText("Welcome to MyEduApp")).check(matches(isDisplayed()));
        // Ensure the subtitle is shown and replaced with the current user's email address
        onView(withId(R.id.current_user)).check(matches(isDisplayed()));
        onView(withText("comp2100@anu.edu.au")).check(matches(isDisplayed()));

        // Four images as buttons
        onView(withId(R.id.student_button)).check(matches(isDisplayed()));
        onView(withId(R.id.course_button)).check(matches(isDisplayed()));
        onView(withId(R.id.search_button)).check(matches(isDisplayed()));
        onView(withId(R.id.p2p_button)).check(matches(isDisplayed()));

        // Text under the buttons
        onView(withId(R.id.student_text)).check(matches(isDisplayed()));
        onView(withId(R.id.course_text)).check(matches(isDisplayed()));
        onView(withId(R.id.search_text)).check(matches(isDisplayed()));
        onView(withId(R.id.p2p_text)).check(matches(isDisplayed()));

        // Log out button
        onView(withId(R.id.logout_button));
    }

    // Ensure all desired elements are displayed on the screen in horizontal view
    @Test
    public void testAllElementsDisplayedHorizontal() {
        scenario.getScenario().onActivity(activity -> {
            activity.setRequestedOrientation(ActivityInfo.SCREEN_ORIENTATION_LANDSCAPE);
        });
        testAllElementsDisplayed();
    }

    // Ensure that the app quits instead of getting back to MainActivity by pressing the back button
    @Test
    public void testBackButton() {
        assertThrows(NoActivityResumedException.class, Espresso::pressBack);
    }
}
