package au.edu.anu.g2.myeducationalapp.ui;

import android.content.Intent;
import android.os.Bundle;
import android.text.Editable;
import android.text.TextWatcher;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Adapter;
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

import au.edu.anu.g2.myeducationalapp.iterator.RedBlackTreeIterator;
import au.edu.anu.g2.myeducationalapp.R;
import au.edu.anu.g2.myeducationalapp.login.LoginSystem;
import au.edu.anu.g2.myeducationalapp.search.TreeSearchEngine;
import au.edu.anu.g2.myeducationalapp.data.Course;

public class SearchCourseActivity extends AppCompatActivity {
    private TreeSearchEngine engine;
    private EditText searchPrompt;
    private ListView searchResults;
    private Spinner searchType;
    private ArrayList<String> searchResultsArray;
    private ArrayAdapter<String> adapter;

    @Override
    protected void onCreate(@Nullable Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_search_course);
        final LoginSystem loginSystem = LoginSystem.getLoginSystem(getApplicationContext());
        engine = TreeSearchEngine.getInstance();
        searchType = findViewById(R.id.search_course_type);
        final String[] selectedOption = new String[1];
        
        ArrayAdapter<CharSequence> typeAdapter = ArrayAdapter.createFromResource(this, R.array.search_course_type, android.R.layout.simple_spinner_item);
        typeAdapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
        searchType.setAdapter(typeAdapter);
        searchType.setOnItemSelectedListener(new AdapterView.OnItemSelectedListener() {
            @Override
            public void onItemSelected(AdapterView<?> parent, View view, int position, long id) {
                selectedOption[0] = parent.getItemAtPosition(position).toString();
            }

            @Override
            public void onNothingSelected(AdapterView<?> parent) {}
        });

        for (String course : new String[]{
                "COMP1100", "COMP1130", "COMP2100",
                "MATH1115", "MATH1116", "MATH2222",
                "PSYC1003", "PSYC1004", "PSYC2001"}) {
            engine.insert(course);
        }

        for (String code : Course.getAllCourseCodes()) {
            Course course = Course.getCourse(code, null);
            engine.insert(course.getName());
        }

        searchPrompt = findViewById(R.id.search_prompt);
        searchResults = findViewById(R.id.search_results);

        searchResultsArray = new ArrayList<>();
        RedBlackTreeIterator<String> it = engine.search("");
        while (it.hasNext()) {
            searchResultsArray.add(it.next());
        }

        adapter = new ArrayAdapter<>(this, android.R.layout.simple_list_item_1, searchResultsArray) {
            @NonNull
            @Override
            public View getView(int position, @Nullable View convertView, @NonNull ViewGroup parent) {
                if (convertView == null) {
                    convertView = LayoutInflater.from(getContext())
                            .inflate(R.layout.list_item_course_search, parent, false);
                }

                TextView textView = convertView.findViewById(R.id.list_item_text);
                Button deleteButton = convertView.findViewById(R.id.list_item_delete_button);

                // Allow only the admin to remove users
                deleteButton.setVisibility(View.GONE);
                if (loginSystem.getCurrentUserID(getApplicationContext()).equals("admin@gmail.com")) {
                    deleteButton.setVisibility(View.VISIBLE);
                }

                String courseName = getItem(position);
                textView.setText(courseName);

                textView.setOnClickListener(new View.OnClickListener() {
                    @Override
                    public void onClick(View v) {
                        Intent intent = new Intent(SearchCourseActivity.this, CourseDetailsActivity.class);
                        startActivity(intent);
                    }
                });

                deleteButton.setOnClickListener(v -> {
                    engine.delete(courseName);
                    searchResultsArray.remove(position);
                    notifyDataSetChanged();
                });

                return convertView;
            }
        };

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
                    searchResultsArray.add(it.next());
                }

                adapter.notifyDataSetChanged();
            }
        });
    }
}
