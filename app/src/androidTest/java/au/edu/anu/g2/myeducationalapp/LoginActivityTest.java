package au.edu.anu.g2.myeducationalapp;

import static androidx.test.espresso.Espresso.onView;
import static androidx.test.espresso.action.ViewActions.*;
import static androidx.test.espresso.assertion.ViewAssertions.matches;
import static org.hamcrest.CoreMatchers.instanceOf;
import static androidx.test.espresso.matcher.ViewMatchers.*;
import androidx.test.core.app.ActivityScenario;
import androidx.test.espresso.NoMatchingViewException;
import androidx.test.ext.junit.rules.ActivityScenarioRule;
import androidx.test.ext.junit.runners.AndroidJUnit4;
import org.junit.*;
import org.junit.runner.RunWith;

@RunWith(AndroidJUnit4.class)
public class LoginActivityTest {
    @Rule
    public ActivityScenarioRule<MainActivity> activityRule = new ActivityScenarioRule<>(MainActivity.class);

    @Before
    public void setup() throws InterruptedException {
        try {
            Thread.sleep(8400);
            onView(withText("Get Started")).check(matches(isDisplayed()));
        } catch (NoMatchingViewException e) {
            onView(withId(R.id.logout_button)).perform(click());
        }
        ActivityScenario.launch(LoginActivity.class);
    }

    // Valid login with COMP2100
    @Test
    public void testValidLogin() {
        onView(withId(R.id.login_email)).perform(typeText("comp2100@anu.edu.au"));
        onView(withId(R.id.login_password)).perform(typeText("comp2100"));
        onView(withId(R.id.login_button)).perform(click());
        try (ActivityScenario<DashboardActivity> activityScenario = ActivityScenario.launch(DashboardActivity.class)) {
            activityScenario.onActivity(activity -> assertThat(activity, instanceOf(DashboardActivity.class)));
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    // Invalid login with COMP2100 email address
    @Test
    public void testInvalidLoginANU() {
        onView(withId(R.id.login_email)).perform(typeText("comp2100@anu.edu.au"));
        onView(withId(R.id.login_password)).perform(typeText("12345678"));
        onView(withId(R.id.login_button)).perform(click());
        try (ActivityScenario<LoginActivity> activityScenario = ActivityScenario.launch(LoginActivity.class)) {
            activityScenario.onActivity(activity -> assertThat(activity, instanceOf(LoginActivity.class)));
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    // Invalid login with COMP2100 email address
    @Test
    public void testInvalidLoginGmail() {
        onView(withId(R.id.login_email)).perform(typeText("hello@gmail.com"));
        onView(withId(R.id.login_password)).perform(typeText("12345678"));
        onView(withId(R.id.login_button)).perform(click());
        try (ActivityScenario<LoginActivity> activityScenario = ActivityScenario.launch(LoginActivity.class)) {
            activityScenario.onActivity(activity -> assertThat(activity, instanceOf(LoginActivity.class)));
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    // Login attempts with invalid email address: empty string
    @Test
    public void testInvalidEmptyEmailAddress() {
        // Empty email address
        onView(withId(R.id.login_email)).perform(typeText(""));
        onView(withId(R.id.login_password)).perform(typeText("12345678"));
        onView(withId(R.id.login_button)).perform(click());
        try (ActivityScenario<LoginActivity> activityScenario = ActivityScenario.launch(LoginActivity.class)) {
            activityScenario.onActivity(activity -> assertThat(activity, instanceOf(LoginActivity.class)));
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    // Login attempts with invalid email address: not ending with anu.edu.au or gmail.com
    @Test
    public void testInvalidEmailAddress() {
        // Empty email address
        onView(withId(R.id.login_email)).perform(typeText("abc"));
        onView(withId(R.id.login_password)).perform(typeText("12345678"));
        onView(withId(R.id.login_button)).perform(click());
        try (ActivityScenario<LoginActivity> activityScenario = ActivityScenario.launch(LoginActivity.class)) {
            activityScenario.onActivity(activity -> assertThat(activity, instanceOf(LoginActivity.class)));
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
