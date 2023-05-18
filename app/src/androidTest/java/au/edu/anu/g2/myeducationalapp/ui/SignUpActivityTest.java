package au.edu.anu.g2.myeducationalapp.ui;

import static androidx.test.espresso.Espresso.onView;
import static androidx.test.espresso.action.ViewActions.click;
import static androidx.test.espresso.action.ViewActions.replaceText;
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
    public ActivityScenarioRule<SignUpActivity> scenario = new ActivityScenarioRule<>(SignUpActivity.class);
    
    // Sign-up page displayed
    @Test
    public void testSignUpDisplayed() {
        // Ensure the sign-up page is displayed
        onView(withId(R.id.signup_email)).check(matches(isDisplayed()));
        onView(withId(R.id.signup_password)).check(matches(isDisplayed()));
        onView(withId(R.id.signup_first_name)).check(matches(isDisplayed()));
        onView(withId(R.id.signup_last_name)).check(matches(isDisplayed()));
        onView(withId(R.id.signup_tel)).check(matches(isDisplayed()));
        onView(withId(R.id.signup_button)).check(matches(isDisplayed()));
    }

    // Sign-up invalid with registered email address
    @Test
    public void testRegisteredEmailAddress() {
        testSignUpDisplayed();

        // Sign up with a registered email address
        onView(withId(R.id.signup_email)).perform(replaceText("comp2100@anu.edu.au"));
        onView(withId(R.id.signup_email)).perform(replaceText("12345678"));
        onView(withId(R.id.signup_first_name)).perform(replaceText("Ethan"));
        onView(withId(R.id.signup_last_name)).perform(replaceText("Reynolds"));
        onView(withId(R.id.signup_tel)).perform(replaceText("0412345678"));
        onView(withId(R.id.signup_button)).perform(click());

        // The app should remain on the sign-up page
        onView(withId(R.id.signup_title)).check(matches(isDisplayed()));
    }

    // Sign-up unsuccessful with invalid email address
    @Test
    public void testInvalidEmailAddress() {
        testSignUpDisplayed();

        // Sign up with a registered email address
        onView(withId(R.id.signup_email)).perform(replaceText("abc"));
        onView(withId(R.id.signup_email)).perform(replaceText("12345678"));
        onView(withId(R.id.signup_button)).perform(click());

        // The app should remain on the sign-up page
        onView(withId(R.id.signup_title)).check(matches(isDisplayed()));
    }

    @Test
    public void testInvalidPassword() {
        testSignUpDisplayed();

        // Sign up with a registered email address
        onView(withId(R.id.signup_email)).perform(replaceText("testSignUp@anu.edu.au"));
        onView(withId(R.id.signup_email)).perform(replaceText("1234567"));
        onView(withId(R.id.signup_first_name)).perform(replaceText("Ethan"));
        onView(withId(R.id.signup_last_name)).perform(replaceText("Reynolds"));
        onView(withId(R.id.signup_tel)).perform(replaceText("0412345678"));
        onView(withId(R.id.signup_button)).perform(click());

        // The app should remain on the sign-up page
        onView(withId(R.id.signup_title)).check(matches(isDisplayed()));
    }

    @Test
    public void testInvalidTelephone() {
        testSignUpDisplayed();

        // Sign up with a registered email address
        onView(withId(R.id.signup_email)).perform(replaceText("testSignUp@anu.edu.au"));
        onView(withId(R.id.signup_email)).perform(replaceText("12345678"));
        onView(withId(R.id.signup_first_name)).perform(replaceText("Ethan"));
        onView(withId(R.id.signup_last_name)).perform(replaceText("Reynolds"));
        onView(withId(R.id.signup_tel)).perform(replaceText("0312345678"));
        onView(withId(R.id.signup_button)).perform(click());

        // The app should remain on the sign-up page
        onView(withId(R.id.signup_title)).check(matches(isDisplayed()));
    }

//    // Return to login activity after returning
//    @Test
//    public void testReturnToLogin() {
//        testSignUpDisplayed();
//        onView(withId(R.id.login_redirect_text)).check(matches(isDisplayed()));
//        onView(withId(R.id.login_redirect_text)).perform(click());
//        // The app should redirect to the login screen
//        onView(withId(R.id.sign_up_redirect_text)).check(matches(isDisplayed()));
//    }
}
