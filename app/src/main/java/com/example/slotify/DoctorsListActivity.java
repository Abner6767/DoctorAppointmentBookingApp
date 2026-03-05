package com.example.slotify;

import android.content.Intent;
import android.os.Bundle;
import android.widget.LinearLayout;
import android.widget.ListView;

import androidx.appcompat.app.AppCompatActivity;

public class DoctorsListActivity extends AppCompatActivity {

    ListView doctorsList;
    LinearLayout navHome, navChat, navBooking, navProfile;

    String[] names = {
            "Dr. Esther Black",
            "Dr. Andrew Jackson",
            "Dr. Pradeepgiri Patil",
            "Dr. Sarah Wilson",
            "Dr. Michael Brown",
            "Dr. Priya Sharma",
            "Dr. David Miller",
            "Dr. Emily Davis",
            "Dr. John Anderson",
            "Dr. Robert Taylor"
    };

    String[] specialties = {
            "Dentist",
            "Heart Surgeon",
            "Neurologist",
            "Dermatologist",
            "Cardiologist",
            "General Physician",
            "Orthopedic",
            "Pediatrician",
            "Gynecologist",
            "Psychiatrist"
    };

    String[] ratings = {
            "⭐ 4.6",
            "⭐ 5.0",
            "⭐ 4.8",
            "⭐ 4.7",
            "⭐ 4.9",
            "⭐ 4.5",
            "⭐ 4.8",
            "⭐ 4.7",
            "⭐ 4.6",
            "⭐ 4.9"
    };

    int[] images = {
            R.drawable.doctor1,
            R.drawable.doctor3,
            R.drawable.doctor2,
            R.drawable.doctor1,
            R.drawable.doctor3,
            R.drawable.doctor2,
            R.drawable.doctor1,
            R.drawable.doctor3,
            R.drawable.doctor2,
            R.drawable.doctor1
    };

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_doctors_list);

        doctorsList = findViewById(R.id.doctorsList);

        DoctorsAdapter adapter = new DoctorsAdapter(
                this,
                names,
                specialties,
                ratings,
                images
        );

        doctorsList.setAdapter(adapter);

        doctorsList.setOnItemClickListener((parent, view, position, id) -> {

            Intent intent = new Intent(DoctorsListActivity.this, DoctorDetailsActivity.class);

            intent.putExtra("name", names[position]);
            intent.putExtra("specialty", specialties[position]);
            intent.putExtra("rating", ratings[position]);
            intent.putExtra("image", images[position]);

            startActivity(intent);
        });

        navHome = findViewById(R.id.navHome);
        navChat = findViewById(R.id.navChat);
        navBooking = findViewById(R.id.navBooking);
        navProfile = findViewById(R.id.navProfile);

        navHome.setOnClickListener(v ->
                startActivity(new Intent(this, HomeActivity.class)));

        navChat.setOnClickListener(v ->
                startActivity(new Intent(this, ChatActivity.class)));

        navBooking.setOnClickListener(v ->
                startActivity(new Intent(this, BookingActivity.class)));

        navProfile.setOnClickListener(v ->
                startActivity(new Intent(this, ProfileActivity.class)));
    }
}