package com.example.slotify;

import android.content.Intent;
import android.os.Bundle;
import android.widget.LinearLayout;
import android.widget.ListView;

import androidx.appcompat.app.AppCompatActivity;

public class ChatActivity extends AppCompatActivity {

    ListView chatList;

    LinearLayout navHome, navChat, navBooking, navProfile;

    String[] chats = {
            "VM Neuro Clinic",
            "Dental Care Center",
            "City Hospital"
    };

    String[] lastMessages = {
            "Your appointment is confirmed",
            "Doctor will see you tomorrow",
            "Please arrive 10 minutes early"
    };

    int[] images = {
            R.drawable.doctor1,
            R.drawable.doctor2,
            R.drawable.doctor3
    };

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_chat);

        initViews();
        setupChatList();
        setupNavigation();
    }

    // Initialize views
    private void initViews(){

        chatList = findViewById(R.id.chatList);

        navHome = findViewById(R.id.navHome);
        navChat = findViewById(R.id.navChat);
        navBooking = findViewById(R.id.navBooking);
        navProfile = findViewById(R.id.navProfile);
    }

    // Setup chat list adapter
    private void setupChatList(){

        ChatAdapter adapter = new ChatAdapter(
                this,
                chats,
                lastMessages,
                images
        );

        chatList.setAdapter(adapter);

        chatList.setOnItemClickListener((parent, view, position, id) -> {

            Intent intent = new Intent(this, InnerChatActivity.class);

            intent.putExtra("clinic", chats[position]);

            startActivity(intent);
        });
    }

    // Bottom Navigation
    private void setupNavigation(){

        navHome.setOnClickListener(v -> {

            Intent intent = new Intent(this, HomeActivity.class);
            intent.addFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP);
            startActivity(intent);
        });

        navChat.setOnClickListener(v -> {
            // Already on Chat screen
        });

        navBooking.setOnClickListener(v -> {

            Intent intent = new Intent(this, MyAppointmentsActivity.class);
            intent.addFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP);
            startActivity(intent);
        });

        navProfile.setOnClickListener(v -> {

            Intent intent = new Intent(this, ProfileActivity.class);
            intent.addFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP);
            startActivity(intent);
        });
    }
}