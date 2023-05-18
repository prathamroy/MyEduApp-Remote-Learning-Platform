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
public class CourseDetailsActivityTest {
    @Rule
    public ActivityScenarioRule<CourseDetailsActivity> scenario = new ActivityScenarioRule<>(CourseDetailsActivity.class);

    // Ensure all desired elements are displayed on the screen
    @Test
    public void testAllElementsDisplayed() {
        int[] elements = new int[]{
                R.id.course_details_title, R.id.course_details_subtitle,
                R.id.course_name_title, R.id.course_name,
                R.id.discipline_title, R.id.discipline,
                R.id.credit_points_title, R.id.credit_points,
                R.id.offered_by_title, R.id.offered_by,
                R.id.convener_title, R.id.convener,
                R.id.url_title, R.id.url, R.id.enrol_button
        };

        for (int element : elements) {
            onView(withId(element)).check(matches(isDisplayed()));
        }
    }

    // Ensure all desired elements are displayed on the screen in horizontal view
    @Test
    public void testAllElementsDisplayedHorizontal() {
        scenario.getScenario().onActivity(activity -> {
            activity.setRequestedOrientation(ActivityInfo.SCREEN_ORIENTATION_LANDSCAPE);
        });
        testAllElementsDisplayed();
    }
}
