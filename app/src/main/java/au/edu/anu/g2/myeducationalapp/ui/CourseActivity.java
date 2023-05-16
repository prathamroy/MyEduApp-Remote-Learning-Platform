package au.edu.anu.g2.myeducationalapp.ui;

import android.os.Bundle;
import android.widget.ListView;

import androidx.annotation.Nullable;
import androidx.appcompat.app.AppCompatActivity;

import java.util.ArrayList;

import au.edu.anu.g2.myeducationalapp.R;
import au.edu.anu.g2.myeducationalapp.data.Course;

public class CourseActivity extends AppCompatActivity {
    @Override
    protected void onCreate(@Nullable Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_course);

        ListView enrolledCourses = findViewById(R.id.enrolled_courses);
        ArrayList<Course> enrolledCoursesList = new ArrayList<>();

    }
}
