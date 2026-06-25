package com.example.slotify;

import android.database.Cursor;
import android.os.Bundle;
import android.widget.*;
import android.content.Intent;
import androidx.appcompat.app.AppCompatActivity;

public class ReviewsActivity extends AppCompatActivity {

    LinearLayout reviewsContainer, navHome, navChat, navBooking, navProfile;
    TextView reviewTitle, backBtn;
    Button btnAddReview;
    DatabaseHelper db;
    SessionManager session;
    String doctor;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_reviews);

        reviewTitle = findViewById(R.id.reviewTitle);
        backBtn = findViewById(R.id.backBtn);
        btnAddReview = findViewById(R.id.btnAddReview);
        reviewsContainer = findViewById(R.id.reviewsContainer);

        navHome = findViewById(R.id.navHome);
        navChat = findViewById(R.id.navChat);
        navBooking = findViewById(R.id.navBooking);
        navProfile = findViewById(R.id.navProfile);

        db = new DatabaseHelper(this);
        session = new SessionManager(this);

        doctor = getIntent().getStringExtra("doctor");
        if (doctor == null) doctor = "Doctor";

        reviewTitle.setText(doctor + " Reviews");

        loadReviews();

        btnAddReview.setOnClickListener(v -> showDialog());
        backBtn.setOnClickListener(v -> finish());

        navHome.setOnClickListener(v -> startActivity(new Intent(this, HomeActivity.class)));
        navChat.setOnClickListener(v -> startActivity(new Intent(this, ChatActivity.class)));
        navBooking.setOnClickListener(v -> startActivity(new Intent(this, MyAppointmentsActivity.class)));
        navProfile.setOnClickListener(v -> startActivity(new Intent(this, ProfileActivity.class)));
    }

    private void loadReviews() {
        reviewsContainer.removeAllViews();
        Cursor cursor = db.getReviews(doctor);

        if (cursor.getCount() == 0) {
            TextView empty = new TextView(this);
            empty.setText("No reviews yet");
            empty.setTextSize(16);
            empty.setPadding(30, 40, 30, 40);
            reviewsContainer.addView(empty);
            return;
        }

        while (cursor.moveToNext()) {
            String user = cursor.getString(cursor.getColumnIndexOrThrow("user"));
            String review = cursor.getString(cursor.getColumnIndexOrThrow("review"));
            int rating = cursor.getInt(cursor.getColumnIndexOrThrow("rating"));

            LinearLayout card = new LinearLayout(this);
            card.setOrientation(LinearLayout.VERTICAL);
            card.setPadding(30, 30, 30, 30);
            card.setBackgroundResource(R.drawable.stats_card);
            card.setElevation(3f);

            TextView userTv = new TextView(this);
            userTv.setText("👤 " + user);
            userTv.setTextSize(15);
            userTv.setTextColor(0xFF111111);

            RatingBar ratingBar = new RatingBar(this);
            ratingBar.setLayoutParams(new LinearLayout.LayoutParams(
                    LinearLayout.LayoutParams.WRAP_CONTENT,
                    LinearLayout.LayoutParams.WRAP_CONTENT));
            ratingBar.setNumStars(5);
            ratingBar.setStepSize(1f);
            ratingBar.setRating(rating);
            ratingBar.setIsIndicator(true);

            TextView reviewTv = new TextView(this);
            reviewTv.setText(review);
            reviewTv.setTextSize(15);
            reviewTv.setTextColor(0xFF333333);
            reviewTv.setPadding(0, 10, 0, 0);

            card.addView(userTv);
            card.addView(ratingBar);
            card.addView(reviewTv);

            LinearLayout.LayoutParams params = new LinearLayout.LayoutParams(
                    LinearLayout.LayoutParams.MATCH_PARENT,
                    LinearLayout.LayoutParams.WRAP_CONTENT);
            params.setMargins(0, 16, 0, 16);
            card.setLayoutParams(params);

            reviewsContainer.addView(card);
        }
        cursor.close();
    }

    private void showDialog() {
        LinearLayout layout = new LinearLayout(this);
        layout.setOrientation(LinearLayout.VERTICAL);
        layout.setPadding(40, 30, 40, 20);

        EditText input = new EditText(this);
        input.setHint("Write your review...");
        layout.addView(input);

        RatingBar ratingBar = new RatingBar(this);
        LinearLayout.LayoutParams params = new LinearLayout.LayoutParams(
                LinearLayout.LayoutParams.WRAP_CONTENT,
                LinearLayout.LayoutParams.WRAP_CONTENT);
        params.setMargins(0, 20, 0, 20);
        ratingBar.setLayoutParams(params);

        ratingBar.setNumStars(5);
        ratingBar.setStepSize(1f);
        ratingBar.setRating(3);
        ratingBar.setIsIndicator(false);

        layout.addView(ratingBar);

        new android.app.AlertDialog.Builder(this)
                .setTitle("Add Review")
                .setView(layout)
                .setPositiveButton("Submit", (d, w) -> {
                    String text = input.getText().toString().trim();
                    int ratingValue = (int) ratingBar.getRating();
                    if (!text.isEmpty()) {
                        String user = session.getName();
                        db.addReview(doctor, user, text, ratingValue);
                        loadReviews();
                        Toast.makeText(this, "Review added", Toast.LENGTH_SHORT).show();
                    }
                })
                .setNegativeButton("Cancel", null)
                .show();
    }
}