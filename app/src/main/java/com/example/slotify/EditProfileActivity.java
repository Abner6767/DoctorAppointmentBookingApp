package com.example.slotify;

import android.content.SharedPreferences;
import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;

import androidx.appcompat.app.AppCompatActivity;

public class EditProfileActivity extends AppCompatActivity {

    EditText name, age, dob, gender, phone, email;
    Button saveProfile;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_edit_profile);

        name = findViewById(R.id.inputName);
        age = findViewById(R.id.inputAge);
        dob = findViewById(R.id.inputDOB);
        gender = findViewById(R.id.inputGender);
        phone = findViewById(R.id.inputPhone);
        email = findViewById(R.id.inputEmail);

        saveProfile = findViewById(R.id.saveProfile);

        loadProfile();

        saveProfile.setOnClickListener(v -> saveProfile());
    }

    private void loadProfile(){

        SharedPreferences prefs = getSharedPreferences("user_data", MODE_PRIVATE);

        name.setText(prefs.getString("username",""));
        age.setText(prefs.getString("age",""));
        dob.setText(prefs.getString("dob",""));
        gender.setText(prefs.getString("gender",""));
        phone.setText(prefs.getString("phone",""));
        email.setText(prefs.getString("email",""));
    }

    private void saveProfile(){

        SharedPreferences prefs = getSharedPreferences("user_data", MODE_PRIVATE);
        SharedPreferences.Editor editor = prefs.edit();

        editor.putString("username",name.getText().toString());
        editor.putString("age",age.getText().toString());
        editor.putString("dob",dob.getText().toString());
        editor.putString("gender",gender.getText().toString());
        editor.putString("phone",phone.getText().toString());
        editor.putString("email",email.getText().toString());

        editor.apply();

        finish();
    }
}