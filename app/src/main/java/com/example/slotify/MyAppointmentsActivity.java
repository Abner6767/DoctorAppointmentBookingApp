package com.example.slotify;

import android.database.Cursor;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
import android.widget.Toast;
import android.content.Intent;

import androidx.appcompat.app.AppCompatActivity;

public class MyAppointmentsActivity extends AppCompatActivity {

    LinearLayout appointmentsContainer, emptyLayout;
    TextView emptyText, backBtn;

    LinearLayout navHome, navChat, navBooking, navProfile;

    SessionManager session;
    DatabaseHelper db;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.myappointments);

        appointmentsContainer = findViewById(R.id.appointmentsContainer);
        emptyText = findViewById(R.id.emptyText);
        emptyLayout = findViewById(R.id.emptyLayout);
        backBtn = findViewById(R.id.backBtn);

        navHome = findViewById(R.id.navHome);
        navChat = findViewById(R.id.navChat);
        navBooking = findViewById(R.id.navBooking);
        navProfile = findViewById(R.id.navProfile);

        session = new SessionManager(this);
        db = new DatabaseHelper(this);

        loadAppointments();

        backBtn.setOnClickListener(v -> finish());

        navHome.setOnClickListener(v ->
                startActivity(new Intent(this, HomeActivity.class)));

        navChat.setOnClickListener(v ->
                startActivity(new Intent(this, ChatActivity.class)));

        navBooking.setOnClickListener(v -> {});

        navProfile.setOnClickListener(v ->
                startActivity(new Intent(this, ProfileActivity.class)));
    }

    private void loadAppointments() {

        appointmentsContainer.removeAllViews();

        Cursor cursor = db.getReadableDatabase().rawQuery(
                "SELECT * FROM appointments WHERE user_email=?",
                new String[]{session.getEmail()}
        );

        if (cursor.getCount() == 0) {
            emptyLayout.setVisibility(View.VISIBLE);
            cursor.close();
            return;
        }

        emptyLayout.setVisibility(View.GONE);

        while (cursor.moveToNext()) {

            int id = cursor.getInt(cursor.getColumnIndexOrThrow("id"));
            String doctor = cursor.getString(cursor.getColumnIndexOrThrow("doctor"));
            String date = cursor.getString(cursor.getColumnIndexOrThrow("date"));
            String time = cursor.getString(cursor.getColumnIndexOrThrow("time"));
            String location = cursor.getString(cursor.getColumnIndexOrThrow("location"));

            View card = LayoutInflater.from(this)
                    .inflate(R.layout.appointment_card, appointmentsContainer, false);

            ((TextView) card.findViewById(R.id.cardDoctor)).setText(doctor);
            ((TextView) card.findViewById(R.id.cardDate)).setText("📅 " + date);
            ((TextView) card.findViewById(R.id.cardTime)).setText("🕐 " + time);
            TextView locationView = card.findViewById(R.id.cardLocation);

            locationView.setText("📍 " + location);

            locationView.setOnClickListener(v -> {
                try {
                    String uri = "geo:0,0?q=" + android.net.Uri.encode(location);
                    Intent mapIntent = new Intent(Intent.ACTION_VIEW, android.net.Uri.parse(uri));
                    startActivity(mapIntent);
                } catch (Exception e) {
                    Toast.makeText(this, "Unable to open maps", Toast.LENGTH_SHORT).show();
                }
            });

            card.findViewById(R.id.btnCancel).setOnClickListener(v -> {
                db.getWritableDatabase().delete("appointments", "id=?", new String[]{String.valueOf(id)});
                Toast.makeText(this, "Cancelled", Toast.LENGTH_SHORT).show();
                loadAppointments();
            });

            appointmentsContainer.addView(card);
        }

        cursor.close();
    }
}