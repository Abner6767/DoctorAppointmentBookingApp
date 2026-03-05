package com.example.slotify;

import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.widget.Button;
import android.widget.LinearLayout;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

public class ConfirmationActivity extends AppCompatActivity {

    Button btnHome, btnChatClinic;

    TextView doctorName, appointmentDate, appointmentTime;

    LinearLayout navHome, navChat, navBooking, navProfile;

    String doctor, date, time;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_confirmation);

        initViews();
        loadBookingData();
        saveAppointment();
        setupButtons();
        setupNavigation();
    }

    // Initialize views
    private void initViews() {

        btnHome = findViewById(R.id.btnHome);
        btnChatClinic = findViewById(R.id.btnChatClinic);

        doctorName = findViewById(R.id.doctorName);
        appointmentDate = findViewById(R.id.appointmentDate);
        appointmentTime = findViewById(R.id.appointmentTime);

        navHome = findViewById(R.id.navHome);
        navChat = findViewById(R.id.navChat);
        navBooking = findViewById(R.id.navBooking);
        navProfile = findViewById(R.id.navProfile);
    }

    // Get booking info from previous screen
    private void loadBookingData() {

        doctor = getIntent().getStringExtra("doctor");
        date = getIntent().getStringExtra("date");
        time = getIntent().getStringExtra("time");

        if (doctor == null) doctor = "Doctor";
        if (date == null) date = "-";
        if (time == null) time = "-";

        doctorName.setText(doctor);
        appointmentDate.setText("Date: " + date);
        appointmentTime.setText("Time: " + time);
    }

    // Save appointment for MyAppointments screen
    private void saveAppointment() {

        SharedPreferences prefs =
                getSharedPreferences("appointment_data", MODE_PRIVATE);

        SharedPreferences.Editor editor = prefs.edit();

        editor.putString("doctor", doctor);
        editor.putString("date", date);
        editor.putString("time", time);

        editor.apply();
    }

    // Buttons
    private void setupButtons() {

        btnHome.setOnClickListener(v -> {

            Intent intent = new Intent(this, HomeActivity.class);
            intent.addFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP);
            startActivity(intent);

        });

        btnChatClinic.setOnClickListener(v -> {

            Intent intent = new Intent(this, ChatActivity.class);
            intent.putExtra("clinic", doctor);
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