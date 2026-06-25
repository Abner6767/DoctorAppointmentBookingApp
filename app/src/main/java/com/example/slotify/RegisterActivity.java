package com.example.slotify;

import android.content.Intent;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.Patterns;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ProgressBar;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

public class RegisterActivity extends AppCompatActivity {

    EditText nameInput, emailRegister, passwordRegister, confirmPassword;
    Button btnRegister;
    TextView loginLink;
    ProgressBar progressBar;
    DatabaseHelper db;
    SessionManager session;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_register);

        db = new DatabaseHelper(this);
        session = new SessionManager(this);

        nameInput = findViewById(R.id.nameInput);
        emailRegister = findViewById(R.id.emailRegister);
        passwordRegister = findViewById(R.id.passwordRegister);
        confirmPassword = findViewById(R.id.confirmPassword);
        btnRegister = findViewById(R.id.btnRegister);
        loginLink = findViewById(R.id.loginLink);
        progressBar = findViewById(R.id.progressBar);

        btnRegister.setOnClickListener(v -> attemptRegister());

        loginLink.setOnClickListener(v -> {
            startActivity(new Intent(this, LoginActivity.class));
            finish();
        });
    }

    private void attemptRegister() {
        String name = nameInput.getText().toString().trim();
        String email = emailRegister.getText().toString().trim();
        String password = passwordRegister.getText().toString().trim();
        String confirm = confirmPassword.getText().toString().trim();

        nameInput.setError(null);
        emailRegister.setError(null);
        passwordRegister.setError(null);
        confirmPassword.setError(null);

        if (TextUtils.isEmpty(name) || name.length() < 2) {
            nameInput.setError("Enter your full name");
            nameInput.requestFocus();
            return;
        }

        if (TextUtils.isEmpty(email) || !Patterns.EMAIL_ADDRESS.matcher(email).matches()) {
            emailRegister.setError("Enter a valid email address");
            emailRegister.requestFocus();
            return;
        }


        if (TextUtils.isEmpty(password)) {
            passwordRegister.setError("Password required");
            passwordRegister.requestFocus();
            return;
        }

        if (password.length() < 8) {
            passwordRegister.setError("Minimum 8 characters required");
            passwordRegister.requestFocus();
            return;
        }

        if (!password.matches(".*[A-Z].*")) {
            passwordRegister.setError("Add at least 1 uppercase letter");
            passwordRegister.requestFocus();
            return;
        }

        if (!password.matches(".*[a-z].*")) {
            passwordRegister.setError("Add at least 1 lowercase letter");
            passwordRegister.requestFocus();
            return;
        }

        if (!password.matches(".*\\d.*")) {
            passwordRegister.setError("Add at least 1 number");
            passwordRegister.requestFocus();
            return;
        }

        if (!password.matches(".*[@#$%^&+=!].*")) {
            passwordRegister.setError("Add at least 1 special character");
            passwordRegister.requestFocus();
            return;
        }

        if (!password.equals(confirm)) {
            confirmPassword.setError("Passwords do not match");
            confirmPassword.requestFocus();
            return;
        }

        if (db.emailExists(email)) {
            emailRegister.setError("This email is already registered");
            emailRegister.requestFocus();
            return;
        }

        progressBar.setVisibility(View.VISIBLE);
        btnRegister.setEnabled(false);

        boolean success = db.registerUser(name, email, password);

        progressBar.setVisibility(View.GONE);
        btnRegister.setEnabled(true);

        if (success) {
            session.createSession(email, name);
            Toast.makeText(this, "Account created successfully!", Toast.LENGTH_SHORT).show();
            Intent intent = new Intent(this, HomeActivity.class);
            intent.addFlags(Intent.FLAG_ACTIVITY_NEW_TASK | Intent.FLAG_ACTIVITY_CLEAR_TASK);
            startActivity(intent);
        } else {
            Toast.makeText(this, "Registration failed. Try again.", Toast.LENGTH_SHORT).show();
        }
    }
}