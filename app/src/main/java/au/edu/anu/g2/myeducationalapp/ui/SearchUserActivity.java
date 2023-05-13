package au.edu.anu.g2.myeducationalapp.ui;

import android.os.Bundle;
import android.text.Editable;
import android.text.TextWatcher;
import android.view.View;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.EditText;
import android.widget.ListView;
import android.widget.MultiAutoCompleteTextView;
import android.widget.Spinner;

import androidx.annotation.Nullable;
import androidx.appcompat.app.AppCompatActivity;

import java.util.ArrayList;
import java.util.List;

import au.edu.anu.g2.myeducationalapp.R;
import au.edu.anu.g2.myeducationalapp.parser.CourseParticipant;
import au.edu.anu.g2.myeducationalapp.parser.SearchUser;
import au.edu.anu.g2.myeducationalapp.parser.Parser;
import au.edu.anu.g2.myeducationalapp.parser.Parser.*;

public class SearchUserActivity extends AppCompatActivity {
    private SearchUser dataModel;

    @Override
    protected void onCreate(@Nullable Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_search_user);
        EditText searchInput = findViewById(R.id.search_input);
        ListView listView = findViewById(R.id.list_view);
        dataModel = SearchUser.getInstance();
        List<CourseParticipant> results = new ArrayList<>();

        final String[] searchOption = {"Option 1"};

        Spinner dropdownMenu = findViewById(R.id.search_user_type);
        ArrayAdapter<CharSequence> adapter = ArrayAdapter.createFromResource(this, R.array.search_user_type, android.R.layout.simple_spinner_item);
        adapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
        dropdownMenu.setAdapter(adapter);
        dropdownMenu.setOnItemSelectedListener(new AdapterView.OnItemSelectedListener() {
            @Override
            public void onItemSelected(AdapterView<?> parent, View view, int position, long id) {
                searchOption[0] = parent.getItemAtPosition(position).toString();
                // Perform any actions based on the selected option
            }

            @Override
            public void onNothingSelected(AdapterView<?> parent) {
                // Handle case where nothing is selected (optional)
            }
        });

        searchInput.addTextChangedListener(new TextWatcher() {
            @Override
            public void beforeTextChanged(CharSequence s, int start, int count, int after) {}

            @Override
            public void onTextChanged(CharSequence s, int start, int before, int count) {}

            @Override
            public void afterTextChanged(Editable s) {
                String queryString = "first_name='" + searchInput.getText().toString() + "'";
                if (Parser.queryIsValid(queryString)) {
//                    results[0] = performSearch(queryString);
                }
            }
        });

        ArrayAdapter<CourseParticipant> adapterg = new ArrayAdapter<>(this, android.R.layout.simple_list_item_1, results);
        listView.setAdapter(adapterg);
    }

    private List<CourseParticipant> performSearch(String queryString) {
        List<CourseParticipant> results = new ArrayList<>();

        MultiAutoCompleteTextView.Tokenizer tokenizer = new MultiAutoCompleteTextView.Tokenizer() {
            @Override
            public int findTokenStart(CharSequence text, int cursor) {
                int i = cursor;
                while (i > 0 && text.charAt(i - 1) != '#') {
                    i--;
                }
                if (i > 0 && text.charAt(i - 1) == '#') {
                    return i - 1;
                } else {
                    return cursor;
                }
            }

            @Override
            public int findTokenEnd(CharSequence text, int cursor) {
                int i = cursor;
                int len = text.length();
                while (i < len) {
                    if (text.charAt(i) == ' ') {
                        return i;
                    }
                    i++;
                }
                return len;
            }

            @Override
            public CharSequence terminateToken(CharSequence text) {
                int len = text.length();
                if (len > 0 && text.charAt(len - 1) == ' ') {
                    return text.subSequence(0, len - 1);
                } else {
                    return text;
                }
            }
        };

        Parser parser = new Parser(tokenizer);
        SearchQuery query = Parser.parseSearchQuery(queryString);
        if (query.getSearchTerm().equals("first_name")) {
            results = dataModel.searchByFirstName(query.getSearchValue());
        } else if (query.getSearchTerm().equals("last_name")) {
            results = dataModel.searchByLastName(query.getSearchValue());
        } else if (query.getSearchTerm().equals("course_enrolled")) {
            results = dataModel.searchByCourseEnrolled(query.getSearchValue());
        }
        return results;
    }
}
