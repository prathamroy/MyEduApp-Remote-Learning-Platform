package au.edu.anu.g2.myeducationalapp.ui;

import android.os.Bundle;
import android.widget.ArrayAdapter;
import android.widget.EditText;
import android.widget.ListView;
import android.widget.MultiAutoCompleteTextView;

import androidx.annotation.Nullable;
import androidx.appcompat.app.AppCompatActivity;

import java.util.ArrayList;
import java.util.List;

import au.edu.anu.g2.myeducationalapp.R;
import au.edu.anu.g2.myeducationalapp.parser.CourseParticipant;
import au.edu.anu.g2.myeducationalapp.parser.MyDataModel;
import au.edu.anu.g2.myeducationalapp.parser.Parser;

public class SearchUserActivity extends AppCompatActivity {
    public static class SearchQuery {
        private String searchTerm;
        private String searchValue;

        public SearchQuery(int searchTerm, String searchValue) {
            this.searchTerm = String.valueOf(searchTerm);
            this.searchValue = searchValue;
        }

        public String getSearchTerm() {
            return searchTerm;
        }

        public String getSearchValue() {
            return searchValue;
        }
    }
    private MyDataModel dataModel;

    @Override
    protected void onCreate(@Nullable Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_search_user);
        EditText searchInput = findViewById(R.id.search_input);
        dataModel = new MyDataModel();
        String queryString = "first_name='" + searchInput.getText().toString() + "'";
        List<CourseParticipant> results = performSearch(queryString);
        ListView listView = findViewById(R.id.list_view);
        ArrayAdapter<CourseParticipant> adapter = new ArrayAdapter<>(this, android.R.layout.simple_list_item_1, results);
        listView.setAdapter(adapter);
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
        SearchQuery query = parser.parseSearchQuery(queryString);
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
