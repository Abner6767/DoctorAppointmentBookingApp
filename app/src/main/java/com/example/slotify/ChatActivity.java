package com.example.slotify;

import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.text.Editable;
import android.text.TextWatcher;
import android.widget.EditText;
import android.widget.ListView;
import android.widget.LinearLayout;

import androidx.appcompat.app.AppCompatActivity;

import java.util.ArrayList;

public class ChatActivity extends AppCompatActivity {

    ListView chatList;
    EditText searchChat;

    ArrayList<String> chats;
    ArrayList<String> messages;
    ArrayList<Integer> images;

    ChatAdapter adapter;

    SharedPreferences prefs;

    LinearLayout navHome, navChat, navBooking, navProfile;

    String userKey;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_chat);

        chatList = findViewById(R.id.chatList);
        searchChat = findViewById(R.id.searchChat);

        navHome = findViewById(R.id.navHome);
        navChat = findViewById(R.id.navChat);
        navBooking = findViewById(R.id.navBooking);
        navProfile = findViewById(R.id.navProfile);

        prefs = getSharedPreferences("chat_list", MODE_PRIVATE);

        SessionManager session = new SessionManager(this);
        String email = session.getEmail();
        userKey = email + "_chat_list";

        chats = new ArrayList<>();
        messages = new ArrayList<>();
        images = new ArrayList<>();

        loadChats();

        while (messages.size() < chats.size()) {
            messages.add("Tap to start chatting");
        }

        while (images.size() < chats.size()) {
            images.add(getClinicImage(chats.get(images.size())));
        }

        adapter = new ChatAdapter(this, chats, messages, images);
        chatList.setAdapter(adapter);

        String newChat = getIntent().getStringExtra("newChat");

        if (newChat != null && !chats.contains(newChat)) {
            chats.add(0, newChat);
            messages.add(0, "Tap to start chatting");
            images.add(0, getClinicImage(newChat));
            saveChats();
            adapter.notifyDataSetChanged();
        }

        if (newChat != null && savedInstanceState == null) {
            Intent intent = new Intent(this, InnerChatActivity.class);
            intent.putExtra("clinic", newChat);
            startActivity(intent);
        }

        chatList.setOnItemClickListener((parent, view, position, id) -> {
            Intent intent = new Intent(this, InnerChatActivity.class);
            intent.putExtra("clinic", chats.get(position));
            startActivity(intent);
        });

        searchChat.addTextChangedListener(new TextWatcher() {
            public void beforeTextChanged(CharSequence s, int start, int count, int after) {}
            public void onTextChanged(CharSequence s, int start, int before, int count) {
                filterChats(s.toString());
            }
            public void afterTextChanged(Editable s) {}
        });

        navHome.setOnClickListener(v ->
                startActivity(new Intent(this, HomeActivity.class)));

        navChat.setOnClickListener(v -> {});

        navBooking.setOnClickListener(v ->
                startActivity(new Intent(this, MyAppointmentsActivity.class)));

        navProfile.setOnClickListener(v ->
                startActivity(new Intent(this, ProfileActivity.class)));
    }

    private int getClinicImage(String clinic) {
        if (clinic == null) return R.drawable.clinic1;

        clinic = clinic.toLowerCase();

        if (clinic.contains("neuro")) return R.drawable.clinic1;
        if (clinic.contains("dental")) return R.drawable.clinic2;
        if (clinic.contains("hospital")) return R.drawable.clinic3;

        return R.drawable.clinic1;
    }

    private void saveChats() {
        SharedPreferences.Editor editor = prefs.edit();
        StringBuilder data = new StringBuilder();

        for (String chat : chats) {
            data.append(chat).append("||");
        }

        editor.putString(userKey, data.toString());
        editor.apply();
    }

    private void loadChats() {
        String data = prefs.getString(userKey, "");

        if (!data.isEmpty()) {
            String[] arr = data.split("\\|\\|");

            for (String c : arr) {
                if (!c.isEmpty()) {
                    chats.add(c);
                    messages.add("Tap to start chatting");
                    images.add(getClinicImage(c));
                }
            }
        }
    }

    private void filterChats(String text) {

        ArrayList<String> filtered = new ArrayList<>();
        ArrayList<String> filteredMsg = new ArrayList<>();
        ArrayList<Integer> filteredImg = new ArrayList<>();

        for (int i = 0; i < chats.size(); i++) {
            if (chats.get(i).toLowerCase().contains(text.toLowerCase())) {
                filtered.add(chats.get(i));
                filteredMsg.add(messages.get(i));
                filteredImg.add(images.get(i));
            }
        }

        adapter = new ChatAdapter(this, filtered, filteredMsg, filteredImg);
        chatList.setAdapter(adapter);
    }
}