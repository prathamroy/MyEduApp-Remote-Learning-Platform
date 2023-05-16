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
import android.widget.EditText;
import android.widget.ListView;
import android.widget.MultiAutoCompleteTextView;
import android.widget.Spinner;
import android.widget.TextView;
import android.widget.Toast;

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

        List<User> userData = new ArrayList<>();
//        userData.add(new User("Pratham", "Roy", "pratham.roy@anu.edu.au", "123456789"));
//        userData.add(new User("Cormac", "Kikkert", "cormac.kikkert@anu.edu.au", "012345678"));
//        userData.add(new User("Divyam", "Pahuja", "divyam.pahuja@anu.edu.au", "345678901"));
//        userData.add(new User("Frank", "Mao", "frank.mao@anu.edu.au", "3456789012"));
//        userData.add(new User("Alvin", "Tang", "alvin.tang@anu.edu.au", "4567890123"));

        Spinner dropdownMenu = findViewById(R.id.search_user_type);
        ArrayAdapter<CharSequence> adapter = ArrayAdapter.createFromResource(this, R.array.search_user_type, android.R.layout.simple_spinner_item);
        adapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
        dropdownMenu.setAdapter(adapter);
        dropdownMenu.setOnItemSelectedListener(new AdapterView.OnItemSelectedListener() {
            @Override
            public void onItemSelected(AdapterView<?> parent, View view, int position, long id) {
                searchOption[0] = position;
                // Perform any actions based on the selected option
            }

            @Override
            public void onNothingSelected(AdapterView<?> parent) {
                // Handle case where nothing is selected (optional)
            }
        });

        ArrayAdapter<User> listAdapter = new ArrayAdapter<>(this, android.R.layout.simple_list_item_1, results[0]) {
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
                            listAdapter.notifyDataSetChanged();
                        }
                    }
                });

        results[0] = new ArrayList<>(userData);

        listView.setOnItemClickListener(new AdapterView.OnItemClickListener() {
            @Override
            public void onItemClick(AdapterView<?> parent, View view, int position, long id) {
                User chosenUser = listAdapter.getItem(position);
                Intent intent = new Intent(SearchUserActivity.this, UserDetailsActivity.class);
                intent.putExtra("chosen_user", chosenUser);
                startActivity(intent);
            }
        });

        searchInput.addTextChangedListener(new TextWatcher() {
            @Override
            public void beforeTextChanged(CharSequence s, int start, int count, int after) {}

            @Override
            public void onTextChanged(CharSequence s, int start, int before, int count) {}

            @Override
            public synchronized void afterTextChanged(Editable s) {
                String queryString;

                if (s.toString().trim().isEmpty()) {
                    listAdapter.addAll(userData);
                }

                String searchInputString = searchInput.getText().toString().trim();
                switch (searchOption[0]) {
                    case 0: queryString = "first_name='" + searchInputString + "'"; break;
                    case 1: queryString = "last_name='" + searchInputString + "'"; break;
                    case 2: queryString = "phone_number='" + searchInputString + "'"; break;
                    case 3: queryString = "email_address='" + searchInputString + "'"; break;
                    default: queryString = null; break;
                }

                if (Parser.queryIsValid(queryString)) {
                    listAdapter.clear();

                    SearchQuery query = Parser.parseSearchQuery(queryString);
                    dataModel.setData(userData);
                    List<User> results1 = null;

                    if (query.getSearchTerm() == SearchTerm.FIRST_NAME) {
                        results1 = new ArrayList<>();
                        for (User participant : userData.toArray(new User[0])) {
                            if (participant.getFirstName().toLowerCase().startsWith(query.getSearchValue().toLowerCase())) {
                                results1.add(participant);
                            }
                        }
                        results[0] = results1;
                    } else if (query.getSearchTerm() == SearchTerm.LAST_NAME) {
                        results1 = new ArrayList<>();
                        for (User participant : userData.toArray(new User[0])) {
                            if (participant.getLastName().toLowerCase().startsWith(query.getSearchValue().toLowerCase())) {
                                results1.add(participant);
                            }
                        }
                        results[0] = results1;
                    } else if (query.getSearchTerm() == SearchTerm.PHONE_NUMBER) {
                        results1 = new ArrayList<>();
                        for (User participant : userData.toArray(new User[0])) {
                            if (participant.getTel().toLowerCase().startsWith(query.getSearchValue().toLowerCase())) {
                                results1.add(participant);
                            }
                        }
                        Toast.makeText(SearchUserActivity.this, "phone" + results1.size(), Toast.LENGTH_SHORT).show();
                        results[0] = results1;
                    } else if (query.getSearchTerm() == SearchTerm.EMAIL_ADDRESS) {
                        results1 = new ArrayList<>();
                        for (User participant : userData.toArray(new User[0])) {
                            if (participant.getEmail().toLowerCase().startsWith(query.getSearchValue().toLowerCase())) {
                                results1.add(participant);
                            }
                        }
                        Toast.makeText(SearchUserActivity.this, "email" + results1.size(), Toast.LENGTH_SHORT).show();
                        results[0] = results1;
                    }
                    listAdapter.addAll(results1);
                }
                listAdapter.notifyDataSetChanged();
            }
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

        SearchQuery query = Parser.parseSearchQuery(queryString);
        if (query.getSearchTerm() == SearchTerm.FIRST_NAME) {
            results = dataModel.searchByFirstName(query.getSearchValue());
        }
        else if (query.getSearchTerm() == SearchTerm.LAST_NAME) {
            results = dataModel.searchByLastName(query.getSearchValue());
        }
        else if (query.getSearchTerm() == SearchTerm.PHONE_NUMBER) {
            results = dataModel.searchByPhoneNumber(query.getSearchValue());
        }
        else if (query.getSearchTerm() == SearchTerm.EMAIL_ADDRESS) {
            results = dataModel.searchByEmailAddress(query.getSearchValue());
        }
        return results;
    }
}
