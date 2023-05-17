package au.edu.anu.g2.myeducationalapp.ui.transition;

import static androidx.test.espresso.Espresso.onView;
import static androidx.test.espresso.Espresso.pressBack;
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
import au.edu.anu.g2.myeducationalapp.ui.DashboardActivity;

@RunWith(AndroidJUnit4.class)
public class DirectMessageTransitionActivityTest {
    @Rule
    public ActivityScenarioRule<DashboardActivity> scenario = new ActivityScenarioRule<>(DashboardActivity.class);

    // Ensure that the splash screen animation is displayed
    @Test
    public void testTransitionDisplayed() {
        onView(withId(R.id.p2p_button)).perform(click());
        onView(withId(R.id.student_animation)).check(matches(isDisplayed()));
    }

    // Ensure that the screen transitions to the activity automatically
    @Test
    public void testAutoTransitionToActivity() throws InterruptedException {
        testTransitionDisplayed();
        scenario.getScenario().onActivity(activity -> {
            activity.setRequestedOrientation(ActivityInfo.SCREEN_ORIENTATION_LANDSCAPE);
        });
        scenario.getScenario().onActivity(activity -> {
            activity.setRequestedOrientation(ActivityInfo.SCREEN_ORIENTATION_PORTRAIT);
        });
        Thread.sleep(5000);
        onView(withId(R.id.chat_with_peers_title)).check(matches(isDisplayed()));
    }

    // When the user clicks back, return to DashboardActivity and not to DirectMessageActivity
    @Test
    public void testReturnToDashboard() throws InterruptedException {
        testTransitionDisplayed();
        pressBack();
        Thread.sleep(5000);
        onView(withId(R.id.dashboard_title)).check(matches(isDisplayed()));
    }
}
