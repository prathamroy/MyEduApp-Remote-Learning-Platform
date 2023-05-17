package au.edu.anu.g2.myeducationalapp.p2p;

import android.view.LayoutInflater;
import android.view.ViewGroup;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import java.util.List;

import au.edu.anu.g2.myeducationalapp.databinding.ReceivedMessageBinding;
import au.edu.anu.g2.myeducationalapp.databinding.SentMessageBinding;

/**
 * @author Divyam
 * @feature [P2P-DM]
 */
public class CustomChatAdapter extends RecyclerView.Adapter<RecyclerView.ViewHolder> {
    private final List<Chat> messages;
    private final String senderId;

    public CustomChatAdapter(List<Chat> messages, String senderId) {
        this.messages = messages;
        this.senderId = senderId;
    }

    /**
     * Main helper method for loading the conversations after determine whether the message is
     * sent or received by the current user.
     *
     * @param parent The ViewGroup into which the new View will be added after it is bound to
     *               an adapter position.
     * @param viewType The view type of the new View.
     *
     * @return the View holder for the sent/received message
     */
    @NonNull @Override
    public RecyclerView.ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        if (viewType == 1) {
            return new SentMessageViewHolder(
                    SentMessageBinding.inflate(
                            LayoutInflater.from(parent.getContext()),
                            parent,
                            false
                    )
            );
        }
        return new ReceivedMessageViewHolder(
                ReceivedMessageBinding.inflate(
                        LayoutInflater.from(parent.getContext()),
                        parent,
                        false
                )
        );
    }

    /**
     *
     * @param holder The ViewHolder which should be updated to represent the contents of the
     *        item at the given position in the data set.
     * @param position The position of the item within the adapter's data set.
     */
    @Override
    public void onBindViewHolder(@NonNull RecyclerView.ViewHolder holder, int position) {
        if(getItemViewType(position)==1){
            ((SentMessageViewHolder) holder).setData(messages.get(position).getMessage());
        }
        else {
            ((ReceivedMessageViewHolder) holder).setData(messages.get(position).getMessage());
        }
    }

    /**
     * @return number of messages in a conversation
     */
    @Override
    public int getItemCount() {
        return messages.size();
    }

    /**
     * Given a message, determine whether it is sent by the current user or the recipient.
     * This helps determine whether the message is displayed at the left or at the right.
     *
     * @param position position to query
     * @return whether it is sent by the current user or the recipient
     */
    @Override
    public int getItemViewType(int position) {
        if (messages.get(position).getSenderID().equals(senderId)) {
            return 1;
        }
        return 2;
    }

    // View holder for sent message
    static class SentMessageViewHolder extends RecyclerView.ViewHolder {
        private final SentMessageBinding binding;

        public SentMessageViewHolder(SentMessageBinding sentMessageBinding) {
            super(sentMessageBinding.getRoot());
            binding = sentMessageBinding;
        }

        /**
         * Set the content of the message.
         * @param message content of the message
         */
        void setData(String message){
            binding.textMessage.setText(message);
        }
    }

    // View holder for received message
    static class ReceivedMessageViewHolder extends RecyclerView.ViewHolder {
        private final ReceivedMessageBinding binding;

        public ReceivedMessageViewHolder(ReceivedMessageBinding receivedMessageBinding) {
            super(receivedMessageBinding.getRoot());
            binding = receivedMessageBinding;
        }

        /**
         * Set the content of the message.
         * @param message content of the message
         */
        void setData(String message){
            binding.textMessage.setText(message);
        }
    }
}
