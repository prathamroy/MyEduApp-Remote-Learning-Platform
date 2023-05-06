package au.edu.anu.g2.myeducationalapp.p2p;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import java.util.List;

import au.edu.anu.g2.myeducationalapp.databinding.ReceivedMessageBinding;
import au.edu.anu.g2.myeducationalapp.databinding.SentMessageBinding;

public class CustomChatAdapter extends RecyclerView.Adapter<RecyclerView.ViewHolder> {
    private final List<Chat> messages;
    private final String senderId;

    public CustomChatAdapter(List<Chat> messages, String senderId) {
        this.messages = messages;
        this.senderId = senderId;
    }

    @NonNull
    @Override
    public RecyclerView.ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        if(viewType ==1 ){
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

    @Override
    public void onBindViewHolder(@NonNull RecyclerView.ViewHolder holder, int position) {
        if(getItemViewType(position)==1){
            ((SentMessageViewHolder) holder).setData(messages.get(position).getMessage());
        }
        else {
            ((ReceivedMessageViewHolder) holder).setData(messages.get(position).getMessage());

        }
    }

    @Override
    public int getItemCount() {
        return messages.size();
    }

    @Override
    public int getItemViewType(int position){
        if(messages.get(position).getSenderID().equals(senderId)){
            return 1;
        }
        return 2;
    }

    static class SentMessageViewHolder extends RecyclerView.ViewHolder{

        private final SentMessageBinding binding;

        public SentMessageViewHolder(SentMessageBinding sentMessageBinding) {
            super(sentMessageBinding.getRoot());
            binding = sentMessageBinding;
        }
        void setData(String message){
            binding.textMessage.setText(message);
        }
    }

    static class ReceivedMessageViewHolder extends  RecyclerView.ViewHolder{
        private final ReceivedMessageBinding binding;

        public ReceivedMessageViewHolder(ReceivedMessageBinding receivedMessageBinding) {
            super(receivedMessageBinding.getRoot());
            binding = receivedMessageBinding;
        }
        void setData(String message){
            binding.textMessage.setText(message);
        }
    }
}
