package au.edu.anu.g2.myeducationalapp.ui;

import androidx.appcompat.app.AppCompatActivity;

import android.os.Bundle;
import android.widget.TextView;

import au.edu.anu.g2.myeducationalapp.R;
import au.edu.anu.g2.myeducationalapp.data.Course;

public class CourseDetailsActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_course_details);

//        Course course = getIntent().getSerializableExtra("chosen_course", Course.class);
//        TextView courseCode = findViewById(R.id.course_code);
//        TextView courseName = findViewById(R.id.course_name);
//        TextView discipline = findViewById(R.id.discipline);
//
//        courseCode.setText(course.getCode());
//        courseName.setText(course.getName());
//        discipline.setText(String.valueOf(course.getDiscipline()));
    }
}
