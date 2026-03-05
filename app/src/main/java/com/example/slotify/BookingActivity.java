package com.example.slotify;

import android.content.Intent;
import android.os.Bundle;
import android.view.Gravity;
import android.widget.Button;
import android.widget.CalendarView;
import android.widget.GridLayout;
import android.widget.LinearLayout;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

public class BookingActivity extends AppCompatActivity {

    Button btnConfirm;
    TextView doctorName;

    CalendarView calendarView;
    GridLayout timeContainer;

    LinearLayout navHome, navChat, navBooking, navProfile;

    String doctor;
    String selectedDate = "";
    String selectedTime = "";

    String[] timeSlots = {
            "10:00 AM","10:30 AM","11:00 AM",
            "11:30 AM","1:00 PM","1:30 PM",
            "2:00 PM","2:30 PM","4:00 PM"
    };

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_booking);

        initViews();
        loadDoctor();
        setupCalendar();
        createTimeSlots();
        setupConfirmButton();
        setupNavigation();
    }

    // Initialize views
    private void initViews(){

        doctorName = findViewById(R.id.doctorName);
        btnConfirm = findViewById(R.id.btnConfirm);
        calendarView = findViewById(R.id.calendarView);
        timeContainer = findViewById(R.id.timeContainer);

        navHome = findViewById(R.id.navHome);
        navChat = findViewById(R.id.navChat);
        navBooking = findViewById(R.id.navBooking);
        navProfile = findViewById(R.id.navProfile);
    }

    // Load doctor name
    private void loadDoctor(){

        doctor = getIntent().getStringExtra("doctor");

        if (doctor == null || doctor.isEmpty()) {
            doctor = "Doctor";
        }

        doctorName.setText(doctor);
    }

    // Calendar selection
    private void setupCalendar(){

        calendarView.setOnDateChangeListener((view, year, month, dayOfMonth) ->

                selectedDate = dayOfMonth + "/" + (month + 1) + "/" + year

        );
    }

    // Generate time slots dynamically
    private void createTimeSlots(){

        for(String time : timeSlots){

            TextView slot = new TextView(this);

            slot.setText(time);
            slot.setPadding(35,20,35,20);
            slot.setGravity(Gravity.CENTER);
            slot.setTextSize(14);

            GridLayout.LayoutParams params = new GridLayout.LayoutParams();
            params.setMargins(12,12,12,12);

            slot.setLayoutParams(params);

            slot.setBackgroundResource(R.drawable.time_chip);

            slot.setOnClickListener(v -> {

                selectedTime = time;

                // Reset all slots
                for(int i=0;i<timeContainer.getChildCount();i++){
                    timeContainer.getChildAt(i)
                            .setBackgroundResource(R.drawable.time_chip);
                }

                v.setBackgroundResource(R.drawable.time_chip_selected);
            });

            timeContainer.addView(slot);
        }
    }

    // Confirm booking
    private void setupConfirmButton(){

        btnConfirm.setOnClickListener(v -> {

            if(selectedDate.isEmpty()){
                Toast.makeText(this,"Please select a date",Toast.LENGTH_SHORT).show();
                return;
            }

            if(selectedTime.isEmpty()){
                Toast.makeText(this,"Please select a time slot",Toast.LENGTH_SHORT).show();
                return;
            }

            Intent intent = new Intent(this, ConfirmationActivity.class);

            intent.putExtra("doctor", doctor);
            intent.putExtra("date", selectedDate);
            intent.putExtra("time", selectedTime);

            startActivity(intent);
        });
    }

    // Bottom navigation
    private void setupNavigation(){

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