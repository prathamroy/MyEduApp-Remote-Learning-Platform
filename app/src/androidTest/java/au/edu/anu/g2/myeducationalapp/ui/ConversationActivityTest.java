package au.edu.anu.g2.myeducationalapp.ui;

import static androidx.test.espresso.Espresso.onData;
import static androidx.test.espresso.Espresso.onView;
import static androidx.test.espresso.action.ViewActions.click;
import static androidx.test.espresso.action.ViewActions.replaceText;
import static androidx.test.espresso.assertion.ViewAssertions.matches;
import static androidx.test.espresso.matcher.ViewMatchers.isDisplayed;
import static androidx.test.espresso.matcher.ViewMatchers.withId;
import static androidx.test.espresso.matcher.ViewMatchers.withText;

import static org.hamcrest.CoreMatchers.anything;

import android.content.pm.ActivityInfo;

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
public class ConversationActivityTest {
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
        // Enter the direct message UI frontend
        onView(withText("Chat with Peers")).check(matches(isDisplayed()));
        onView(withId(R.id.p2p_button)).perform(click());
        Thread.sleep(4000);
        // Choose a user to start the conversation (also asserting the user list is not empty)
        onView(withId(R.id.userList)).check(matches(isDisplayed()));
        onData(anything())
                .inAdapterView(withId(R.id.userList))
                .atPosition(0)
                .perform(click());
    }

    // Ensure all desired elements are displayed on the screen
    @Test
    public void testAllElementsDisplayed() {
        onView(withId(R.id.receiver_user)).check(matches(isDisplayed()));
        onView(withId(R.id.recycler_view)).check(matches(isDisplayed()));
        onView(withId(R.id.send_button)).check(matches(isDisplayed()));
        onView(withId(R.id.sent_msg)).check(matches(isDisplayed()));
        onView(withId(R.id.info_button)).check(matches(isDisplayed()));
    }

    // Ensure all desired elements are displayed on the screen in horizontal view
    @Test
    public void testAllElementsDisplayedHorizontal() {
        scenario.getScenario().onActivity(activity -> {
            activity.setRequestedOrientation(ActivityInfo.SCREEN_ORIENTATION_LANDSCAPE);
        });
        testAllElementsDisplayed();
    }

    // When the info button is clicked, block and unblock buttons should be displayed
    @Test
    public void testBlockAndUnblock() {
        onView(withId(R.id.info_button)).perform(click());

        // Block button to be shown first
        try {
            block();
        } catch (NoMatchingViewException e0) {
            try {
                // Unblock button to be shown first
                unblock();
            } catch (NoMatchingViewException e1) {
                e1.printStackTrace();
            }
        }
    }

    // Check that the block button is displayed and click it
    public void block() {
        onView(withId(R.id.block_button)).check(matches(isDisplayed()));
        onView(withId(R.id.block_user_text)).check(matches(isDisplayed()));
        onView(withId(R.id.block_button)).perform(click());
    }

    // Check that the unblock button is displayed and click it
    public void unblock() {
        onView(withId(R.id.unblock_user)).check(matches(isDisplayed()));
        onView(withId(R.id.block_user_text)).check(matches(isDisplayed()));
        onView(withId(R.id.unblock_user)).perform(click());
    }
}
