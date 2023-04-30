package au.edu.anu.g2.myeducationalapp;

import static androidx.test.espresso.Espresso.*;
import static androidx.test.espresso.action.ViewActions.*;
import static androidx.test.espresso.assertion.ViewAssertions.*;
import static androidx.test.espresso.matcher.ViewMatchers.*;
import static org.hamcrest.CoreMatchers.instanceOf;
import androidx.test.core.app.ActivityScenario;
import androidx.test.espresso.NoMatchingViewException;
import androidx.test.ext.junit.rules.ActivityScenarioRule;
import androidx.test.ext.junit.runners.AndroidJUnit4;
import org.junit.*;
import org.junit.runner.RunWith;

@RunWith(AndroidJUnit4.class)
public class MainActivityTest {
    @Rule
    public ActivityScenarioRule<MainActivity> activityRule = new ActivityScenarioRule<>(MainActivity.class);

    @Before
    public void setUp() throws InterruptedException {
        try {
            Thread.sleep(8400);
            onView(withText("Welcome")).check(matches(isDisplayed()));
        } catch (NoMatchingViewException e) {
            onView(withId(R.id.logout_button)).perform(click());
        }
    }

    // Test the existence of "Welcome User" after launch
    @Test
    public void testWelcomeUser() throws InterruptedException {
        onView(withText("Welcome")).check(matches(isDisplayed()));
        onView(withText("User")).check(matches(isDisplayed()));
    }

    // Get Started button for transition from MainActivity to login screen
    @Test
    public void testGetStarted() throws InterruptedException {
        Thread.sleep(8400);
        onView(withId(R.id.getStarted)).perform(click());
        try (ActivityScenario<LoginActivity> activityScenario = ActivityScenario.launch(LoginActivity.class)) {
            activityScenario.onActivity(activity -> assertThat(activity, instanceOf(LoginActivity.class)));
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
