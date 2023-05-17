package au.edu.anu.g2.myeducationalapp.ui;

import android.content.Intent;
import android.os.AsyncTask;
import android.os.Bundle;
import android.os.Handler;
import android.text.Editable;
import android.text.TextWatcher;
import android.util.Log;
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

import org.json.JSONException;

import java.io.IOException;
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
    private ArrayList<Course> searchResultsArray;
    private ArrayAdapter<Course> adapter;

    private static final int LOAD_DELAY = 1000; // How many ms between each load
    private static final int LOAD_COUNT = 10; // How many courses to add
    private int loadIdx = 0;
    private Handler handler;
    private List<String> courseCodes;
    private Map<String, Course> courseMap = new HashMap<>();
    private String lastQuery = "";

    @Override
    protected void onCreate(@Nullable Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_search_course);
        final LoginSystem loginSystem = LoginSystem.getLoginSystem(getApplicationContext());
        engine = CourseSearchEngine.getInstance();

        List<Course> courses = new ArrayList<>();
        try {
            courseCodes = Course.getAllCourseCodes(getApplicationContext());
        } catch (IOException | JSONException e) {
            throw new RuntimeException(e);
        }

        engine.reset();
        handler = new Handler();
        loadIdx = 0;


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
            public void beforeTextChanged(CharSequence s, int start, int count, int after) {
            }

            @Override
            public void onTextChanged(CharSequence s, int start, int before, int count) {
            }

            @Override
            public void afterTextChanged(Editable s) {
                String query = s.toString();
                lastQuery = String.valueOf(s);
                searchResultsArray.clear();

                RedBlackTreeIterator<String> it = engine.search(query);
                while (it.hasNext()) {
                    searchResultsArray.add(courseMap.get(it.next()));
                }

                adapter.notifyDataSetChanged();
            }
        });

        new LoadCoursesTask().execute();
    }

    private void loadCourses() {
        // Load a batch of courses via Async
        LoadCoursesTask loadCoursesTask = new LoadCoursesTask();
        loadCoursesTask.execute();
    }

    private class LoadCoursesTask extends AsyncTask<Void, Void, Void> {
        // Load a batch of courses
        @Override
        protected Void doInBackground(Void... params) {
            int endIndex = Math.min(loadIdx + LOAD_COUNT, courseCodes.size());
            for (int i = loadIdx; i < endIndex; i++) {
                String courseCode = courseCodes.get(i);
                try {
                    Course course = Course.getCourse(courseCode, getApplicationContext());
                    String key = course.getDiscipline() + course.getCode();
                    courseMap.put(key, course);
                    engine.insert(key);

                    searchResultsArray.add(course);
                } catch (IOException | JSONException e) {
                    throw new RuntimeException(e);
                }
            }

            loadIdx = endIndex;

            // Load search results in the background
            RedBlackTreeIterator<String> it = engine.search(lastQuery);
            searchResultsArray.clear();
            while (it.hasNext()) {
                searchResultsArray.add(courseMap.get(it.next()));
            }
            return null;
        }

        @Override
        protected void onPostExecute(Void result) {
            // Update UI on the main thread
            adapter.notifyDataSetChanged();

            // Schedule next batch if there are courses left
            if (loadIdx < courseCodes.size()) {
                loadCourses();
            }
        }
    }
}
