package au.edu.anu.g2.myeducationalapp.ui;

import androidx.appcompat.app.AppCompatActivity;
import androidx.core.content.ContextCompat;
import androidx.recyclerview.widget.RecyclerView;

import android.annotation.SuppressLint;
import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import android.widget.ImageButton;
import android.widget.TextView;

import com.google.android.material.floatingactionbutton.FloatingActionButton;
import com.google.firebase.firestore.DocumentSnapshot;
import com.google.firebase.firestore.FirebaseFirestore;
import com.google.firebase.firestore.ListenerRegistration;

import java.util.concurrent.CompletableFuture;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

import au.edu.anu.g2.myeducationalapp.R;
import au.edu.anu.g2.myeducationalapp.login.LoginSystem;
import au.edu.anu.g2.myeducationalapp.p2p.FirebaseController;
import au.edu.anu.g2.myeducationalapp.p2p.Sender;

public class ConversationActivity extends AppCompatActivity {
    private String receivingUser; // email
    private TextView receiverEmail;
    private SharedPreferences preferences;
    private Sender sender;
    private LoginSystem loginSystem;
    private final FirebaseFirestore db = FirebaseFirestore.getInstance();
    private TextView sentMessage;
    private ImageButton sendButton;
    private RecyclerView recyclerView;
    private FloatingActionButton userInfo;
    private FloatingActionButton blockbutton;
    private FloatingActionButton unblockbutton;
    private TextView blockUserText;
    private String receiverId;
    private ListenerRegistration listenerRegistration1;
    private ListenerRegistration listenerRegistration2;
    private FirebaseController firebaseController;
    private boolean infoClicked=false;
    private static volatile boolean hasBlocked =false;
    private static volatile boolean isBlocked =false;

    @SuppressLint("MissingInflatedId")
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_conversation);
        receiverEmail = findViewById(R.id.receiver_user);
        sentMessage = findViewById(R.id.sent_msg);
        sendButton = findViewById(R.id.send_button);
        recyclerView = findViewById(R.id.recycler_view);
        userInfo = findViewById(R.id.info_button);
        blockbutton = findViewById(R.id.block_button);
        blockUserText = findViewById(R.id.block_user_text);
        unblockbutton = findViewById(R.id.unblock_user);
        receivingUser = getIntent().getStringExtra("clicked_user");
        String header = "To: " + receivingUser;
        receiverEmail.setText(header);
        loginSystem = LoginSystem.getLoginSystem(getApplicationContext());
        sender = new Sender(loginSystem, loginSystem.getCurrentUserID(getApplicationContext()));
        sender.setReceivingUserEmail(receivingUser);
        preferences = getApplicationContext().getSharedPreferences("myeduapp_login", MODE_PRIVATE);
        getReceiverId();
        firebaseController = new FirebaseController(
                sender.getSenderId(),
                this,
                recyclerView
        );
        startCheckingHasBlocked.start();
        startCheckingIsBlocked.start();
        sendButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                if(hasBlocked || isBlocked) {
                    sentMessage.setText("Unable to send the message! Retry!");
                    sentMessage.setTextColor(ContextCompat.getColor(getApplicationContext(), R.color.red));
                }
                else if (sentMessage.getText().toString().trim().isEmpty()) {
                    sentMessage.setTextColor(ContextCompat.getColor(getApplicationContext(), R.color.black));
                }
                else {
                    sentMessage.setTextColor(ContextCompat.getColor(getApplicationContext(), R.color.black));
                    sendChat();
                }
            }
        });
        blockListeners();
    }
    private final Thread startCheckingHasBlocked = new Thread(new Runnable() {
        @Override
        public void run() {
            while (true) {
                hasBlockedAsyncCheck();
                try {
                    Thread.sleep(1000);
                } catch (InterruptedException e) {
                    e.printStackTrace();
                }
            }
        }
    });
    private final Thread startCheckingIsBlocked = new Thread(new Runnable() {
        @Override
        public void run() {
            while (true) {
                isBlockedAsyncCheck();
                try {
                    Thread.sleep(1000);
                } catch (InterruptedException e) {
                    e.printStackTrace();
                }
            }
        }
    });
    private void hasBlockedAsyncCheck() {
        ExecutorService executor = Executors.newSingleThreadExecutor();
        CompletableFuture.supplyAsync(() -> {
            try {
                return sender.hasBlocked(receiverId);
            } catch (ExecutionException | InterruptedException e) {
                return false;
            }
        }, executor).thenAccept(result -> {
            hasBlocked = result;
            executor.shutdown();
        });
    }
    private void isBlockedAsyncCheck() {
        ExecutorService executor = Executors.newSingleThreadExecutor();
        CompletableFuture.supplyAsync(() -> {
            try {
                return sender.isBlocked(receiverId);
            } catch (ExecutionException | InterruptedException e) {
                return false;
            }
        }, executor).thenAccept(result -> {
            isBlocked = result;
            executor.shutdown();
        });
    }
    void blockListeners(){
        userInfo.setOnClickListener(view -> {
            if (!infoClicked) {
                infoClicked = true;
                if (this.hasBlocked) {
                    unblockbutton.setVisibility(View.VISIBLE);
                    blockUserText.setText("Unblock the user");
                    blockUserText.setTextColor(ContextCompat.getColor(getApplicationContext(), R.color.blue));
                } else {
                    blockbutton.setVisibility(View.VISIBLE);
                    blockUserText.setText("Block the user");
                    blockUserText.setTextColor(ContextCompat.getColor(getApplicationContext(), R.color.red));
                }
                blockUserText.setVisibility(View.VISIBLE);
            } else {
                infoClicked = false;
                blockbutton.setVisibility(View.INVISIBLE);
                unblockbutton.setVisibility(View.INVISIBLE);
                blockUserText.setVisibility(View.INVISIBLE);
            }
        });
        blockbutton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                hasBlocked = true;
                sender.blockUser();
                blockbutton.setVisibility(View.INVISIBLE);
                unblockbutton.setVisibility(View.VISIBLE);
                blockUserText.setText("Unblock the user");
                blockUserText.setTextColor(ContextCompat.getColor(getApplicationContext(), R.color.blue));
            }
        });
        unblockbutton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                hasBlocked = false;
                sender.unblockUser();
                blockbutton.setVisibility(View.VISIBLE);
                unblockbutton.setVisibility(View.INVISIBLE);
                blockUserText.setText("Block the user");
                blockUserText.setTextColor(ContextCompat.getColor(getApplicationContext(), R.color.red));
                sentMessage.setTextColor(ContextCompat.getColor(getApplicationContext(), R.color.black));
            }
        });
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
                    initializeMessageListeners();
                });
    }
    void sendChat() {
        sender.sendingMessage(sentMessage.getText().toString());
        sentMessage.setText(null);
    }
    private void initializeMessageListeners() {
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
