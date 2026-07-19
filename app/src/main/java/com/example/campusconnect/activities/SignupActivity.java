package com.example.campusconnect.activities;

import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Spinner;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
import com.example.campusconnect.R;

public class SignupActivity extends AppCompatActivity {

    EditText etName, etCollegeId;
    Spinner  spinnerBranch, spinnerYear;
    Button   btnGetStarted;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_signup);

        etName       = findViewById(R.id.etName);
        etCollegeId  = findViewById(R.id.etCollegeId);
        spinnerBranch = findViewById(R.id.spinnerBranch);
        spinnerYear   = findViewById(R.id.spinnerYear);
        btnGetStarted = findViewById(R.id.btnGetStarted);

        String[] branches = {"CSE", "IT", "ECE", "EE", "ME", "CE", "AIML", "DS"};
        spinnerBranch.setAdapter(new ArrayAdapter<>(this,
                android.R.layout.simple_spinner_dropdown_item, branches));

        String[] years = {"First Year", "Second Year", "Third Year", "Fourth Year"};
        spinnerYear.setAdapter(new ArrayAdapter<>(this,
                android.R.layout.simple_spinner_dropdown_item, years));

        btnGetStarted.setOnClickListener(v -> {
            String name      = etName.getText().toString().trim();
            String collegeId = etCollegeId.getText().toString().trim();

            if (name.isEmpty()) {
                etName.setError("Enter your name");
                return;
            }
            if (collegeId.isEmpty()) {
                etCollegeId.setError("Enter your college ID");
                return;
            }

            SharedPreferences.Editor editor =
                    getSharedPreferences("campus_prefs", MODE_PRIVATE).edit();
            editor.putString("student_name", name);
            editor.putString("college_id",   collegeId);
            editor.putString("branch",        spinnerBranch.getSelectedItem().toString());
            editor.putString("year",          spinnerYear.getSelectedItem().toString());
            editor.putBoolean("first_run",    false);
            editor.apply();

            Toast.makeText(this, "Welcome, " + name + "!", Toast.LENGTH_SHORT).show();

            startActivity(new Intent(this, HomeActivity.class));
            finish();
        });
    }
}
