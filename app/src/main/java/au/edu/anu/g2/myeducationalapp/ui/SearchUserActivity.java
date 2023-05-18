package au.edu.anu.g2.myeducationalapp.ui;

import android.content.Intent;
import android.os.Bundle;
import android.text.Editable;
import android.text.InputType;
import android.text.TextWatcher;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.EditText;
import android.widget.ListView;
import android.widget.MultiAutoCompleteTextView;
import android.widget.Spinner;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.appcompat.app.AppCompatActivity;

import com.google.android.gms.tasks.OnCompleteListener;
import com.google.android.gms.tasks.Task;
import com.google.firebase.firestore.FirebaseFirestore;
import com.google.firebase.firestore.QueryDocumentSnapshot;
import com.google.firebase.firestore.QuerySnapshot;

import java.util.ArrayList;
import java.util.List;

import au.edu.anu.g2.myeducationalapp.R;
import au.edu.anu.g2.myeducationalapp.data.User;
import au.edu.anu.g2.myeducationalapp.parser.SearchUser;
import au.edu.anu.g2.myeducationalapp.parser.Parser;
import au.edu.anu.g2.myeducationalapp.parser.Parser.*;

import static au.edu.anu.g2.myeducationalapp.parser.Parser.SearchTerm.*;

public class SearchUserActivity extends AppCompatActivity {
    private SearchUser dataModel;

    @Override
    protected void onCreate(@Nullable Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_search_user);

        EditText searchInput = findViewById(R.id.search_input);
        ListView listView = findViewById(R.id.list_view);
        dataModel = SearchUser.getInstance();
        final List<User>[] results = new List[]{new ArrayList<>()};
        final int[] searchOption = new int[1];
        final List<User> userData = new ArrayList<>();

        // Determine the type of search factor with a dropdown menu
        Spinner dropdownMenu = findViewById(R.id.search_user_type);
        ArrayAdapter<CharSequence> adapter = ArrayAdapter.createFromResource(this,
                R.array.search_user_type, android.R.layout.simple_spinner_item);
        adapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
        dropdownMenu.setAdapter(adapter);
        dropdownMenu.setOnItemSelectedListener(new AdapterView.OnItemSelectedListener() {
            @Override
            public void onItemSelected(AdapterView<?> parent, View view, int position, long id) {
                searchOption[0] = position;
                switch (searchOption[0]) {
                    case FIRST_NAME:
                    case LAST_NAME:
                        searchInput.setInputType(InputType.TYPE_CLASS_TEXT);
                        break;
                    case PHONE_NUMBER:
                        searchInput.setInputType(InputType.TYPE_CLASS_PHONE);
                        break;
                    case EMAIL_ADDRESS:
                        searchInput.setInputType(InputType.TYPE_TEXT_VARIATION_EMAIL_ADDRESS);
                        break;
                    default: break;
                }
            }

            @Override
            public void onNothingSelected(AdapterView<?> parent) {}
        });

        ArrayAdapter<User> listAdapter = new ArrayAdapter<>(this,
                android.R.layout.simple_list_item_1, results[0]) {
            @NonNull
            @Override
            public View getView(int position, @Nullable View convertView, @NonNull ViewGroup parent) {
                if (convertView == null) {
                    convertView = LayoutInflater.from(getContext())
                            .inflate(R.layout.list_item_user_search, parent, false);
                }

                TextView nameItem = convertView.findViewById(R.id.user_name_item);
                TextView emailItem = convertView.findViewById(R.id.user_email_item);
                User user = getItem(position);
                String fullName = user.getFirstName() + " " + user.getLastName();

                nameItem.setText(fullName);
                emailItem.setText(user.getEmail());

                return convertView;
            }
        };

        // Load the registered users data from Firestore
        FirebaseFirestore db = FirebaseFirestore.getInstance();
        db.collection("RegisteredUsers").get()
                .addOnCompleteListener(new OnCompleteListener<QuerySnapshot>() {
                    @Override
                    public void onComplete(@NonNull Task<QuerySnapshot> task) {
                        if (task.isSuccessful()) {
                            for (QueryDocumentSnapshot queryDocumentSnapshot : task.getResult()) {
                                String firstName = queryDocumentSnapshot.getString("firstName");
                                String lastName = queryDocumentSnapshot.getString("lastName");
                                String email = queryDocumentSnapshot.getString("email");
                                String tel = queryDocumentSnapshot.getString("phoneNumber");
                                User user = new User(firstName, lastName, email, tel);
                                userData.add(user);
                            }
                            listAdapter.addAll(userData);
                            // Set the dataset for searching
                            SearchUser.getInstance().setData(userData);
                            listAdapter.notifyDataSetChanged();
                        }
                    }
                });

        results[0] = new ArrayList<>(userData);

        // When an entry of the search results are clicked, show the details of the user
        listView.setOnItemClickListener(new AdapterView.OnItemClickListener() {
            @Override
            public void onItemClick(AdapterView<?> parent, View view, int position, long id) {
                User chosenUser = listAdapter.getItem(position);
                Intent intent = new Intent(SearchUserActivity.this, UserDetailsActivity.class);
                intent.putExtra("chosen_user", chosenUser);
                startActivity(intent);
            }
        });

        // Update the search results as the input to the search box changes
        searchInput.addTextChangedListener(new TextWatcher() {
            @Override
            public void beforeTextChanged(CharSequence s, int start, int count, int after) {}

            @Override
            public void onTextChanged(CharSequence s, int start, int before, int count) {
                String queryString;

                // If the input is empty, show all registered users
                if (s.toString().trim().isEmpty()) {
                    listAdapter.clear();
                    listAdapter.addAll(userData);
                }

                // Determine the search query for the tokeniser and the parser
                String searchInputString = searchInput.getText().toString().trim();
                switch (searchOption[0]) {
                    case FIRST_NAME: queryString = "first_name='" + searchInputString + "'"; break;
                    case LAST_NAME: queryString = "last_name='" + searchInputString + "'"; break;
                    case PHONE_NUMBER: queryString = "phone_number='" + searchInputString + "'"; break;
                    case EMAIL_ADDRESS: queryString = "email_address='" + searchInputString + "'"; break;
                    default: queryString = null; break;
                }

                // If the search query is valid, update the search results
                if (Parser.queryIsValid(queryString)) {
                    listAdapter.clear();
                    SearchQuery query = Parser.parseSearchQuery(queryString);
                    dataModel.setData(userData);
                    results[0] = SearchUser.getInstance().search(query.getSearchTerm(),
                            query.getSearchValue().toLowerCase());
                    listAdapter.addAll(results[0]);
                }
                listAdapter.notifyDataSetChanged();
            }

            @Override
            public void afterTextChanged(Editable s) {}
        });

        listView.setAdapter(listAdapter);
    }

    private List<User> performSearch(String queryString) {
        List<User> results = new ArrayList<>();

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

        // Perform the search with the parser
        SearchQuery query = Parser.parseSearchQuery(queryString);
        results = dataModel.search(query.getSearchTerm(), query.getSearchValue());
        return results;
    }
}
