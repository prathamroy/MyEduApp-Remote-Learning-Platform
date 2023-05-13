package au.edu.anu.g2.myeducationalapp.ui;

import android.content.Intent;
import android.os.Bundle;
import android.text.Editable;
import android.text.TextWatcher;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ListView;
import android.widget.Spinner;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.appcompat.app.AppCompatActivity;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import au.edu.anu.g2.myeducationalapp.data.User;
import au.edu.anu.g2.myeducationalapp.iterator.RedBlackTreeIterator;
import au.edu.anu.g2.myeducationalapp.R;
import au.edu.anu.g2.myeducationalapp.login.LoginSystem;
import au.edu.anu.g2.myeducationalapp.search.CourseSearchEngine;
import au.edu.anu.g2.myeducationalapp.search.TreeSearchEngine;
import au.edu.anu.g2.myeducationalapp.data.Course;

public class SearchCourseActivity extends AppCompatActivity {
    private CourseSearchEngine engine;
    private EditText searchPrompt;
    private ListView searchResults;
//    private Spinner searchType;
    private ArrayList<Course> searchResultsArray;
    private ArrayAdapter<Course> adapter;

    @Override
    protected void onCreate(@Nullable Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_search_course);
        final LoginSystem loginSystem = LoginSystem.getLoginSystem(getApplicationContext());
        engine = CourseSearchEngine.getInstance();
//        searchType = findViewById(R.id.search_course_type);
        final String[] selectedOption = new String[1];
        
        ArrayAdapter<CharSequence> typeAdapter = ArrayAdapter.createFromResource(this, R.array.search_course_type, android.R.layout.simple_spinner_item);
        typeAdapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
//        searchType.setAdapter(typeAdapter);
//        searchType.setOnItemSelectedListener(new AdapterView.OnItemSelectedListener() {
//            @Override
//            public void onItemSelected(AdapterView<?> parent, View view, int position, long id) {
//                selectedOption[0] = parent.getItemAtPosition(position).toString();
//            }
//
//            @Override
//            public void onNothingSelected(AdapterView<?> parent) {}
//        });

        List<Course> courses = new ArrayList<>();
        courses.add(new Course("Software Design Methodologies", "COMP", "2100", 6));
        courses.add(new Course("Computer Organisation and Program Execution", "COMP", "2300", 6));
        courses.add(new Course("Data Management, Analysis and Security", "COMP", "2420", 6));
        courses.add(new Course("Statistical Machine Learning", "COMP", "4670", 6));
        courses.add(new Course("Discrete Mathematical Models", "MATH", "1005", 6));
        courses.add(new Course("Advanced Mathematical and Applications 1", "MATH", "1116", 6));
        courses.add(new Course("Social Psychology", "PSYC", "2001", 6));
        engine.reset();

        Map<String, Course> courseMap = new HashMap<>();
        for (Course c : courses) {
            String key = c.getDiscipline() + c.getCode();
            courseMap.put(key, c);
            engine.insert(key);
        }


//        for (String course : new String[]{
//                "COMP1100", "COMP1130", "COMP2100",
//                "MATH1115", "MATH1116", "MATH2222",
//                "PSYC1003", "PSYC1004", "PSYC2001"}) {
//            engine.insert(course);
//        }

//        for (String code : Course.getAllCourseCodes()) {
//            Course course = Course.getCourse(code, null);
//            engine.insert(course.getName());
//        }

        searchPrompt = findViewById(R.id.search_prompt);
        searchResults = findViewById(R.id.search_results);

        searchResultsArray = new ArrayList<>();
        RedBlackTreeIterator<String> it = engine.search("");
        while (it.hasNext()) {
            searchResultsArray.add(courseMap.get(it.next()));
        }

        adapter = new ArrayAdapter<>(this, android.R.layout.simple_list_item_1, searchResultsArray) {
            @NonNull
            @Override
            public View getView(int position, @Nullable View convertView, @NonNull ViewGroup parent) {
                if (convertView == null) {
                    convertView = LayoutInflater.from(getContext())
                            .inflate(R.layout.list_item_course_search, parent, false);
                }

                TextView courseCodeText = convertView.findViewById(R.id.course_code_text);
                TextView courseNameText = convertView.findViewById(R.id.course_name_text);
                Button deleteButton = convertView.findViewById(R.id.list_item_delete_button);

                // Allow only the admin to remove users
                deleteButton.setVisibility(View.GONE);
                if (loginSystem.getCurrentUserID(getApplicationContext()).equals("admin@gmail.com")) {
                    deleteButton.setVisibility(View.VISIBLE);
                }

                Course course = getItem(position);
                String courseCode = course.getDiscipline() + course.getCode();
                courseCodeText.setText(courseCode);
                courseNameText.setText(course.getName());

                deleteButton.setOnClickListener(v -> {
                    engine.delete(course.getDiscipline() + course.getCode());
                    searchResultsArray.remove(position);
                    notifyDataSetChanged();
                });

                return convertView;
            }
        };

        searchResults.setOnItemClickListener(new AdapterView.OnItemClickListener() {
            @Override
            public void onItemClick(AdapterView<?> parent, View view, int position, long id) {
                Course chosenCourse = adapter.getItem(position);
                Intent intent = new Intent(SearchCourseActivity.this, CourseDetailsActivity.class);
                intent.putExtra("chosen_course", chosenCourse);
                startActivity(intent);
            }
        });

        searchResults.setAdapter(adapter);

        searchPrompt.addTextChangedListener(new TextWatcher() {
            @Override
            public void beforeTextChanged(CharSequence s, int start, int count, int after) {}

            @Override
            public void onTextChanged(CharSequence s, int start, int before, int count) {}

            @Override
            public void afterTextChanged(Editable s) {
                String query = s.toString();
                searchResultsArray.clear();

                RedBlackTreeIterator<String> it = engine.search(query);
                while (it.hasNext()) {
                    searchResultsArray.add(courseMap.get(it.next()));
                }

                adapter.notifyDataSetChanged();
            }
        });
    }
}
