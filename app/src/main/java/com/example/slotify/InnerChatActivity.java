package com.example.slotify;

import android.content.SharedPreferences;
import android.os.Bundle;
import android.widget.EditText;
import android.widget.LinearLayout;
import android.widget.ListView;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

import java.util.ArrayList;

public class InnerChatActivity extends AppCompatActivity {

    ListView chatList;
    EditText messageInput;
    LinearLayout sendButton;
    TextView backBtn, clinicName;

    ArrayList<String> messages;
    ChatMessageAdapter adapter;

    String clinic;
    String userKey;

    SharedPreferences prefs;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_innerchat);

        chatList = findViewById(R.id.chatList);
        messageInput = findViewById(R.id.messageInput);
        sendButton = findViewById(R.id.sendButton);
        backBtn = findViewById(R.id.backBtn);
        clinicName = findViewById(R.id.clinicName);

        clinic = getIntent().getStringExtra("clinic");
        if (clinic == null) clinic = "Clinic";

        clinicName.setText(clinic);

        prefs = getSharedPreferences("chat_data", MODE_PRIVATE);

        SessionManager session = new SessionManager(this);
        String email = session.getEmail();

        userKey = email + "_" + clinic;

        messages = new ArrayList<>();
        loadMessages();

        if (messages.isEmpty()) {
            messages.add(clinic + ": Hello! How can we help you today?");
            messages.add(clinic + ": Your appointment has been confirmed.");
            messages.add(clinic + ": Please arrive 10 minutes before your slot.");
            saveMessages();
        }

        adapter = new ChatMessageAdapter(this, messages);
        chatList.setAdapter(adapter);

        sendButton.setOnClickListener(v -> {

            String msg = messageInput.getText().toString().trim();

            if (!msg.isEmpty()) {

                messages.add("You: " + msg);
                saveMessages();

                adapter.notifyDataSetChanged();
                messageInput.setText("");

                chatList.smoothScrollToPosition(messages.size() - 1);
            }
        });

        backBtn.setOnClickListener(v -> finish());
    }

    private void saveMessages() {

        SharedPreferences.Editor editor = prefs.edit();
        StringBuilder data = new StringBuilder();

        for (String msg : messages) {
            data.append(msg).append("||");
        }

        editor.putString(userKey, data.toString());
        editor.apply();
    }

    private void loadMessages() {

        String data = prefs.getString(userKey, "");

        if (!data.isEmpty()) {
            String[] msgs = data.split("\\|\\|");

            for (String msg : msgs) {
                if (!msg.isEmpty()) {
                    messages.add(msg);
                }
            }
        }
    }
}