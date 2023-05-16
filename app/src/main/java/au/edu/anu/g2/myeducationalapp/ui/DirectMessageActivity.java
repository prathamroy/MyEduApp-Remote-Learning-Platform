package au.edu.anu.g2.myeducationalapp.ui;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.appcompat.app.AppCompatActivity;

import android.content.Intent;
import android.content.SharedPreferences;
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
import android.widget.Spinner;
import android.widget.TextView;
import android.widget.Toast;

import com.google.firebase.firestore.DocumentReference;
import com.google.firebase.firestore.FirebaseFirestore;
import com.google.firebase.firestore.QueryDocumentSnapshot;
import com.google.firebase.messaging.FirebaseMessaging;

import java.util.ArrayList;
import java.util.List;

import au.edu.anu.g2.myeducationalapp.R;
import au.edu.anu.g2.myeducationalapp.data.DataManager;
import au.edu.anu.g2.myeducationalapp.data.User;
import au.edu.anu.g2.myeducationalapp.login.LoginSystem;
import au.edu.anu.g2.myeducationalapp.parser.Parser;
import au.edu.anu.g2.myeducationalapp.parser.SearchUser;

public class DirectMessageActivity extends AppCompatActivity {
    private ListView userList;
    private String currentUser;
    private SharedPreferences preferences;
    private static final List<User> users = new ArrayList<>();
    private ArrayAdapter<User> adapter;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_direct_message);
        userList = findViewById(R.id.userList);
        preferences = getApplicationContext().getSharedPreferences("myeduapp_login", MODE_PRIVATE);
        currentUser = LoginSystem.getLoginSystem(getApplicationContext()).getCurrentUser();
        getToken();
        ArrayList<User> userData = new ArrayList<>();

        final int[] searchOption = new int[1];
        Spinner dropdownMenu = findViewById(R.id.chat_with_peers_input_type);
        ArrayAdapter<CharSequence> adapter1 = ArrayAdapter.createFromResource(this, R.array.search_user_type, android.R.layout.simple_spinner_item);
        adapter1.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
        dropdownMenu.setAdapter(adapter1);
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

        final List<User>[] results = new List[]{new ArrayList<>()};

        // Retrieve the list of users
        adapter = new ArrayAdapter<>(this, android.R.layout.simple_list_item_1, results[0]) {
            @NonNull
            @Override
            public View getView(int position, @Nullable View convertView, @NonNull ViewGroup parent) {
                if (convertView == null) {
                    convertView = LayoutInflater.from(getContext())
                            .inflate(R.layout.list_item_user_search, parent, false);
                }

                TextView nameItem = convertView.findViewById(R.id.user_name_item);
                TextView emailItem = convertView.findViewById(R.id.user_email_item);
                User user = (User) getItem(position);
                String fullName = user.getFirstName() + " " + user.getLastName();

                nameItem.setText(fullName);
                emailItem.setText(user.getEmail());

                return convertView;
            }
        };

        userList.setAdapter(adapter);

        showUsers();

        EditText searchInput = findViewById(R.id.chat_with_peers_input);
        searchInput.addTextChangedListener(new TextWatcher() {
            @Override
            public void beforeTextChanged(CharSequence s, int start, int count, int after) {}

            @Override
            public void onTextChanged(CharSequence s, int start, int before, int count) {
                SearchUser dataModel = SearchUser.getInstance();
                String queryString;

                if (s.toString().trim().isEmpty()) {
                    adapter.clear();
                    adapter.addAll(users);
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
                    adapter.clear();

                    Parser.SearchQuery query = Parser.parseSearchQuery(queryString);
                    dataModel.setData(users);
                    List<User> results1 = null;

                    if (query.getSearchTerm() == Parser.SearchTerm.FIRST_NAME) {
                        results1 = new ArrayList<>();
                        for (User participant : users.toArray(new User[0])) {
                            if (participant.getFirstName().toLowerCase().startsWith(query.getSearchValue().toLowerCase())) {
                                results1.add(participant);
                            }
                        }
                        results[0] = results1;
                    } else if (query.getSearchTerm() == Parser.SearchTerm.LAST_NAME) {
                        results1 = new ArrayList<>();
                        for (User participant : users.toArray(new User[0])) {
                            if (participant.getLastName().toLowerCase().startsWith(query.getSearchValue().toLowerCase())) {
                                results1.add(participant);
                            }
                        }
                        results[0] = results1;
                    } else if (query.getSearchTerm() == Parser.SearchTerm.PHONE_NUMBER) {
                        results1 = new ArrayList<>();
                        for (User participant : users.toArray(new User[0])) {
                            if (participant.getTel().toLowerCase().startsWith(query.getSearchValue().toLowerCase())) {
                                results1.add(participant);
                            }
                        }
                        results[0] = results1;
                    } else if (query.getSearchTerm() == Parser.SearchTerm.EMAIL_ADDRESS) {
                        results1 = new ArrayList<>();
                        for (User participant : users.toArray(new User[0])) {
                            if (participant.getEmail().toLowerCase().startsWith(query.getSearchValue().toLowerCase())) {
                                results1.add(participant);
                            }
                        }
                        results[0] = results1;
                    }
                    adapter.addAll(results1);
                }
                adapter.notifyDataSetChanged();
            }

            @Override
            public void afterTextChanged(Editable s) {

            }
        });

        // Switch to the conversation with the specified user when an element in the list is clicked
        userList.setOnItemClickListener(new AdapterView.OnItemClickListener() {
            @Override
            public void onItemClick(AdapterView<?> adapterView, View view, int i, long l) {
                Intent intent = new Intent(DirectMessageActivity.this, ConversationActivity.class);
                intent.putExtra("clicked_user", (User) userList.getAdapter().getItem(i));
                startActivity(intent);
                finish();
            }
        });
    }

    /**
     * Retrieve the registration token for the current user from Firebase Cloud Messaging.
     */
    private void getToken() {
        FirebaseMessaging.getInstance().getToken().addOnSuccessListener(this::updateToken);
    }

    /**
     * Update the token of the current user to Firebase.
     * @param token the new token
     */
    private void updateToken(String token) {
        FirebaseFirestore db = FirebaseFirestore.getInstance();
        DocumentReference documentReference = db.collection("RegisteredUsers")
                .document(
                        preferences.getString("userID", null)
                );
        documentReference.update("token", token);
    }

    /**
     * List out all users and show it on DirectMessageActivity.
     * The current users and duplicating users (i.e. users with multiple tokens) are excluded.
     */
    private void showUsers() {
        FirebaseFirestore db = FirebaseFirestore.getInstance();
        db.collection("RegisteredUsers")
                .get()
                .addOnCompleteListener(task -> {
                    if (task.isSuccessful()) {
                        users.clear();
                        for (QueryDocumentSnapshot queryDocumentSnapshot : task.getResult()) {
                            if (currentUser.equals(queryDocumentSnapshot.getString("email"))) {
                                continue;
                            }
                            String firstName = queryDocumentSnapshot.getString("firstName");
                            String lastName = queryDocumentSnapshot.getString("lastName");
                            String email = queryDocumentSnapshot.getString("email");
                            String tel = queryDocumentSnapshot.getString("phoneNumber");
                            User user = new User(firstName, lastName, email, tel);
                            users.add(user);
                        }
                        adapter.addAll(users);
                        adapter.notifyDataSetChanged();
                    }
                });
    }
}
