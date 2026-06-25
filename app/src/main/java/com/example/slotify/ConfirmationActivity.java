package com.example.slotify;

import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.widget.Button;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

public class ConfirmationActivity extends AppCompatActivity {

    Button btnHome, btnChatClinic;
    TextView doctorName, appointmentDate, appointmentTime, appointmentLocation;

    String doctor, location;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_confirmation);

        btnHome = findViewById(R.id.btnHome);
        btnChatClinic = findViewById(R.id.btnChatClinic);
        doctorName = findViewById(R.id.doctorName);
        appointmentDate = findViewById(R.id.appointmentDate);
        appointmentTime = findViewById(R.id.appointmentTime);
        appointmentLocation = findViewById(R.id.locationLink);


        doctor = getIntent().getStringExtra("doctor");
        String date = getIntent().getStringExtra("date");
        String time = getIntent().getStringExtra("time");
        location = getIntent().getStringExtra("location");

        if (doctor == null) doctor = "Dr. Unknown";
        if (location == null) location = "Clinic";


        doctorName.setText(doctor);
        appointmentDate.setText(date);
        appointmentTime.setText(time);
        appointmentLocation.setText("📍 " + location);

        appointmentLocation.setOnClickListener(v -> openMap());


        btnChatClinic.setOnClickListener(v -> {
            Intent intent = new Intent(this, ChatActivity.class);
            intent.putExtra("newChat", location); // clinic name
            startActivity(intent);
        });

        btnHome.setOnClickListener(v ->
                startActivity(new Intent(this, HomeActivity.class)));
    }

    private void openMap() {
        try {
            String uri = "geo:0,0?q=" + Uri.encode(location);
            startActivity(new Intent(Intent.ACTION_VIEW, Uri.parse(uri)));
        } catch (Exception e) {
            Toast.makeText(this, "Unable to open maps", Toast.LENGTH_SHORT).show();
        }
    }
}