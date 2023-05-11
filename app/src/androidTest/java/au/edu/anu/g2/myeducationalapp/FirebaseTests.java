package au.edu.anu.g2.myeducationalapp;

import static org.junit.Assert.assertEquals;

import androidx.test.ext.junit.runners.AndroidJUnit4;

import org.junit.Test;
import org.junit.runner.RunWith;

import au.edu.anu.g2.myeducationalapp.data.Course;

@RunWith(AndroidJUnit4.class)
public class FirebaseTests {
    @Test
    public void testGetAll() {
        assertEquals(Course.getAllCourseCodes().isEmpty(), false);
        assertEquals(Course.getAllCourses().isEmpty(), false);
    }
}
