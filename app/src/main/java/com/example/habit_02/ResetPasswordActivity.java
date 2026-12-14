package com.example.habit_02;

import android.os.Bundle;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import com.google.android.material.button.MaterialButton;
import com.google.android.material.textfield.TextInputEditText;

public class ResetPasswordActivity extends AppCompatActivity {

    private TextInputEditText etNewPassword;
    private DatabaseHelper dbHelper;
    private String username;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_reset_password);

        dbHelper = new DatabaseHelper(this);
        username = getIntent().getStringExtra("username");

        etNewPassword = findViewById(R.id.etNewPassword);
        MaterialButton btnUpdatePassword = findViewById(R.id.btnUpdatePassword);

        btnUpdatePassword.setOnClickListener(v -> {
            String newPassword = etNewPassword.getText() != null ? etNewPassword.getText().toString().trim() : "";
            if (newPassword.isEmpty()) {
                Toast.makeText(this, "Please enter new password", Toast.LENGTH_SHORT).show();
                return;
            }

            boolean updated = dbHelper.updatePassword(username, newPassword);
            if (updated) {
                Toast.makeText(this, "Password reset successful", Toast.LENGTH_SHORT).show();
                finish();
            } else {
                Toast.makeText(this, "Password reset failed", Toast.LENGTH_SHORT).show();
            }
        });
    }
}
