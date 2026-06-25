package com.example.slotify;

import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.widget.*;

import androidx.appcompat.app.AppCompatActivity;

public class DoctorDetailsActivity extends AppCompatActivity {

    TextView name, specialty, rating, location, about, availability, seeReviews;
    ImageView image;
    Button btnBook;

    LinearLayout navHome, navChat, navBooking, navProfile;

    DatabaseHelper db;

    String doctorNameStr, specialtyStr, locationStr;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_doctor_detail);

        name = findViewById(R.id.doctorName);
        specialty = findViewById(R.id.doctorSpecialty);
        rating = findViewById(R.id.doctorRating);
        location = findViewById(R.id.locationLink);
        about = findViewById(R.id.aboutText);
        availability = findViewById(R.id.availabilityText);
        image = findViewById(R.id.doctorImage);
        btnBook = findViewById(R.id.btnBook);
        seeReviews = findViewById(R.id.seeReviews);

        navHome = findViewById(R.id.navHome);
        navChat = findViewById(R.id.navChat);
        navBooking = findViewById(R.id.navBooking);
        navProfile = findViewById(R.id.navProfile);

        db = new DatabaseHelper(this);


        Intent i = getIntent();

        doctorNameStr = i.getStringExtra("name");
        specialtyStr = i.getStringExtra("specialty");
        locationStr = i.getStringExtra("location");
        String aboutStr = i.getStringExtra("about");
        String availabilityStr = i.getStringExtra("availability");
        int imageRes = i.getIntExtra("image", R.drawable.doctor1);

        if (doctorNameStr == null) doctorNameStr = "Doctor";
        if (specialtyStr == null) specialtyStr = "";
        if (locationStr == null) locationStr = "Mumbai";

        if (aboutStr == null || aboutStr.isEmpty()) {
            aboutStr = "Experienced doctor providing quality care.";
        }

        if (availabilityStr == null || availabilityStr.isEmpty()) {
            availabilityStr = "Mon - Fri | 10:00 AM - 5:00 PM";
        }


        name.setText(doctorNameStr);
        specialty.setText(specialtyStr);
        location.setText(locationStr);
        about.setText(aboutStr);
        availability.setText(availabilityStr);
        image.setImageResource(imageRes);

        db.insertFakeReviewsIfEmpty(doctorNameStr);
        float avg = db.getAverageRating(doctorNameStr);

        if (avg == 0) {
            rating.setText("⭐ New");
        } else {
            rating.setText("⭐ " + String.format("%.1f", avg));
        }


        location.setOnClickListener(v -> {
            Uri uri = Uri.parse("geo:0,0?q=" + Uri.encode(locationStr));
            startActivity(new Intent(Intent.ACTION_VIEW, uri));
        });


        btnBook.setOnClickListener(v -> {
            Intent intent = new Intent(this, BookingActivity.class);
            intent.putExtra("doctor", doctorNameStr);
            intent.putExtra("specialty", specialtyStr);
            intent.putExtra("location", locationStr);
            startActivity(intent);
        });


        seeReviews.setOnClickListener(v -> {
            Intent intent = new Intent(this, ReviewsActivity.class);
            intent.putExtra("doctor", doctorNameStr);
            startActivity(intent);
        });

        findViewById(R.id.backBtn).setOnClickListener(v -> finish());

        navHome.setOnClickListener(v -> startActivity(new Intent(this, HomeActivity.class)));
        navChat.setOnClickListener(v -> startActivity(new Intent(this, ChatActivity.class)));
        navBooking.setOnClickListener(v -> startActivity(new Intent(this, MyAppointmentsActivity.class)));
        navProfile.setOnClickListener(v -> startActivity(new Intent(this, ProfileActivity.class)));
    }
}