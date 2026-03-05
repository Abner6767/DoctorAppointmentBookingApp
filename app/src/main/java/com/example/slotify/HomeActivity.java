package com.example.slotify;

import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

public class HomeActivity extends AppCompatActivity {

    LinearLayout doctorCard1, doctorCard2;
    ImageView doctorImage1, doctorImage2;

    LinearLayout navHome, navChat, navBooking, navProfile;

    TextView userName, seeAllDoctors;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_home);

        initViews();
        loadUserName();
        setupDoctorClicks();
        setupNavigation();
    }

    // Initialize Views
    private void initViews() {

        userName = findViewById(R.id.userName);
        seeAllDoctors = findViewById(R.id.seeAllDoctors);

        doctorCard1 = findViewById(R.id.doctorCard1);
        doctorCard2 = findViewById(R.id.doctorCard2);

        doctorImage1 = findViewById(R.id.doctorImage1);
        doctorImage2 = findViewById(R.id.doctorImage2);

        navHome = findViewById(R.id.navHome);
        navChat = findViewById(R.id.navChat);
        navBooking = findViewById(R.id.navBooking);
        navProfile = findViewById(R.id.navProfile);
    }

    // Load username from SharedPreferences
    private void loadUserName() {

        SharedPreferences prefs = getSharedPreferences("user_data", MODE_PRIVATE);
        String name = prefs.getString("username", "User");

        userName.setText(name);
    }

    // Doctor Click Events
    private void setupDoctorClicks() {

        doctorCard1.setOnClickListener(v ->
                openDoctor("Dr. Esther Black", "Dentist", "⭐ 4.6", R.drawable.doctor1)
        );

        doctorImage1.setOnClickListener(v ->
                openDoctor("Dr. Esther Black", "Dentist", "⭐ 4.6", R.drawable.doctor1)
        );

        doctorCard2.setOnClickListener(v ->
                openDoctor("Dr. Andrew Jackson", "Heart Surgeon", "⭐ 5.0", R.drawable.doctor3)
        );

        doctorImage2.setOnClickListener(v ->
                openDoctor("Dr. Andrew Jackson", "Heart Surgeon", "⭐ 5.0", R.drawable.doctor3)
        );

        seeAllDoctors.setOnClickListener(v ->
                startActivity(new Intent(this, DoctorsListActivity.class))
        );
    }

    // Bottom Navigation
    private void setupNavigation() {

        navHome.setOnClickListener(v -> {
            // Already on Home
        });

        navChat.setOnClickListener(v -> {
            Intent intent = new Intent(this, ChatActivity.class);
            intent.addFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP);
            startActivity(intent);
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

    // Open Doctor Details
    private void openDoctor(String name, String specialty, String rating, int image) {

        Intent intent = new Intent(this, DoctorDetailsActivity.class);

        intent.putExtra("name", name);
        intent.putExtra("specialty", specialty);
        intent.putExtra("rating", rating);
        intent.putExtra("image", image);

        startActivity(intent);
    }
}