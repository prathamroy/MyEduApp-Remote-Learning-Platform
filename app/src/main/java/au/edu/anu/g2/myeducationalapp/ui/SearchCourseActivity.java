package au.edu.anu.g2.myeducationalapp.ui;

import android.os.Bundle;
import android.text.Editable;
import android.text.TextWatcher;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ListView;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.appcompat.app.AppCompatActivity;

import java.util.ArrayList;

import au.edu.anu.g2.myeducationalapp.Iterator.RedBlackTreeIterator;
import au.edu.anu.g2.myeducationalapp.R;
import au.edu.anu.g2.myeducationalapp.SearchEngine.TreeSearchEngine;
import au.edu.anu.g2.myeducationalapp.data.Course;

public class SearchCourseActivity extends AppCompatActivity {
    private TreeSearchEngine engine;
    private EditText searchPrompt;
    private ListView searchResults;
    private ArrayList<String> searchResultsArray;
    private ArrayAdapter<String> adapter;
    @Override
    protected void onCreate(@Nullable Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_search_course);

        engine = new TreeSearchEngine();

        for (String course : new String[]{"COMP1100", "COMP1130", "COMP2100", "MATH1115", "MATH1116", "MATH2222", "PSYC1000"}) {
            engine.insert(course);
        }


        for (String code : Course.getAllCourseCodes()) {
            Course course = Course.getCourse(code);
            engine.insert(course.getName());
        }

        searchPrompt = findViewById(R.id.search_prompt);
        searchResults = findViewById(R.id.search_results);

        searchResultsArray = new ArrayList<>();
        RedBlackTreeIterator<String> it = engine.search("");
        while (it.hasNext()) {
            searchResultsArray.add(it.next());
        }

        adapter = new ArrayAdapter<String>(this, android.R.layout.simple_list_item_1, searchResultsArray) {
            @NonNull
            @Override
            public View getView(int position, @Nullable View convertView, @NonNull ViewGroup parent) {
                if (convertView == null) {
                    convertView = LayoutInflater.from(getContext()).inflate(R.layout.list_item_course_search, parent, false);
                }

                TextView textView = convertView.findViewById(R.id.list_item_text);
                Button deleteButton = convertView.findViewById(R.id.list_item_delete_button);

                String courseName = getItem(position);
                textView.setText(courseName);

                deleteButton.setOnClickListener(new View.OnClickListener() {
                    @Override
                    public void onClick(View v) {
                        engine.delete(courseName);
                        searchResultsArray.remove(position);
                        notifyDataSetChanged();
                    }
                });

                return convertView;
            }
        };
        /*adapter =
                
                new ArrayAdapter<>(this, android.R.layout.simple_list_item_1, searchResultsArray);

         */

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
