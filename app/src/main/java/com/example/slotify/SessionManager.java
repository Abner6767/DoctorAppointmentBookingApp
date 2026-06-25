package com.example.slotify;

import android.content.Context;
import android.content.SharedPreferences;

public class SessionManager {

    private SharedPreferences prefs;
    private SharedPreferences.Editor editor;

    public SessionManager(Context context) {
        prefs = context.getSharedPreferences("session", Context.MODE_PRIVATE);
        editor = prefs.edit();
    }

    public void createSession(String email, String name) {
        editor.putString("email", email);
        editor.putString("name", name);
        editor.apply();
    }

    public String getEmail() {
        return prefs.getString("email", "");
    }

    public String getName() {
        return prefs.getString("name", "User");
    }

    public void updateName(String name) {
        editor.putString("name", name);
        editor.apply();
    }

    public boolean isLoggedIn() {
        String email = prefs.getString("email", null);
        return email != null && !email.isEmpty();
    }

    public void logout() {
        editor.clear();
        editor.apply();
    }
}