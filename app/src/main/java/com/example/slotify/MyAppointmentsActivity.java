package com.example.slotify;

import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.widget.LinearLayout;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

public class MyAppointmentsActivity extends AppCompatActivity {

    TextView appDoctor, appDate, appTime;

    LinearLayout navHome, navChat, navBooking, navProfile;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.myappointment);

        appDoctor = findViewById(R.id.appDoctor);
        appDate = findViewById(R.id.appDate);
        appTime = findViewById(R.id.appTime);

        SharedPreferences prefs = getSharedPreferences("appointment_data", MODE_PRIVATE);

        String doctor = prefs.getString("doctor", "No Appointment");
        String date = prefs.getString("date", "-");
        String time = prefs.getString("time", "-");

        appDoctor.setText(doctor);
        appDate.setText("Date: " + date);
        appTime.setText("Time: " + time);

        navHome = findViewById(R.id.navHome);
        navChat = findViewById(R.id.navChat);
        navBooking = findViewById(R.id.navBooking);
        navProfile = findViewById(R.id.navProfile);

        navHome.setOnClickListener(v ->
                startActivity(new Intent(this, HomeActivity.class)));

        navChat.setOnClickListener(v ->
                startActivity(new Intent(this, ChatActivity.class)));

        navProfile.setOnClickListener(v ->
                startActivity(new Intent(this, ProfileActivity.class)));
    }
}