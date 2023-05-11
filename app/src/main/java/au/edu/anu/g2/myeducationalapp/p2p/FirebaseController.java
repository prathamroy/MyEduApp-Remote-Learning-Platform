package au.edu.anu.g2.myeducationalapp.p2p;

import android.content.Context;

import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.google.firebase.Timestamp;
import com.google.firebase.firestore.DocumentChange;
import com.google.firebase.firestore.EventListener;
import com.google.firebase.firestore.QuerySnapshot;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Date;
import java.util.List;

public class FirebaseController  {
    private List<Chat> chats = new ArrayList<>();
    private CustomChatAdapter chatAdapter;
    private RecyclerView recyclerView;
    private LinearLayoutManager layoutManager;
    private String senderId;

    public FirebaseController(String senderId, Context conversationContext, RecyclerView recyclerView) {
        this.senderId = senderId;
        this.chatAdapter = new CustomChatAdapter(chats, this.senderId);
        this.recyclerView = recyclerView;
        this.layoutManager = new LinearLayoutManager(conversationContext);
        this.recyclerView.setLayoutManager(layoutManager);
        this.recyclerView.setAdapter(chatAdapter);
    }

    /**
     * EventListener achieve real-time updates to the conversation as new messages emerge.
     * @return the event listener
     */
    public EventListener<QuerySnapshot> getEventListener() {
        return addListener;
    }

    private final EventListener<QuerySnapshot> addListener = (value, error) -> {
        if (error != null) {
            return;
        }
        if (value != null) {
            int count = chats.size();
            for (DocumentChange documentChange : value.getDocumentChanges()) {
                if (documentChange.getType() == DocumentChange.Type.ADDED) {
                    String senderId = documentChange.getDocument().getString("senderId");
                    String receiverId = documentChange.getDocument().getString("receiverId");
                    String message = documentChange.getDocument().getString("message");
                    Timestamp timestamp = documentChange.getDocument().getTimestamp("time");
                    assert timestamp != null;
                    Date time = timestamp.toDate();
                    Chat msg = new Chat(message, senderId, receiverId,time);
                    chats.add(msg);
                }
            }
            Collections.sort(chats);
            if (count != 0) {
                chatAdapter.notifyItemChanged(chats.size() - 1);
                chatAdapter.notifyItemInserted(chats.size() - 1);
                recyclerView.smoothScrollToPosition(chats.size() - 1);
            }
        }
    };
}
