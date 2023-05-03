package au.edu.anu.g2.myeducationalapp.p2p;

import androidx.appcompat.app.AppCompatActivity;

import android.annotation.SuppressLint;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.view.View;
import android.view.animation.Animation;
import android.widget.ArrayAdapter;
import android.widget.ListView;

import com.google.firebase.firestore.DocumentReference;
import com.google.firebase.firestore.FirebaseFirestore;
import com.google.firebase.firestore.QueryDocumentSnapshot;
import com.google.firebase.messaging.FirebaseMessaging;

import java.util.ArrayList;
import java.util.List;

import au.edu.anu.g2.myeducationalapp.R;

public class DirectMessageActivity extends AppCompatActivity {
    private View msgAnimation;
    private SharedPreferences preferences;
    private ListView userList;

    @SuppressLint("MissingInflatedId")
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_direct_message);
        preferences = getApplicationContext().getSharedPreferences("myeduapp_login", MODE_PRIVATE);
        msgAnimation = findViewById(R.id.msgAnimation);
        userList = findViewById(R.id.userList);
        Runnable removeAnimation = new Runnable() {
            public void run() {
                msgAnimation.setVisibility(View.GONE);
            }
        };
        msgAnimation.postDelayed(removeAnimation, 3000);
        getToken();
        showUsers();
    }

    private void getToken(){
        FirebaseMessaging.getInstance().getToken().addOnSuccessListener(this::updateToken);
    }

    private void updateToken(String token){
        FirebaseFirestore db = FirebaseFirestore.getInstance();
        DocumentReference documentReference = db.collection("RegisteredUsers")
                .document(
                        preferences.getString("userID",null)
                );
        documentReference.update("token",token);
    }
    private void showUsers(){
        FirebaseFirestore db = FirebaseFirestore.getInstance();
        db.collection("RegisteredUsers")
                .get()
                .addOnCompleteListener(task -> {
                    if(task.isSuccessful()){
                        List<String> users = new ArrayList<>();
                        for(QueryDocumentSnapshot queryDocumentSnapshot:task.getResult()){
                            users.add(queryDocumentSnapshot.getString("email"));
                        }
                        ArrayAdapter adapter = new ArrayAdapter<>(this,android.R.layout.simple_list_item_1,users);
                        userList.setAdapter(adapter);
                    }
                });
    }
}