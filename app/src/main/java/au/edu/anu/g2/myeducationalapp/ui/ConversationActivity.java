package au.edu.anu.g2.myeducationalapp.ui;

import androidx.appcompat.app.AppCompatActivity;
import androidx.core.content.ContextCompat;
import androidx.recyclerview.widget.RecyclerView;

import android.annotation.SuppressLint;
import android.content.ComponentName;
import android.content.Intent;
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
import au.edu.anu.g2.myeducationalapp.data.User;
import au.edu.anu.g2.myeducationalapp.login.LoginSystem;
import au.edu.anu.g2.myeducationalapp.p2p.FirebaseController;
import au.edu.anu.g2.myeducationalapp.p2p.Sender;

public class ConversationActivity extends AppCompatActivity {
    // Recipient and sender of the current conversation
    private User receivingUser;
    private Sender sender;
    // Login system
    private LoginSystem loginSystem;
    // Firebase Firestore connection
    private final FirebaseFirestore db = FirebaseFirestore.getInstance();
    private FirebaseController firebaseController;
    // UI frontend elements
    private TextView sentMessage, blockUserText;
    private FloatingActionButton userInfo, blockButton, unblockButton;
    // For real-time synchronisation of messages
    private String receiverId;
    private ListenerRegistration listenerRegistration1, listenerRegistration2;
    private boolean infoClicked = false;
    // [P2P-Block] and [P2P-Restrict] related fields
    private static volatile boolean hasBlocked, isBlocked = false;
    private boolean hasSenderEnabledRestriction;
    private boolean haveCommonEnrollment;
    private boolean hasReceiverEnabledRestriction;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_conversation);

        sentMessage = findViewById(R.id.sent_msg);
        userInfo = findViewById(R.id.info_button);
        blockButton = findViewById(R.id.block_button);
        blockUserText = findViewById(R.id.block_user_text);
        unblockButton = findViewById(R.id.unblock_user);
        TextView receiverEmail = findViewById(R.id.receiver_user);
        ImageButton sendButton = findViewById(R.id.send_button);
        RecyclerView recyclerView = findViewById(R.id.recycler_view);

        // Determine which user is chosen for the conversation
        receivingUser = getIntent().getSerializableExtra("clicked_user", User.class);
        // Set the header text for the screen
        String header = "To: " + receivingUser.getFirstName() + " " + receivingUser.getLastName();
        receiverEmail.setText(header);
        loginSystem = LoginSystem.getLoginSystem(getApplicationContext());
        sender = new Sender(loginSystem.getCurrentUserID(getApplicationContext()));
        sender.setReceivingUserEmail(receivingUser.getEmail());

        // Load the conversation
        getReceiverId();
        firebaseController = new FirebaseController(
                sender.getSenderId(),
                this,
                recyclerView
        );
        // Continuously check if the user has blocked or is blocked by the recipient
        startCheckingHasBlocked.start();
        startCheckingIsBlocked.start();
        startCheckingHasEnabledRestrictions.start();
        startCheckingCommonEnrollment.start();

        // Determine whether to send the message, no blocking or empty input
        sendButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                if (hasBlocked || isBlocked) {
                    sentMessage.setText(R.string.unable_to_send);
                    sentMessage.setTextColor(ContextCompat.getColor(getApplicationContext(), R.color.red));
                } else if ((hasSenderEnabledRestriction || hasReceiverEnabledRestriction) && !haveCommonEnrollment) {
                    sentMessage.setText(R.string.restriction_enabled);
                    sentMessage.setTextColor(ContextCompat.getColor(getApplicationContext(), R.color.red));
                } else if (sentMessage.getText().toString().trim().isEmpty()) {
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

    /**
     * A continuously run method to check whether the user has blocked the recipient.
     */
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

    /**
     * A continuously run method to check whether the user is blocked.
     */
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

    /**
     * Check whether the recipient and/or the sender have enabled P2P restrictions.
     */
    private final Thread startCheckingHasEnabledRestrictions = new Thread(new Runnable() {
        @Override
        public void run() {
            while (true) {
                hasSenderEnabledRestriction();
                hasReceiverEnabledRestriction();
                try {
                    Thread.sleep(1000);
                } catch (InterruptedException e) {
                    e.printStackTrace();
                }
            }
        }
    });

    /**
     * Check whether the sender and the recipient have course enrolments in common.
     */
    private final Thread startCheckingCommonEnrollment = new Thread(new Runnable() {
        @Override
        public void run() {
            while (true) {
                checkSenderReceiverCommonEnrolment();
                try {
                    Thread.sleep(1000);
                } catch (InterruptedException e) {
                    e.printStackTrace();
                }
            }
        }
    });

    /**
     * Check whether the sender has blocked the recipient.
     */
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

    /**
     * Check whether the sender is blocked by the recipient.
     */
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

    /**
     * Check if the sender and the recipient has common enrolments, then perform relevant actions.
     */
    private void checkSenderReceiverCommonEnrolment() {
        ExecutorService executor = Executors.newSingleThreadExecutor();
        CompletableFuture.supplyAsync(() -> {
            try {
                return sender.checkAnyCommonEnrolment();
            } catch (ExecutionException | InterruptedException e) {
                return false;
            }
        }, executor).thenAccept(result -> {
            haveCommonEnrollment = result;
            executor.shutdown();
        });
    }

    /**
     * Check if the sender has enable P2P restriction, then perform relevant actions.
     */
    private void hasSenderEnabledRestriction() {
        ExecutorService executor = Executors.newSingleThreadExecutor();
        CompletableFuture.supplyAsync(() -> {
            try {
                return sender.hasEnabledRestriction();
            } catch (ExecutionException | InterruptedException e) {
                return false;
            }
        }, executor).thenAccept(result -> {
            hasSenderEnabledRestriction = result;
            executor.shutdown();
        });
    }

    /**
     * Check if the recipient has enable P2P restriction, then perform relevant actions.
     */
    private void hasReceiverEnabledRestriction() {
        ExecutorService executor = Executors.newSingleThreadExecutor();
        CompletableFuture.supplyAsync(() -> {
            try {
                return sender.hasReceiverEnabledRestriction(receiverId);
            } catch (ExecutionException | InterruptedException e) {
                return false;
            }
        }, executor).thenAccept(result -> {
            this.hasReceiverEnabledRestriction = result;
            executor.shutdown();
        });
    }

    /**
     * When the info button at the top-right corner is pressed, provide the option to block
     * or to unblock the user.
     */
    private void blockListeners() {
        userInfo.setOnClickListener(view -> {
            if (!infoClicked) {
                infoClicked = true;
                if (hasBlocked) {
                    unblockButton.setVisibility(View.VISIBLE);
                    blockUserText.setText(R.string.unblock_the_user);
                    blockUserText.setTextColor(ContextCompat.getColor(getApplicationContext(), R.color.blue));
                }
                else {
                    blockButton.setVisibility(View.VISIBLE);
                    blockUserText.setText(R.string.block_the_user);
                    blockUserText.setTextColor(ContextCompat.getColor(getApplicationContext(), R.color.red));
                }
                blockUserText.setVisibility(View.VISIBLE);
            }
            else {
                infoClicked = false;
                blockButton.setVisibility(View.INVISIBLE);
                unblockButton.setVisibility(View.INVISIBLE);
                blockUserText.setVisibility(View.INVISIBLE);
            }
        });

        // Unblock the user
        blockButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                hasBlocked = true;
                sender.blockUser();
                blockButton.setVisibility(View.INVISIBLE);
                unblockButton.setVisibility(View.VISIBLE);
                blockUserText.setText(R.string.unblock_the_user);
                blockUserText.setTextColor(ContextCompat.getColor(getApplicationContext(), R.color.blue));
            }
        });

        // Block the user
        unblockButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                hasBlocked = false;
                sender.unblockUser();
                blockButton.setVisibility(View.VISIBLE);
                unblockButton.setVisibility(View.INVISIBLE);
                blockUserText.setText(R.string.block_the_user);
                blockUserText.setTextColor(ContextCompat.getColor(getApplicationContext(), R.color.red));
                sentMessage.setTextColor(ContextCompat.getColor(getApplicationContext(), R.color.black));
            }
        });
    }

    /**
     * When the user presses the back button, navigate back to the list of users.
     */
    @Override
    public void onBackPressed() {
        ComponentName callingActivity = getCallingActivity();

        if (callingActivity != null && callingActivity.getClassName().equals("UserDetailsActivity")) {
            Intent intent = new Intent(getApplicationContext(), UserDetailsActivity.class);
            startActivity(intent);
            finish();
        }
        else {
            Intent intent = new Intent(getApplicationContext(), DirectMessageActivity.class);
            startActivity(intent);
            finish();
        }
        super.onBackPressed();
    }

    /**
     * When the user quits the conversation, the listeners are no longer applicable and are thus
     * removed.
     */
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

    /**
     * Given an email address of the recipient, retrieve their corresponding ID on Firebase.
     * This helps with initialising message listeners for real-time updates of the conversation.
     */
    private void getReceiverId() {
        db.collection("RegisteredUsers")
                .whereEqualTo("email", receivingUser.getEmail())
                .get()
                .addOnCompleteListener(task1 -> {
                    DocumentSnapshot ds = task1.getResult().getDocuments().get(0);
                    receiverId = ds.getId();
                    sender.attachReceiver(receiverId);
                    sender.setCurrentReceiver(receiverId);
                    initialiseMessageListeners();
                });
    }

    /**
     * Send the message and clear the input text box.
     */
    private void sendChat() {
        sender.sendingMessage(sentMessage.getText().toString());
        sentMessage.setText(null);
    }

    /**
     * Set up the message listeners so that message are received real-time.
     */
    private void initialiseMessageListeners() {
        // Remove old listeners if they exist
        if (listenerRegistration1 != null) {
            listenerRegistration1.remove();
        }
        if (listenerRegistration2 != null) {
            listenerRegistration2.remove();
        }
        // Set up new listeners using the IDs of the sender and the recipient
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
