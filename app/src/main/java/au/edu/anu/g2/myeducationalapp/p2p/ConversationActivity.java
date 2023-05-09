package au.edu.anu.g2.myeducationalapp.p2p;

import androidx.appcompat.app.AppCompatActivity;
import androidx.core.content.ContextCompat;
import androidx.recyclerview.widget.RecyclerView;

import android.annotation.SuppressLint;
import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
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
        binding = ActivityConversationBinding.inflate(getLayoutInflater());
        receiverEmail = findViewById(R.id.receiverUser);
        sentMessage = findViewById(R.id.sentMsg);
        sendButton = findViewById(R.id.sendButton);
        recyclerView = findViewById(R.id.recyclerView);
        userInfo = findViewById(R.id.infoButton);
        blockbutton = findViewById(R.id.blockbutton);
        blockUserText = findViewById(R.id.blockUserText);
        unblockbutton = findViewById(R.id.unblockUser);
        receivingUser = getIntent().getStringExtra("clicked_user");
        String header = "To: " + receivingUser;
        receiverEmail.setText(header);
        loginSystem = LoginSystem.getLoginSystem(getApplicationContext());
        sender = new Sender(loginSystem, loginSystem.getCurrentUserID(getApplicationContext()));
        sender.setReceivingUserEmail(receivingUser);
        preferences = getApplicationContext().getSharedPreferences("myeduapp_login", MODE_PRIVATE);
        getReceiverId();
        firebaseController = new FirebaseController(sender.getSenderId(), binding, this);
        recyclerView.setAdapter(firebaseController.getChatAdapter());
        recyclerView.setLayoutManager(firebaseController.getLayoutManager());
        thread1.start();
        thread2.start();
        sendButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                if(hasBlocked || isBlocked) {
                    System.out.println(isBlocked+"im blocked!");
                    sentMessage.setText("Unable to send message! Retry!");
                    sentMessage.setTextColor(ContextCompat.getColor(getApplicationContext(), R.color.red));
                }
                else {
                    sentMessage.setTextColor(ContextCompat.getColor(getApplicationContext(), R.color.black));
                    sendChat();
                }
            }
        });
        blockListeners();
    }
    private Thread thread1 = new Thread(new Runnable() {
        @Override
        public void run() {
            while (true) {
                hasBlockedAsyncCheck();
                try {
                    Thread.sleep(1000); // delay for 1 second
                } catch (InterruptedException e) {
                    e.printStackTrace();
                }
            }
        }
    });

    private Thread thread2 = new Thread(new Runnable() {
        @Override
        public void run() {
            while (true) {
                isBlockedAsyncCheck();
                try {
                    Thread.sleep(1000); // delay for 500 milliseconds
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
                System.out.println(sender.hasBlocked(receiverId)+"from info return");

                return sender.hasBlocked(receiverId);

            } catch (ExecutionException | InterruptedException e) {
                return false;
            }
        }, executor).thenAccept(result -> {
            hasBlocked = result;
            System.out.println(hasBlocked +"from info");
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
                System.out.println("hasbeenblocked1"+ this.hasBlocked);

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
                blockUserText.setText("Block the User");
                blockUserText.setTextColor(ContextCompat.getColor(getApplicationContext(), R.color.red));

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
