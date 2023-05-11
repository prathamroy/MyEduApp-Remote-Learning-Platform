package au.edu.anu.g2.myeducationalapp.ui;

import static androidx.test.espresso.Espresso.onView;
import static androidx.test.espresso.action.ViewActions.click;
import static androidx.test.espresso.action.ViewActions.typeText;
import static androidx.test.espresso.assertion.ViewAssertions.matches;
import static androidx.test.espresso.matcher.ViewMatchers.assertThat;
import static androidx.test.espresso.matcher.ViewMatchers.isDisplayed;
import static androidx.test.espresso.matcher.ViewMatchers.withId;
import static androidx.test.espresso.matcher.ViewMatchers.withText;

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
public class SignUpActivityTest {
    @Rule
    public ActivityScenarioRule<MainActivity> scenario = new ActivityScenarioRule<>(MainActivity.class);

    @Before
    public void setup() throws InterruptedException {
        // If the app has a logged-in session, log out for a fresh start
        try {
            Thread.sleep(8400);
            onView(withText("Get Started")).check(matches(isDisplayed()));
        } catch (NoMatchingViewException e) {
            onView(ViewMatchers.withId(R.id.logout_button)).perform(click());
            Thread.sleep(8400);
        }
        // Click the "Get Started" button to get to LoginActivity
        onView(withId(R.id.get_started)).perform(click());
        // Click the "Sign up" button to get to SignUpActivity
        onView(withId(R.id.sign_up_redirect_text)).perform(click());
    }

    // Sign-up page displayed
    @Test
    public void testSignUpDisplayed() {
        // Ensure the sign-up page is displayed
        onView(withId(R.id.signup_email)).check(matches(isDisplayed()));
        onView(withId(R.id.signup_password)).check(matches(isDisplayed()));
        onView(withId(R.id.signup_button)).check(matches(isDisplayed()));
    }

    // Sign-up invalid with registered email address
    @Test
    public void testRegisteredEmailAddress() {
        testSignUpDisplayed();

        // Sign up with a registered email address
        onView(withId(R.id.signup_email)).perform(typeText("comp2100@anu.edu.au"));
        onView(withId(R.id.signup_email)).perform(typeText("12345678"));
        onView(withId(R.id.signup_button)).perform(click());

        // The app should remain on the sign-up page
        onView(withId(R.id.signup_email)).check(matches(isDisplayed()));
        onView(withId(R.id.signup_password)).check(matches(isDisplayed()));
        onView(withId(R.id.signup_button)).check(matches(isDisplayed()));
    }

    // Sign-up unsuccessful with invalid email address
    @Test
    public void testInvalidEmailAddress() {
        testSignUpDisplayed();

        // Sign up with a registered email address
        onView(withId(R.id.signup_email)).perform(typeText("abc"));
        onView(withId(R.id.signup_email)).perform(typeText("12345678"));
        onView(withId(R.id.signup_button)).perform(click());

        // The app should remain on the sign-up page
        onView(withId(R.id.signup_email)).check(matches(isDisplayed()));
        onView(withId(R.id.signup_password)).check(matches(isDisplayed()));
        onView(withId(R.id.signup_button)).check(matches(isDisplayed()));
    }

    // Return to login activity after returning
    @Test
    public void testReturnToLogin() {
        testSignUpDisplayed();
        onView(withId(R.id.login_redirect_text)).check(matches(isDisplayed()));
        onView(withId(R.id.login_redirect_text)).perform(click());
        // The app should redirect to the login screen
        onView(withId(R.id.sign_up_redirect_text)).check(matches(isDisplayed()));
    }
}
