package com.example.slotify;

import android.database.Cursor;
import android.os.Bundle;
import android.text.TextUtils;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

public class EditProfileActivity extends AppCompatActivity {

    EditText inputName, inputAge, inputDOB, inputGender, inputPhone;
    TextView inputEmail, backBtn;
    Button saveProfile;

    SessionManager session;
    DatabaseHelper db;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_edit_profile);

        session = new SessionManager(this);
        db = new DatabaseHelper(this);

        inputName = findViewById(R.id.inputName);
        inputAge = findViewById(R.id.inputAge);
        inputDOB = findViewById(R.id.inputDOB);
        inputGender = findViewById(R.id.inputGender);
        inputPhone = findViewById(R.id.inputPhone);
        inputEmail = findViewById(R.id.inputEmail);
        saveProfile = findViewById(R.id.saveProfile);
        backBtn = findViewById(R.id.backBtn);

        backBtn.setOnClickListener(v -> finish());

        loadProfile();

        saveProfile.setOnClickListener(v -> saveProfileData());
    }

    private void loadProfile() {

        Cursor cursor = db.getUserByEmail(session.getEmail());

        if (cursor != null && cursor.moveToFirst()) {

            String name = cursor.getString(cursor.getColumnIndexOrThrow("name"));
            String age = cursor.getString(cursor.getColumnIndexOrThrow("age"));
            String dob = cursor.getString(cursor.getColumnIndexOrThrow("dob"));
            String gender = cursor.getString(cursor.getColumnIndexOrThrow("gender"));
            String phone = cursor.getString(cursor.getColumnIndexOrThrow("phone"));

            inputName.setText(name);

            if (age != null) inputAge.setText(age);
            if (dob != null) inputDOB.setText(dob);
            if (gender != null) inputGender.setText(gender);
            if (phone != null) inputPhone.setText(phone);

            inputEmail.setText(session.getEmail());
        }

        if (cursor != null) cursor.close();
    }

    private void saveProfileData() {

        String name = inputName.getText().toString().trim();
        String age = inputAge.getText().toString().trim();
        String dob = inputDOB.getText().toString().trim();
        String gender = inputGender.getText().toString().trim();
        String phone = inputPhone.getText().toString().trim();

        if (TextUtils.isEmpty(name)) {
            inputName.setError("Name required");
            return;
        }

        if (!phone.isEmpty() && phone.length() != 10) {
            inputPhone.setError("Enter valid phone");
            return;
        }

        boolean updated = db.updateUserProfile(
                session.getEmail(),
                name,
                age,
                dob,
                gender,
                phone
        );


        if (updated) {
            session.updateName(name);
            Toast.makeText(this, "Profile updated", Toast.LENGTH_SHORT).show();
            finish();
        } else {
            Toast.makeText(this, "Update failed", Toast.LENGTH_SHORT).show();
        }
    }

}