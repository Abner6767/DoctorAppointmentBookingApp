package com.example.slotify;

import android.os.Bundle;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ListView;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

import java.util.ArrayList;

public class InnerChatActivity extends AppCompatActivity {

    ListView chatList;
    EditText messageInput;
    Button sendButton;
    TextView backBtn;

    ArrayList<String> messages;
    ArrayAdapter<String> adapter;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        // Correct layout
        setContentView(R.layout.activity_innerchat);

        chatList = findViewById(R.id.chatList);
        messageInput = findViewById(R.id.messageInput);
        sendButton = findViewById(R.id.sendButton);
        backBtn = findViewById(R.id.backBtn);

        messages = new ArrayList<>();

        // Default clinic messages
        messages.add("VM Neuro Clinic: Reminder: Your appointment is booked.");
        messages.add("VM Neuro Clinic: Please arrive 10 minutes early.");

        adapter = new ArrayAdapter<>(
                this,
                R.layout.chat_item,
                R.id.messageText,
                messages
        );

        chatList.setAdapter(adapter);

        // Send message button
        sendButton.setOnClickListener(v -> {

            String userMessage = messageInput.getText().toString().trim();

            if (!userMessage.isEmpty()) {

                messages.add("You: " + userMessage);

                adapter.notifyDataSetChanged();

                messageInput.setText("");

                chatList.smoothScrollToPosition(messages.size() - 1);
            }
        });

        // BACK BUTTON FEATURE
        backBtn.setOnClickListener(v -> finish());
    }
}