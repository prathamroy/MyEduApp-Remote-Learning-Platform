package au.edu.anu.g2.myeducationalapp.ui;

import static androidx.test.espresso.Espresso.onView;
import static androidx.test.espresso.assertion.ViewAssertions.matches;
import static androidx.test.espresso.matcher.ViewMatchers.isDisplayed;
import static androidx.test.espresso.matcher.ViewMatchers.withId;
import static androidx.test.espresso.matcher.ViewMatchers.withText;

import static org.junit.Assert.assertThrows;

import android.content.pm.ActivityInfo;

import androidx.test.espresso.Espresso;
import androidx.test.espresso.NoActivityResumedException;
import androidx.test.ext.junit.rules.ActivityScenarioRule;
import androidx.test.ext.junit.runners.AndroidJUnit4;

import org.junit.Rule;
import org.junit.Test;
import org.junit.runner.RunWith;

import au.edu.anu.g2.myeducationalapp.R;

@RunWith(AndroidJUnit4.class)
public class DashboardActivityTest {
    @Rule
    public ActivityScenarioRule<DashboardActivity> scenario = new ActivityScenarioRule<>(DashboardActivity.class);

    // Ensure all desired elements are displayed on the screen
    @Test
    public void testAllElementsDisplayed() {
        // Ensure the title is displayed
        onView(withText("Welcome to MyEduApp")).check(matches(isDisplayed()));
        // Ensure the subtitle is shown and replaced with the current user's email address
        onView(withId(R.id.current_user)).check(matches(isDisplayed()));

        // Four images as buttons
        onView(withId(R.id.student_button)).check(matches(isDisplayed()));
        onView(withId(R.id.course_button)).check(matches(isDisplayed()));
        onView(withId(R.id.search_button)).check(matches(isDisplayed()));
        onView(withId(R.id.p2p_button)).check(matches(isDisplayed()));

        // Text under the buttons
        onView(withText("Your Profile")).check(matches(isDisplayed()));
        onView(withText("Course Info")).check(matches(isDisplayed()));
        onView(withText("Chat with Peers")).check(matches(isDisplayed()));
        onView(withText("Search")).check(matches(isDisplayed()));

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
