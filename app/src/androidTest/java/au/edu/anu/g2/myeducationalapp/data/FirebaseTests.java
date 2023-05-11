package au.edu.anu.g2.myeducationalapp.data;

import static org.junit.Assert.assertFalse;

import androidx.test.ext.junit.runners.AndroidJUnit4;

import org.junit.Test;
import org.junit.runner.RunWith;

import au.edu.anu.g2.myeducationalapp.data.Course;

/* Ensures that the course codes and courses can be retrieved successfully */

@RunWith(AndroidJUnit4.class)
public class FirebaseTests {
    @Test
    public void testGetAll() {
        assertFalse(Course.getAllCourseCodes().isEmpty());
        assertFalse(Course.getAllCourses().isEmpty());
    }
}
