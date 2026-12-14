package com.example.habit_02;

import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import com.google.android.material.button.MaterialButton;

import java.util.List;

public class ProfileActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_profile);

        SharedPreferences prefs = getSharedPreferences("HabitPrefs", MODE_PRIVATE);
        String username = prefs.getString("current_user", "User");

        TextView tvUsername = findViewById(R.id.tvProfileUsername);
        TextView tvStats = findViewById(R.id.tvProfileStats);
        MaterialButton btnLogout = findViewById(R.id.btnLogoutProfile);

        tvUsername.setText(username);

        DatabaseHelper dbHelper = new DatabaseHelper(this);
        List<Habit> habits = dbHelper.getAllHabits(username);
        int total = habits.size();
        long completedCount = habits.stream().filter(Habit::isCompleted).count();

        tvStats.setText("Total Habits: " + total + " | Completed: " + completedCount);

        btnLogout.setOnClickListener(v -> {
            prefs.edit().putBoolean("is_logged_in", false).remove("current_user").apply();
            Toast.makeText(this, "Logged out successfully", Toast.LENGTH_SHORT).show();
            Intent intent = new Intent(ProfileActivity.this, LoginActivity.class);
            intent.setFlags(Intent.FLAG_ACTIVITY_NEW_TASK | Intent.FLAG_ACTIVITY_CLEAR_TASK);
            startActivity(intent);
            finish();
        });
    }
}
