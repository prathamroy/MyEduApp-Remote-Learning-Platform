package au.edu.anu.g2.myeducationalapp.ui;

import android.os.Bundle;
import android.widget.ArrayAdapter;
import android.widget.ListView;

import androidx.annotation.Nullable;
import androidx.appcompat.app.AppCompatActivity;

import org.json.JSONException;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

import au.edu.anu.g2.myeducationalapp.R;
import au.edu.anu.g2.myeducationalapp.data.Course;

public class ClassTestActivity extends AppCompatActivity {
    @Override
    protected void onCreate(@Nullable Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_class_test);

        ListView classList = findViewById(R.id.class_test_list);
        ArrayList<Course> array = new ArrayList<>();

        try {
            List<String> courseCodes = Course.getAllCourseCodes(getApplicationContext());
            for (String c : courseCodes) {
                Course course = Course.getCourse(c, getApplicationContext());
                array.add(course);
                if (array.size() >= 10) {
                    break;
                }
            }
        } catch (IOException | JSONException e) {
            throw new RuntimeException(e);
        }

        ArrayAdapter<Course> adapter = new ArrayAdapter<>(this, android.R.layout.simple_list_item_1, array) {

        };

        classList.setAdapter(adapter);
    }
}
