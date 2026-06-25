package com.example.slotify;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.CalendarView;
import android.widget.GridLayout;
import android.widget.TextView;
import android.widget.Toast;
import android.widget.LinearLayout;

import androidx.appcompat.app.AppCompatActivity;

public class BookingActivity extends AppCompatActivity {

    Button btnConfirm;
    TextView doctorName, doctorSpecialty, backBtn;
    CalendarView calendarView;
    GridLayout timeContainer;

    LinearLayout navHome, navChat, navBooking, navProfile;

    String doctor, specialty, location;
    String selectedDate = "", selectedTime = "";

    String[] timeSlots = {"10:00 AM","11:00 AM","12:00 PM","1:00 PM","2:00 PM"};

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_booking);

        doctorName = findViewById(R.id.doctorName);
        doctorSpecialty = findViewById(R.id.doctorSpecialty);
        backBtn = findViewById(R.id.backBtn);
        btnConfirm = findViewById(R.id.btnConfirm);
        calendarView = findViewById(R.id.calendarView);
        timeContainer = findViewById(R.id.timeContainer);

        navHome = findViewById(R.id.navHome);
        navChat = findViewById(R.id.navChat);
        navBooking = findViewById(R.id.navBooking);
        navProfile = findViewById(R.id.navProfile);

        doctor = getIntent().getStringExtra("doctor");
        specialty = getIntent().getStringExtra("specialty");
        location = getIntent().getStringExtra("location");

        if (doctor == null) doctor = "Doctor";
        if (specialty == null) specialty = "";

        doctorName.setText(doctor);
        doctorSpecialty.setText(specialty);


        calendarView.setOnDateChangeListener((view, year, month, dayOfMonth) ->
                selectedDate = dayOfMonth + "/" + (month + 1) + "/" + year);

        final TextView[] selectedView = {null};

        for (String time : timeSlots) {

            TextView t = new TextView(this);
            t.setText(time);
            t.setPadding(30, 20, 30, 20);
            t.setBackgroundResource(R.drawable.filter_bg);
            t.setTextColor(getResources().getColor(android.R.color.black));

            GridLayout.LayoutParams params = new GridLayout.LayoutParams();
            params.setMargins(10, 10, 10, 10);
            t.setLayoutParams(params);

            t.setOnClickListener(v -> {

                selectedTime = time;


                if (selectedView[0] != null) {
                    selectedView[0].setBackgroundResource(R.drawable.filter_bg);
                    selectedView[0].setTextColor(getResources().getColor(android.R.color.black));
                }


                t.setBackgroundResource(R.drawable.btn_primary);
                t.setTextColor(getResources().getColor(android.R.color.white));

                selectedView[0] = t;
            });

            timeContainer.addView(t);
        }


        btnConfirm.setOnClickListener(v -> {
            if (selectedDate.isEmpty() || selectedTime.isEmpty()) {
                Toast.makeText(this, "Select date & time", Toast.LENGTH_SHORT).show();
                return;
            }

            DatabaseHelper db = new DatabaseHelper(this);
            SessionManager s = new SessionManager(this);

            db.bookAppointment(
                    s.getEmail(),
                    doctor,
                    specialty,
                    selectedDate,
                    selectedTime,
                    location
            );

            Intent i = new Intent(this, ConfirmationActivity.class);
            i.putExtra("doctor", doctor);
            i.putExtra("date", selectedDate);
            i.putExtra("time", selectedTime);
            i.putExtra("location", location);
            startActivity(i);
        });

        backBtn.setOnClickListener(v -> finish());

        navHome.setOnClickListener(v ->
                startActivity(new Intent(this, HomeActivity.class)));

        navChat.setOnClickListener(v ->
                startActivity(new Intent(this, ChatActivity.class)));

        navBooking.setOnClickListener(v -> {});

        navProfile.setOnClickListener(v ->
                startActivity(new Intent(this, ProfileActivity.class)));
    }
}