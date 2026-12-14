package com.example.habit_02;

import android.content.SharedPreferences;
import android.os.Bundle;
import android.widget.ArrayAdapter;
import android.widget.Spinner;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import com.google.android.material.button.MaterialButton;
import com.google.android.material.textfield.TextInputEditText;

public class AddHabitActivity extends AppCompatActivity {

    private TextInputEditText etTitle, etDescription;
    private Spinner spinnerCategory, spinnerFrequency;
    private DatabaseHelper dbHelper;
    private String username;
    private Habit habitToEdit;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_add_habit);

        dbHelper = new DatabaseHelper(this);
        SharedPreferences prefs = getSharedPreferences("HabitPrefs", MODE_PRIVATE);
        username = prefs.getString("current_user", "default");

        etTitle = findViewById(R.id.etHabitTitle);
        etDescription = findViewById(R.id.etHabitDescription);
        spinnerCategory = findViewById(R.id.spinnerCategory);
        spinnerFrequency = findViewById(R.id.spinnerFrequency);
        MaterialButton btnSave = findViewById(R.id.btnSaveHabit);
        MaterialButton btnCancel = findViewById(R.id.btnCancel);
        TextView tvHeader = findViewById(R.id.tvAddHabitTitle);

        // Populate Spinners
        ArrayAdapter<CharSequence> categoryAdapter = ArrayAdapter.createFromResource(this,
                R.array.habit_categories, android.R.layout.simple_spinner_item);
        categoryAdapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
        spinnerCategory.setAdapter(categoryAdapter);

        ArrayAdapter<CharSequence> freqAdapter = ArrayAdapter.createFromResource(this,
                R.array.habit_frequencies, android.R.layout.simple_spinner_item);
        freqAdapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
        spinnerFrequency.setAdapter(freqAdapter);

        habitToEdit = (Habit) getIntent().getSerializableExtra("habit");
        if (habitToEdit != null) {
            tvHeader.setText(R.string.edit_habit);
            etTitle.setText(habitToEdit.getTitle());
            etDescription.setText(habitToEdit.getDescription());
            setSpinnerSelection(spinnerCategory, habitToEdit.getCategory());
            setSpinnerSelection(spinnerFrequency, habitToEdit.getFrequency());
        }

        btnSave.setOnClickListener(v -> {
            String title = etTitle.getText() != null ? etTitle.getText().toString().trim() : "";
            String description = etDescription.getText() != null ? etDescription.getText().toString().trim() : "";
            String category = spinnerCategory.getSelectedItem().toString();
            String frequency = spinnerFrequency.getSelectedItem().toString();

            if (title.isEmpty()) {
                Toast.makeText(this, "Please enter a habit title", Toast.LENGTH_SHORT).show();
                return;
            }

            if (habitToEdit == null) {
                dbHelper.addHabit(username, title, description, category, frequency, false);
                Toast.makeText(this, "Habit added", Toast.LENGTH_SHORT).show();
            } else {
                habitToEdit.setTitle(title);
                habitToEdit.setDescription(description);
                habitToEdit.setCategory(category);
                habitToEdit.setFrequency(frequency);
                dbHelper.updateHabit(habitToEdit);
                Toast.makeText(this, "Habit updated", Toast.LENGTH_SHORT).show();
            }
            finish();
        });

        btnCancel.setOnClickListener(v -> finish());
    }

    private void setSpinnerSelection(Spinner spinner, String value) {
        for (int i = 0; i < spinner.getCount(); i++) {
            if (spinner.getItemAtPosition(i).toString().equalsIgnoreCase(value)) {
                spinner.setSelection(i);
                break;
            }
        }
    }
}
