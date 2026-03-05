package com.example.slotify;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;

import androidx.appcompat.app.AppCompatActivity;

public class OnboardingActivity extends AppCompatActivity {

    Button startBtn;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_onboarding);

        startBtn = findViewById(R.id.btnStart);

        startBtn.setOnClickListener(v -> {
            Intent intent = new Intent(OnboardingActivity.this, RegisterActivity.class);
            startActivity(intent);
        });
    }
}