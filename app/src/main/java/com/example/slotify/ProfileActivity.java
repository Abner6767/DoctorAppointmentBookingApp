package com.example.slotify;

import android.content.Intent;
import android.database.Cursor;
import android.os.Bundle;
import android.widget.Button;
import android.widget.LinearLayout;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

public class ProfileActivity extends AppCompatActivity {

    TextView profileName, profileAge, profileDOB, profileGender, profilePhone, profileEmail;
    Button editProfile, logoutBtn;
    LinearLayout navHome, navChat, navBooking, navProfile;

    SessionManager session;
    DatabaseHelper db;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_profile);

        session = new SessionManager(this);
        db = new DatabaseHelper(this);

        profileName = findViewById(R.id.profileName);
        profileAge = findViewById(R.id.profileAge);
        profileDOB = findViewById(R.id.profileDOB);
        profileGender = findViewById(R.id.profileGender);
        profilePhone = findViewById(R.id.profilePhone);
        profileEmail = findViewById(R.id.profileEmail);
        editProfile = findViewById(R.id.editProfile);
        logoutBtn = findViewById(R.id.logoutBtn);

        navHome = findViewById(R.id.navHome);
        navChat = findViewById(R.id.navChat);
        navBooking = findViewById(R.id.navBooking);
        navProfile = findViewById(R.id.navProfile);

        loadProfile();

        editProfile.setOnClickListener(v ->
                startActivity(new Intent(this, EditProfileActivity.class)));

        logoutBtn.setOnClickListener(v -> {
            session.logout();

            Intent intent = new Intent(this, OnboardingActivity.class);
            intent.setFlags(Intent.FLAG_ACTIVITY_NEW_TASK | Intent.FLAG_ACTIVITY_CLEAR_TASK);
            startActivity(intent);
        });

        setupNavigation();
    }

    private void loadProfile() {
        Cursor cursor = db.getUserByEmail(session.getEmail());

        if (cursor != null && cursor.moveToFirst()) {

            profileName.setText(cursor.getString(cursor.getColumnIndexOrThrow("name")));

            String age = cursor.getString(cursor.getColumnIndexOrThrow("age"));
            String dob = cursor.getString(cursor.getColumnIndexOrThrow("dob"));
            String gender = cursor.getString(cursor.getColumnIndexOrThrow("gender"));
            String phone = cursor.getString(cursor.getColumnIndexOrThrow("phone"));
            String email = cursor.getString(cursor.getColumnIndexOrThrow("email"));

            profileAge.setText("Age: " + (age != null ? age : "—"));
            profileDOB.setText("DOB: " + (dob != null ? dob : "—"));
            profileGender.setText("Gender: " + (gender != null ? gender : "—"));
            profilePhone.setText("Phone: " + (phone != null ? phone : "—"));
            profileEmail.setText("Email: " + (email != null ? email : "—"));
        }

        if (cursor != null) cursor.close();
    }

    private void setupNavigation() {

        navHome.setOnClickListener(v ->
                startActivity(new Intent(this, HomeActivity.class)));

        navChat.setOnClickListener(v ->
                startActivity(new Intent(this, ChatActivity.class)));

        navBooking.setOnClickListener(v ->
                startActivity(new Intent(this, MyAppointmentsActivity.class)));

        navProfile.setOnClickListener(v -> {
        });
    }

    @Override
    protected void onResume() {
        super.onResume();
        loadProfile();
    }
}