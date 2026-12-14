package com.example.habit_02;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;

import java.util.ArrayList;
import java.util.List;

public class DatabaseHelper extends SQLiteOpenHelper {
    private static final String DATABASE_NAME = "habitflow.db";
    private static final int DATABASE_VERSION = 1;

    // Users table
    private static final String TABLE_USERS = "users";
    private static final String COLUMN_USER_ID = "id";
    private static final String COLUMN_USERNAME = "username";
    private static final String COLUMN_PASSWORD = "password";

    // Habits table
    private static final String TABLE_HABITS = "habits";
    private static final String COLUMN_HABIT_ID = "id";
    private static final String COLUMN_HABIT_USERNAME = "username";
    private static final String COLUMN_HABIT_TITLE = "title";
    private static final String COLUMN_HABIT_DESC = "description";
    private static final String COLUMN_HABIT_CATEGORY = "category";
    private static final String COLUMN_HABIT_FREQUENCY = "frequency";
    private static final String COLUMN_HABIT_COMPLETED = "is_completed";

    public DatabaseHelper(Context context) {
        super(context, DATABASE_NAME, null, DATABASE_VERSION);
    }

    @Override
    public void onCreate(SQLiteDatabase db) {
        String CREATE_USERS_TABLE = "CREATE TABLE " + TABLE_USERS + "("
                + COLUMN_USER_ID + " INTEGER PRIMARY KEY AUTOINCREMENT, "
                + COLUMN_USERNAME + " TEXT UNIQUE, "
                + COLUMN_PASSWORD + " TEXT" + ")";
        db.execSQL(CREATE_USERS_TABLE);

        String CREATE_HABITS_TABLE = "CREATE TABLE " + TABLE_HABITS + "("
                + COLUMN_HABIT_ID + " INTEGER PRIMARY KEY AUTOINCREMENT, "
                + COLUMN_HABIT_USERNAME + " TEXT, "
                + COLUMN_HABIT_TITLE + " TEXT, "
                + COLUMN_HABIT_DESC + " TEXT, "
                + COLUMN_HABIT_CATEGORY + " TEXT, "
                + COLUMN_HABIT_FREQUENCY + " TEXT, "
                + COLUMN_HABIT_COMPLETED + " INTEGER" + ")";
        db.execSQL(CREATE_HABITS_TABLE);
    }

    @Override
    public void onUpgrade(SQLiteDatabase db, int oldVersion, int newVersion) {
        db.execSQL("DROP TABLE IF EXISTS " + TABLE_HABITS);
        db.execSQL("DROP TABLE IF EXISTS " + TABLE_USERS);
        onCreate(db);
    }

    public boolean registerUser(String username, String password) {
        SQLiteDatabase db = this.getWritableDatabase();
        ContentValues values = new ContentValues();
        values.put(COLUMN_USERNAME, username);
        values.put(COLUMN_PASSWORD, password);
        long result = db.insert(TABLE_USERS, null, values);
        if (result != -1) {
            // Seed default good habits for new user
            seedDefaultHabits(db, username);
        }
        db.close();
        return result != -1;
    }

    private void seedDefaultHabits(SQLiteDatabase db, String username) {
        String[][] defaultHabits = {
                {"Morning Jog & Stretching", "Energize your body with 20 minutes of cardio and stretching.", "Health & Fitness", "Daily"},
                {"Read 15 Pages", "Expand your mind by reading daily books.", "Learning", "Daily"},
                {"Drink 8 Glasses of Water", "Stay hydrated throughout the day for peak performance.", "Health & Fitness", "Daily"},
                {"Weekly Budget Review", "Review expenses and savings goals.", "Productivity", "Weekly"},
                {"Mindfulness Meditation", "Practice 10 minutes of deep breathing and gratitude.", "Mindfulness", "Daily"}
        };

        for (String[] habit : defaultHabits) {
            ContentValues values = new ContentValues();
            values.put(COLUMN_HABIT_USERNAME, username);
            values.put(COLUMN_HABIT_TITLE, habit[0]);
            values.put(COLUMN_HABIT_DESC, habit[1]);
            values.put(COLUMN_HABIT_CATEGORY, habit[2]);
            values.put(COLUMN_HABIT_FREQUENCY, habit[3]);
            values.put(COLUMN_HABIT_COMPLETED, 0);
            db.insert(TABLE_HABITS, null, values);
        }
    }

    public boolean checkUser(String username, String password) {
        SQLiteDatabase db = this.getReadableDatabase();
        Cursor cursor = db.query(TABLE_USERS,
                new String[]{COLUMN_USER_ID},
                COLUMN_USERNAME + "=? AND " + COLUMN_PASSWORD + "=?",
                new String[]{username, password},
                null, null, null);
        int count = cursor.getCount();
        cursor.close();
        db.close();
        return count > 0;
    }

    public boolean checkUserExists(String username) {
        SQLiteDatabase db = this.getReadableDatabase();
        Cursor cursor = db.query(TABLE_USERS,
                new String[]{COLUMN_USER_ID},
                COLUMN_USERNAME + "=?",
                new String[]{username},
                null, null, null);
        int count = cursor.getCount();
        cursor.close();
        db.close();
        return count > 0;
    }

    public boolean updatePassword(String username, String newPassword) {
        SQLiteDatabase db = this.getWritableDatabase();
        ContentValues values = new ContentValues();
        values.put(COLUMN_PASSWORD, newPassword);
        int rows = db.update(TABLE_USERS, values, COLUMN_USERNAME + "=?", new String[]{username});
        db.close();
        return rows > 0;
    }

    public long addHabit(String username, String title, String description, String category, String frequency, boolean isCompleted) {
        SQLiteDatabase db = this.getWritableDatabase();
        ContentValues values = new ContentValues();
        values.put(COLUMN_HABIT_USERNAME, username);
        values.put(COLUMN_HABIT_TITLE, title);
        values.put(COLUMN_HABIT_DESC, description);
        values.put(COLUMN_HABIT_CATEGORY, category);
        values.put(COLUMN_HABIT_FREQUENCY, frequency);
        values.put(COLUMN_HABIT_COMPLETED, isCompleted ? 1 : 0);
        long id = db.insert(TABLE_HABITS, null, values);
        db.close();
        return id;
    }

    public int updateHabit(Habit habit) {
        SQLiteDatabase db = this.getWritableDatabase();
        ContentValues values = new ContentValues();
        values.put(COLUMN_HABIT_TITLE, habit.getTitle());
        values.put(COLUMN_HABIT_DESC, habit.getDescription());
        values.put(COLUMN_HABIT_CATEGORY, habit.getCategory());
        values.put(COLUMN_HABIT_FREQUENCY, habit.getFrequency());
        values.put(COLUMN_HABIT_COMPLETED, habit.isCompleted() ? 1 : 0);
        int rows = db.update(TABLE_HABITS, values, COLUMN_HABIT_ID + "=?", new String[]{String.valueOf(habit.getId())});
        db.close();
        return rows;
    }

    public void deleteHabit(int habitId) {
        SQLiteDatabase db = this.getWritableDatabase();
        db.delete(TABLE_HABITS, COLUMN_HABIT_ID + "=?", new String[]{String.valueOf(habitId)});
        db.close();
    }

    public List<Habit> getAllHabits(String username) {
        List<Habit> habitList = new ArrayList<>();
        SQLiteDatabase db = this.getReadableDatabase();
        Cursor cursor = db.query(TABLE_HABITS, null,
                COLUMN_HABIT_USERNAME + "=?",
                new String[]{username},
                null, null, COLUMN_HABIT_ID + " DESC");

        if (cursor.moveToFirst()) {
            do {
                int id = cursor.getInt(cursor.getColumnIndexOrThrow(COLUMN_HABIT_ID));
                String title = cursor.getString(cursor.getColumnIndexOrThrow(COLUMN_HABIT_TITLE));
                String desc = cursor.getString(cursor.getColumnIndexOrThrow(COLUMN_HABIT_DESC));
                String category = cursor.getString(cursor.getColumnIndexOrThrow(COLUMN_HABIT_CATEGORY));
                String frequency = cursor.getString(cursor.getColumnIndexOrThrow(COLUMN_HABIT_FREQUENCY));
                boolean isCompleted = cursor.getInt(cursor.getColumnIndexOrThrow(COLUMN_HABIT_COMPLETED)) == 1;

                habitList.add(new Habit(id, username, title, desc, category, frequency, isCompleted));
            } while (cursor.moveToNext());
        }
        cursor.close();
        db.close();
        return habitList;
    }
}
