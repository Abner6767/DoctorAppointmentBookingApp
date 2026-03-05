package com.example.slotify;

import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.widget.Button;
import android.widget.LinearLayout;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

public class ProfileActivity extends AppCompatActivity {

    TextView profileName, profileAge, profileDOB, profileGender, profilePhone, profileEmail;

    Button editProfile;

    LinearLayout navHome, navChat, navBooking, navProfile;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_profile);

        profileName = findViewById(R.id.profileName);
        profileAge = findViewById(R.id.profileAge);
        profileDOB = findViewById(R.id.profileDOB);
        profileGender = findViewById(R.id.profileGender);
        profilePhone = findViewById(R.id.profilePhone);
        profileEmail = findViewById(R.id.profileEmail);

        editProfile = findViewById(R.id.editProfile);

        navHome = findViewById(R.id.navHome);
        navChat = findViewById(R.id.navChat);
        navBooking = findViewById(R.id.navBooking);
        navProfile = findViewById(R.id.navProfile);

        loadProfile();

        editProfile.setOnClickListener(v ->
                startActivity(new Intent(this, EditProfileActivity.class)));

        setupNavigation();
    }

    private void loadProfile(){

        SharedPreferences prefs = getSharedPreferences("user_data", MODE_PRIVATE);

        String name = prefs.getString("username","User");
        String age = prefs.getString("age","-");
        String dob = prefs.getString("dob","-");
        String gender = prefs.getString("gender","-");
        String phone = prefs.getString("phone","-");
        String email = prefs.getString("email","-");

        profileName.setText(name);
        profileAge.setText("Age: " + age);
        profileDOB.setText("DOB: " + dob);
        profileGender.setText("Gender: " + gender);
        profilePhone.setText("Phone: " + phone);
        profileEmail.setText("Email: " + email);
    }

    private void setupNavigation(){

        navHome.setOnClickListener(v ->
                startActivity(new Intent(this, HomeActivity.class)));

        navChat.setOnClickListener(v ->
                startActivity(new Intent(this, ChatActivity.class)));

        navBooking.setOnClickListener(v ->
                startActivity(new Intent(this, MyAppointmentsActivity.class)));

        navProfile.setOnClickListener(v -> {});
    }

    @Override
    protected void onResume() {
        super.onResume();
        loadProfile();
    }
}