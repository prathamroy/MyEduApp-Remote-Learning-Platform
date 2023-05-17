package au.edu.anu.g2.myeducationalapp.ui;

import static androidx.test.espresso.Espresso.onView;
import static androidx.test.espresso.Espresso.pressBack;
import static androidx.test.espresso.action.ViewActions.click;
import static androidx.test.espresso.assertion.ViewAssertions.matches;
import static androidx.test.espresso.matcher.ViewMatchers.isDisplayed;
import static androidx.test.espresso.matcher.ViewMatchers.withId;

import android.content.pm.ActivityInfo;

import androidx.test.ext.junit.rules.ActivityScenarioRule;
import androidx.test.ext.junit.runners.AndroidJUnit4;

import org.junit.Before;
import org.junit.Rule;
import org.junit.Test;
import org.junit.runner.RunWith;

import au.edu.anu.g2.myeducationalapp.R;

@RunWith(AndroidJUnit4.class)
public class SearchUserActivityTest {
    @Rule
    public ActivityScenarioRule<SearchUserActivity> scenario = new ActivityScenarioRule<>(SearchUserActivity.class);

    @Before
    public void setup() throws InterruptedException {
        onView(withId(R.id.course_button)).perform(click());
        Thread.sleep(4000);
    }

    // Ensure all desired elements are displayed on the screen
    @Test
    public void testAllElementsDisplayed() {
        onView(withId(R.id.search_user_title)).check(matches(isDisplayed()));
        onView(withId(R.id.search_input)).check(matches(isDisplayed()));
        onView(withId(R.id.search_user_type)).check(matches(isDisplayed()));
        onView(withId(R.id.list_view)).check(matches(isDisplayed()));
    }

    // Ensure all desired elements are displayed on the screen in horizontal view
    @Test
    public void testAllElementsDisplayedHorizontal() {
        scenario.getScenario().onActivity(activity -> {
            activity.setRequestedOrientation(ActivityInfo.SCREEN_ORIENTATION_LANDSCAPE);
        });
        testAllElementsDisplayed();
    }

    // Instead of displaying the transition screen again, get directly to the dashboard when the back button is clicked
    @Test
    public void testBack() {
        pressBack();
        onView(withId(R.id.dashboard_title)).check(matches(isDisplayed()));
    }
}
