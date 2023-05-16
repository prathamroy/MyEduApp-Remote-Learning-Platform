package au.edu.anu.g2.myeducationalapp.ui;

import androidx.appcompat.app.AppCompatActivity;

import android.os.Bundle;
import android.widget.TextView;

import au.edu.anu.g2.myeducationalapp.R;
import au.edu.anu.g2.myeducationalapp.data.Course;

public class CourseDetailsActivity extends AppCompatActivity {
    private TextView courseCode, courseName, discipline, creditPoints, term, offeredBy, convener, url;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_course_details);

        Course course = getIntent().getSerializableExtra("chosen_course", Course.class);
        courseCode = findViewById(R.id.course_code);
        courseName = findViewById(R.id.course_name);
        discipline = findViewById(R.id.discipline);
        creditPoints = findViewById(R.id.credit_points);
        term = findViewById(R.id.term);
        offeredBy = findViewById(R.id.offered_by);
        convener = findViewById(R.id.convener);
        url = findViewById(R.id.url);

        setInfo(courseCode, course.getCode());
        setInfo(courseName, course.getName());
        setInfo(discipline, String.valueOf(course.getDiscipline()));
        setInfo(creditPoints, String.valueOf(course.getCreditPoints()));
        setInfo(term, course.getTerm());
        setInfo(offeredBy, course.getCollege());
        setInfo(convener, course.getCourseConvener());
        setInfo(url, course.getUrl());
    }

    private void setInfo(TextView view, String item) {
        try {
            view.setText(item);
        } catch (Exception e) {
            view.setText("");
        }
    }
}
