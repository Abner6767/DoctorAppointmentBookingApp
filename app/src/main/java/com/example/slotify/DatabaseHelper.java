package com.example.slotify;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;

public class DatabaseHelper extends SQLiteOpenHelper {

    public static final String DB_NAME = "slotify.db";
    public static final int DB_VERSION = 3;

    public DatabaseHelper(Context context) {
        super(context, DB_NAME, null, DB_VERSION);
    }

    @Override
    public void onCreate(SQLiteDatabase db) {

        // USERS TABLE
        db.execSQL("CREATE TABLE users (" +
                "id INTEGER PRIMARY KEY AUTOINCREMENT," +
                "name TEXT," +
                "email TEXT UNIQUE," +
                "password TEXT," +
                "age TEXT," +
                "dob TEXT," +
                "gender TEXT," +
                "phone TEXT)");

        // APPOINTMENTS TABLE
        db.execSQL("CREATE TABLE appointments (" +
                "id INTEGER PRIMARY KEY AUTOINCREMENT," +
                "user_email TEXT," +
                "doctor TEXT," +
                "specialty TEXT," +
                "date TEXT," +
                "time TEXT," +
                "location TEXT)");

        // REVIEWS TABLE
        db.execSQL("CREATE TABLE reviews (" +
                "id INTEGER PRIMARY KEY AUTOINCREMENT," +
                "doctor TEXT," +
                "user TEXT," +
                "review TEXT," +
                "rating INTEGER)");
    }

    @Override
    public void onUpgrade(SQLiteDatabase db, int oldVersion, int newVersion) {

        db.execSQL("DROP TABLE IF EXISTS users");
        db.execSQL("DROP TABLE IF EXISTS appointments");
        db.execSQL("DROP TABLE IF EXISTS reviews");

        onCreate(db);
    }

    // ===================== USER =====================

    public boolean registerUser(String name, String email, String password) {

        SQLiteDatabase db = this.getWritableDatabase();

        ContentValues cv = new ContentValues();
        cv.put("name", name);
        cv.put("email", email);
        cv.put("password", password);

        long result = db.insert("users", null, cv);

        return result != -1;
    }

    public boolean loginUser(String email, String password) {

        SQLiteDatabase db = this.getReadableDatabase();

        Cursor cursor = db.rawQuery(
                "SELECT * FROM users WHERE email=? AND password=?",
                new String[]{email, password}
        );

        boolean exists = cursor.getCount() > 0;

        cursor.close();

        return exists;
    }

    public boolean emailExists(String email) {

        SQLiteDatabase db = this.getReadableDatabase();

        Cursor cursor = db.rawQuery(
                "SELECT * FROM users WHERE email=?",
                new String[]{email}
        );

        boolean exists = cursor.getCount() > 0;

        cursor.close();

        return exists;
    }

    public Cursor getUserByEmail(String email) {

        SQLiteDatabase db = this.getReadableDatabase();

        return db.rawQuery(
                "SELECT * FROM users WHERE email=?",
                new String[]{email}
        );
    }

    public boolean updateUserProfile(String email,
                                     String name,
                                     String age,
                                     String dob,
                                     String gender,
                                     String phone) {

        SQLiteDatabase db = this.getWritableDatabase();

        ContentValues cv = new ContentValues();
        cv.put("name", name);
        cv.put("age", age);
        cv.put("dob", dob);
        cv.put("gender", gender);
        cv.put("phone", phone);

        int rows = db.update("users", cv, "email=?", new String[]{email});

        return rows > 0;
    }

    // ===================== APPOINTMENTS =====================

    public boolean bookAppointment(String email,
                                   String doctor,
                                   String specialty,
                                   String date,
                                   String time,
                                   String location) {

        SQLiteDatabase db = this.getWritableDatabase();

        ContentValues cv = new ContentValues();
        cv.put("user_email", email);
        cv.put("doctor", doctor);
        cv.put("specialty", specialty);
        cv.put("date", date);
        cv.put("time", time);
        cv.put("location", location);

        long result = db.insert("appointments", null, cv);

        return result != -1;
    }

    public Cursor getUserAppointments(String email) {

        SQLiteDatabase db = this.getReadableDatabase();

        return db.rawQuery(
                "SELECT * FROM appointments WHERE user_email=?",
                new String[]{email}
        );
    }

    public boolean deleteAppointment(int id) {

        SQLiteDatabase db = this.getWritableDatabase();

        int rows = db.delete("appointments", "id=?", new String[]{String.valueOf(id)});

        return rows > 0;
    }

    // ===================== REVIEWS =====================

    public void addReview(String doctor, String user, String review, int rating) {

        SQLiteDatabase db = this.getWritableDatabase();

        ContentValues cv = new ContentValues();
        cv.put("doctor", doctor);
        cv.put("user", user);
        cv.put("review", review);
        cv.put("rating", rating);

        db.insert("reviews", null, cv);
    }

    public Cursor getReviews(String doctor) {

        SQLiteDatabase db = this.getReadableDatabase();

        return db.rawQuery(
                "SELECT * FROM reviews WHERE doctor=?",
                new String[]{doctor}
        );
    }

    public float getAverageRating(String doctor) {

        SQLiteDatabase db = this.getReadableDatabase();

        Cursor cursor = db.rawQuery(
                "SELECT AVG(rating) as avg_rating FROM reviews WHERE doctor=?",
                new String[]{doctor}
        );

        float avg = 0;

        if (cursor.moveToFirst()) {
            avg = cursor.getFloat(cursor.getColumnIndexOrThrow("avg_rating"));
        }

        cursor.close();

        return avg;
    }

    public void insertFakeReviewsIfEmpty(String doctor) {

        SQLiteDatabase db = this.getReadableDatabase();

        Cursor cursor = db.rawQuery(
                "SELECT * FROM reviews WHERE doctor=?",
                new String[]{doctor}
        );

        if (cursor.getCount() == 0) {

            addReview(doctor, "Rahul", "Very professional doctor", 5);
            addReview(doctor, "Anita", "Explained everything clearly", 4);
            addReview(doctor, "Karan", "Good experience overall", 5);
        }

        cursor.close();
    }
}