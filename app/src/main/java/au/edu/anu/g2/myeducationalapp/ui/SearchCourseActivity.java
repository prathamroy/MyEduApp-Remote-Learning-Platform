package au.edu.anu.g2.myeducationalapp.ui;

import android.os.Bundle;
import android.text.Editable;
import android.text.TextWatcher;
import android.widget.ArrayAdapter;
import android.widget.EditText;
import android.widget.ListView;

import androidx.annotation.Nullable;
import androidx.appcompat.app.AppCompatActivity;

import java.util.ArrayList;

import au.edu.anu.g2.myeducationalapp.Iterator.RedBlackTreeIterator;
import au.edu.anu.g2.myeducationalapp.R;
import au.edu.anu.g2.myeducationalapp.SearchEngine.TreeSearchEngine;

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

        engine = TreeSearchEngine.getInstance();

        engine.insert("Albert");
        engine.insert("Calvin");
        engine.insert("Cormac");
        engine.insert("Courtney");
        engine.insert("Daphne");

        searchPrompt = findViewById(R.id.searchPrompt);
        searchResults = findViewById(R.id.searchResults);

        searchResultsArray = new ArrayList<>();
        searchResultsArray.add("TEST STRING");
        adapter = new ArrayAdapter<>(this, android.R.layout.simple_list_item_1, searchResultsArray);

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

                if (!query.isEmpty()) {
                    RedBlackTreeIterator<String> it = engine.search(query);
                    while (it.hasNext()) {
                        searchResultsArray.add(it.next());
                    }
                }

                adapter.notifyDataSetChanged();
            }
        });
    }
}
