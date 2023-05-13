package au.edu.anu.g2.myeducationalapp.ui;

import androidx.appcompat.app.AppCompatActivity;

import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.view.View;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.ListView;

import com.google.firebase.firestore.DocumentReference;
import com.google.firebase.firestore.FirebaseFirestore;
import com.google.firebase.firestore.QueryDocumentSnapshot;
import com.google.firebase.messaging.FirebaseMessaging;

import java.util.ArrayList;
import java.util.List;

import au.edu.anu.g2.myeducationalapp.R;
import au.edu.anu.g2.myeducationalapp.login.LoginSystem;

public class DirectMessageActivity extends AppCompatActivity {
    private ListView userList;
    private String currentUser;
    private SharedPreferences preferences;
    private static final List<String> users = new ArrayList<>();
    private ArrayAdapter<String> adapter;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_direct_message);
        userList = findViewById(R.id.userList);
        preferences = getApplicationContext().getSharedPreferences("myeduapp_login", MODE_PRIVATE);
        currentUser = LoginSystem.getLoginSystem(getApplicationContext()).getCurrentUser();
        getToken();

        // Retrieve the list of users
        adapter = new ArrayAdapter<>(this, android.R.layout.simple_list_item_1, users);
        userList.setAdapter(adapter);
        showUsers();

        // Switch to the conversation with the specified user when an element in the list is clicked
        userList.setOnItemClickListener(new AdapterView.OnItemClickListener() {
            @Override
            public void onItemClick(AdapterView<?> adapterView, View view, int i, long l) {
                Intent intent = new Intent(DirectMessageActivity.this, ConversationActivity.class);
                intent.putExtra("clicked_user", users.get(i));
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
                        for (QueryDocumentSnapshot queryDocumentSnapshot : task.getResult()) {
                            // Maximum 10 users shown to avoid Firebase DDoS attack
                            if (users.size() >= 10) {
                                break;
                            }
                            if (users.contains(queryDocumentSnapshot.getString("email"))
                                || currentUser.equals(queryDocumentSnapshot.getString("email"))) {
                                continue;
                            }
                            users.add(queryDocumentSnapshot.getString("email"));
                        }
                        adapter.notifyDataSetChanged();
                    }
                });
    }
}
