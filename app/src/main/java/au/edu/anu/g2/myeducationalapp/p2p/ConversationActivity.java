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

import com.google.firebase.Timestamp;
import com.google.firebase.firestore.DocumentChange;
import com.google.firebase.firestore.DocumentSnapshot;
import com.google.firebase.firestore.EventListener;
import com.google.firebase.firestore.FirebaseFirestore;
import com.google.firebase.firestore.ListenerRegistration;
import com.google.firebase.firestore.QuerySnapshot;
import com.google.type.DateTime;

import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;

import au.edu.anu.g2.myeducationalapp.R;
import au.edu.anu.g2.myeducationalapp.login.LoginSystem;

public class ConversationActivity extends AppCompatActivity {
    private String receivingUser; // email
    private TextView receiverEmail;
    private SharedPreferences preferences;
    private LoginSystem loginSystem;
    private final FirebaseFirestore db = FirebaseFirestore.getInstance();
    private TextView sentMessage;
    private ImageButton sendButton;
    private List<Chat> chats = new ArrayList<>();
    private CustomChatAdapter chatAdapter;
    private RecyclerView recyclerView;
    private String receiverId;
    private ListenerRegistration listenerRegistration1;
    private ListenerRegistration listenerRegistration2;

    @SuppressLint("MissingInflatedId")
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_conversation);
        receiverEmail = findViewById(R.id.receiverUser);
        sentMessage = findViewById(R.id.sentMsg);
        sendButton = findViewById(R.id.sendButton);
        recyclerView = findViewById(R.id.recyclerView);
        receivingUser = getIntent().getStringExtra("clicked_user");
        String header = "To: " + receivingUser;
        receiverEmail.setText(header);
        loginSystem = LoginSystem.getLoginSystem(getApplicationContext());
        preferences = getApplicationContext().getSharedPreferences("myeduapp_login", MODE_PRIVATE);
        chatAdapter = new CustomChatAdapter(
                chats,
                loginSystem.getCurrentUserID(getApplicationContext())
        );
        recyclerView.setAdapter(chatAdapter) ;

        sendButton.setOnClickListener(view -> sendChat());
        LinearLayoutManager layoutManager = new LinearLayoutManager(this);
        recyclerView.setLayoutManager(layoutManager);
        getReceiver();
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
    void getReceiver(){
        db.collection("RegisteredUsers")
                .whereEqualTo("email", receivingUser)
                .get()
                .addOnCompleteListener(task1 -> {
                    DocumentSnapshot ds = task1.getResult().getDocuments().get(0);
                    receiverId = ds.getId();
                    chats.clear();
                    listenMessages();
                });
    }

    void sendChat() {
        HashMap<String,Object> chat = new HashMap<>();
        chat.put("senderId", loginSystem.getCurrentUserID(getApplicationContext()));
        chat.put("receiverId", receiverId);
        System.out.println(receiverId);
        chat.put("message", sentMessage.getText().toString());
        chat.put("time", new Date());
        db.collection("AllChats").add(chat);
        sentMessage.setText(null);
    }

    @SuppressLint("NotifyDataSetChanged")
    private final EventListener<QuerySnapshot> eventListener = ((value, error) -> {
       if (error != null) {
           return;
       }
       if (value != null) {
           int count = chats.size();
           for (DocumentChange documentChange: value.getDocumentChanges()) {
               if (documentChange.getType()== DocumentChange.Type.ADDED) {
                   SimpleDateFormat format = new SimpleDateFormat("MMMM dd, yyyy - hh:mm a", Locale.getDefault());
                   String senderId = documentChange.getDocument().getString("senderId");
                   String receiverId = documentChange.getDocument().getString("receiverId");
                   String message = documentChange.getDocument().getString("message");
                   Timestamp timestamp = documentChange.getDocument().getTimestamp("time");
                   Date time = timestamp.toDate();

                   System.out.println(message);
                   Chat msg = null;
                   try {
                       msg = new Chat(message, senderId, receiverId,time);
                   } catch (ParseException e) {
                       throw new RuntimeException(e);
                   }
                   chats.add(msg);
               }
           }
           Collections.sort(chats);
           if (count!=0) {
               chatAdapter.notifyDataSetChanged();
               chatAdapter.notifyItemInserted(chats.size() - 1);
               recyclerView.smoothScrollToPosition(chats.size() - 1);
           }
       }
    });

    private void listenMessages() {
        if (listenerRegistration1 != null) {
            listenerRegistration1.remove();
        }
        if (listenerRegistration2 != null) {
            listenerRegistration2.remove();
        }
        listenerRegistration1 = db.collection("AllChats")
                .whereEqualTo("senderId", loginSystem.getCurrentUserID(getApplicationContext()))
                .whereEqualTo("receiverId", receiverId)
                .addSnapshotListener(eventListener);
        listenerRegistration2 = db.collection("AllChats")
                .whereEqualTo("senderId", receiverId)
                .whereEqualTo("receiverId", loginSystem.getCurrentUserID(getApplicationContext()))
                .addSnapshotListener(eventListener);
    }
}
