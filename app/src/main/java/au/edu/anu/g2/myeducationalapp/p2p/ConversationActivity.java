package au.edu.anu.g2.myeducationalapp.p2p;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import android.annotation.SuppressLint;
import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.widget.ImageButton;
import android.widget.TextView;

import com.google.firebase.firestore.DocumentSnapshot;
import com.google.firebase.firestore.FirebaseFirestore;
import com.google.firebase.firestore.ListenerRegistration;

import java.util.ArrayList;
import java.util.List;

import au.edu.anu.g2.myeducationalapp.R;
import au.edu.anu.g2.myeducationalapp.databinding.ActivityConversationBinding;
import au.edu.anu.g2.myeducationalapp.login.LoginSystem;

public class ConversationActivity extends AppCompatActivity {
    private ActivityConversationBinding binding;
    private String receivingUser; // email
    private TextView receiverEmail;
    private SharedPreferences preferences;
    private Sender sender;
    private LoginSystem loginSystem;
    private final FirebaseFirestore db = FirebaseFirestore.getInstance();
    private TextView sentMessage;
    private ImageButton sendButton;
    private RecyclerView recyclerView;
    private String receiverId;
    private ListenerRegistration listenerRegistration1;
    private ListenerRegistration listenerRegistration2;
    private FirebaseController firebaseController;

    @SuppressLint("MissingInflatedId")
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_conversation);
        binding = ActivityConversationBinding.inflate(getLayoutInflater());
        receiverEmail = findViewById(R.id.receiverUser);
        sentMessage = findViewById(R.id.sentMsg);
        sendButton = findViewById(R.id.sendButton);
        recyclerView = findViewById(R.id.recyclerView);
        receivingUser = getIntent().getStringExtra("clicked_user");
        String header = "To: " + receivingUser;
        receiverEmail.setText(header);
        loginSystem = LoginSystem.getLoginSystem(getApplicationContext());
        sender = new Sender(loginSystem, loginSystem.getCurrentUserID(getApplicationContext()));
        preferences = getApplicationContext().getSharedPreferences("myeduapp_login", MODE_PRIVATE);
        getReceiverId();
        firebaseController = new FirebaseController(sender.getSenderId(), binding, this);
        recyclerView.setAdapter(firebaseController.getChatAdapter());
        recyclerView.setLayoutManager(firebaseController.getLayoutManager());
        sendButton.setOnClickListener(view -> sendChat());
    }
    @Override
    public void onBackPressed() {
        super.onBackPressed();
        Intent intent = new Intent(getApplicationContext(), DirectMessageActivity.class);
        startActivity(intent);
        finish();
    }
    @Override
    protected void onDestroy() {
        super.onDestroy();
        if (listenerRegistration1 != null) {
            listenerRegistration1.remove();
        }
        if (listenerRegistration2 != null) {
            listenerRegistration2.remove();
        }
    }
    void getReceiverId(){
        db.collection("RegisteredUsers")
                .whereEqualTo("email", receivingUser)
                .get()
                .addOnCompleteListener(task1 -> {
                    DocumentSnapshot ds = task1.getResult().getDocuments().get(0);
                    receiverId = ds.getId();
                    sender.attachReceiver(receiverId);
                    sender.setCurrentReceiver(receiverId);
                    initializeListeners();
                });
    }
    void sendChat() {
        sender.sendingMessage(sentMessage.getText().toString());
        sentMessage.setText(null);
    }

    private void initializeListeners() {
        if (listenerRegistration1 != null) {
            listenerRegistration1.remove();
        }
        if (listenerRegistration2 != null) {
            listenerRegistration2.remove();
        }
        listenerRegistration1 = db.collection("AllChats")
                .whereEqualTo("senderId", loginSystem.getCurrentUserID(getApplicationContext()))
                .whereEqualTo("receiverId", receiverId)
                .addSnapshotListener(firebaseController.getEventListener());
        listenerRegistration2 = db.collection("AllChats")
                .whereEqualTo("senderId", receiverId)
                .whereEqualTo("receiverId", loginSystem.getCurrentUserID(getApplicationContext()))
                .addSnapshotListener(firebaseController.getEventListener());
    }
}
