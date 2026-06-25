package com.example.slotify;

import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.widget.Button;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

public class LocationActivity extends AppCompatActivity {

    Button directionsBtn;
    TextView locationText;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_location);

        directionsBtn = findViewById(R.id.directionsBtn);
        locationText = findViewById(R.id.locationText);

        final String location = getIntent().getStringExtra("location") != null
                ? getIntent().getStringExtra("location")
                : "Mumbai";

        // show location on screen
        locationText.setText(location);

        directionsBtn.setOnClickListener(v -> {
            try {
                String uri = "geo:0,0?q=" + Uri.encode(location);
                startActivity(new Intent(Intent.ACTION_VIEW, Uri.parse(uri)));
            } catch (Exception e) {
                Toast.makeText(this, "Error opening map", Toast.LENGTH_SHORT).show();
            }
        });
    }
}