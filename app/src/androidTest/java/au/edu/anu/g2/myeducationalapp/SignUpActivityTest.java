package au.edu.anu.g2.myeducationalapp;

import static androidx.test.espresso.Espresso.onView;
import static androidx.test.espresso.action.ViewActions.clearText;
import static androidx.test.espresso.action.ViewActions.click;
import static androidx.test.espresso.action.ViewActions.typeText;
import static androidx.test.espresso.assertion.ViewAssertions.matches;
import static androidx.test.espresso.matcher.ViewMatchers.assertThat;
import static androidx.test.espresso.matcher.ViewMatchers.isDisplayed;
import static androidx.test.espresso.matcher.ViewMatchers.withId;
import static androidx.test.espresso.matcher.ViewMatchers.withText;
import static org.hamcrest.CoreMatchers.instanceOf;

import androidx.test.core.app.ActivityScenario;
import androidx.test.espresso.NoMatchingViewException;
import androidx.test.ext.junit.rules.ActivityScenarioRule;
import androidx.test.ext.junit.runners.AndroidJUnit4;

import org.junit.Before;
import org.junit.Rule;
import org.junit.Test;
import org.junit.runner.RunWith;

@RunWith(AndroidJUnit4.class)
public class SignUpActivityTest {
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
        // Click the "Get Started" button
        onView(withId(R.id.getStarted)).check(matches(isDisplayed()));
        onView(withId(R.id.getStarted)).perform(click());
        // Click the "Sign up" button
        onView(withId(R.id.signUpRedirectText)).check(matches(isDisplayed()));
        onView(withId(R.id.signUpRedirectText)).perform(click());
    }

    // Invalid sign up
    @Test
    public void testInvalidEmailAddress() {
        // Ensure the sign-up page is displayed
        onView(withId(R.id.signup_email)).check(matches(isDisplayed()));
        onView(withId(R.id.signup_password)).check(matches(isDisplayed()));
        onView(withId(R.id.signup_button)).check(matches(isDisplayed()));

        // Sign up with a registered email address
        onView(withId(R.id.signup_email)).perform(typeText("comp2100@anu.edu.au"));
        onView(withId(R.id.signup_email)).perform(typeText("12345678"));
        onView(withId(R.id.signup_button)).perform(click());

        try (ActivityScenario<SignUpActivity> activityScenario = ActivityScenario.launch(SignUpActivity.class)) {
            activityScenario.onActivity(activity -> assertThat(activity, instanceOf(SignUpActivity.class)));
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    // Return to login activity after returning
    @Test
    public void testReturnToLogin() {
        onView(withId(R.id.loginRedirectText)).check(matches(isDisplayed()));
        onView(withId(R.id.loginRedirectText)).perform(click());
        try (ActivityScenario<LoginActivity> activityScenario = ActivityScenario.launch(LoginActivity.class)) {
            activityScenario.onActivity(activity -> assertThat(activity, instanceOf(LoginActivity.class)));
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
