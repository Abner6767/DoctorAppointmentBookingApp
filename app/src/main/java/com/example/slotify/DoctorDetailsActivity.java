package com.example.slotify;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

public class DoctorDetailsActivity extends AppCompatActivity {

    ImageView doctorImage;

    TextView doctorName, doctorSpecialty, doctorRating, backBtn;

    Button btnBook;

    LinearLayout navHome, navChat, navBooking, navProfile;

    String doctor;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_doctor_detail);

        initViews();
        loadDoctorData();
        setupButtons();
        setupNavigation();
    }

    // Initialize Views
    private void initViews() {

        doctorImage = findViewById(R.id.doctorImage);
        doctorName = findViewById(R.id.doctorName);
        doctorSpecialty = findViewById(R.id.doctorSpecialty);
        doctorRating = findViewById(R.id.doctorRating);
        backBtn = findViewById(R.id.backBtn);
        btnBook = findViewById(R.id.btnBook);

        navHome = findViewById(R.id.navHome);
        navChat = findViewById(R.id.navChat);
        navBooking = findViewById(R.id.navBooking);
        navProfile = findViewById(R.id.navProfile);
    }

    // Load Doctor Info
    private void loadDoctorData() {

        doctor = getIntent().getStringExtra("name");
        String specialty = getIntent().getStringExtra("specialty");
        String rating = getIntent().getStringExtra("rating");
        int image = getIntent().getIntExtra("image", R.drawable.doctor1);

        if (doctor == null) doctor = "Doctor";

        doctorName.setText(doctor);

        if (specialty != null)
            doctorSpecialty.setText(specialty);

        if (rating != null)
            doctorRating.setText(rating);

        doctorImage.setImageResource(image);
    }

    // Buttons
    private void setupButtons() {

        backBtn.setOnClickListener(v -> finish());

        btnBook.setOnClickListener(v -> {

            Intent intent = new Intent(this, BookingActivity.class);

            intent.putExtra("doctor", doctor);

            startActivity(intent);
        });
    }

    // Bottom Navigation
    private void setupNavigation() {

        navHome.setOnClickListener(v -> {
            Intent intent = new Intent(this, HomeActivity.class);
            intent.addFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP);
            startActivity(intent);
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
}