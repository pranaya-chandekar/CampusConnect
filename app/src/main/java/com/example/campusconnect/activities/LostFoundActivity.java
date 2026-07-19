package com.example.campusconnect.activities;

import android.app.DatePickerDialog;
import android.content.Intent;
import android.os.Bundle;
import android.text.Editable;
import android.text.TextWatcher;
import android.widget.*;
import androidx.appcompat.app.AppCompatActivity;
import com.example.campusconnect.R;
import com.example.campusconnect.database.DatabaseHelper;
import java.util.Calendar;

public class LostFoundActivity extends AppCompatActivity {

    EditText   etItemName, etDescription, etLocation, etReportedBy;
    Button     btnPickDate, btnSubmit, btnViewAll;
    TextView   tvSelectedDate;
    String     selectedDate = "";
    DatabaseHelper db;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_lost_found);

        db             = new DatabaseHelper(this);
        etItemName     = findViewById(R.id.etItemName);
        etDescription  = findViewById(R.id.etDescription);
        etLocation     = findViewById(R.id.etLocation);
        etReportedBy   = findViewById(R.id.etReportedBy);
        btnPickDate    = findViewById(R.id.btnPickDate);
        btnSubmit      = findViewById(R.id.btnSubmit);
        btnViewAll     = findViewById(R.id.btnViewAll);
        tvSelectedDate = findViewById(R.id.tvSelectedDate);

        btnPickDate.setOnClickListener(v -> {
            Calendar cal = Calendar.getInstance();
            new DatePickerDialog(this, (view, year, month, day) -> {
                selectedDate = day + "/" + (month + 1) + "/" + year;
                tvSelectedDate.setText("Selected: " + selectedDate);
                tvSelectedDate.setTextColor(getResources().getColor(
                        android.R.color.holo_green_dark, null));
                validateForm();
            }, cal.get(Calendar.YEAR),
                    cal.get(Calendar.MONTH),
                    cal.get(Calendar.DAY_OF_MONTH)).show();
        });

        TextWatcher watcher = new TextWatcher() {
            public void beforeTextChanged(CharSequence s, int i, int c, int a) {}
            public void onTextChanged(CharSequence s, int i, int b, int c) { validateForm(); }
            public void afterTextChanged(Editable s) {}
        };
        etItemName.addTextChangedListener(watcher);
        etLocation.addTextChangedListener(watcher);
        etReportedBy.addTextChangedListener(watcher);

        btnSubmit.setOnClickListener(v -> {
            long result = db.insertLostItem(
                    etItemName.getText().toString().trim(),
                    etDescription.getText().toString().trim(),
                    etLocation.getText().toString().trim(),
                    etReportedBy.getText().toString().trim(),
                    selectedDate);

            if (result != -1) {
                Toast.makeText(this,
                        "Report submitted successfully!", Toast.LENGTH_SHORT).show();
                clearForm();
            } else {
                Toast.makeText(this,
                        "Error submitting report.", Toast.LENGTH_SHORT).show();
            }
        });

        btnViewAll.setOnClickListener(v ->
                startActivity(new Intent(this, AllReportsActivity.class)));
    }

    private void validateForm() {
        boolean ok = !etItemName.getText().toString().trim().isEmpty()
                && !etLocation.getText().toString().trim().isEmpty()
                && !etReportedBy.getText().toString().trim().isEmpty()
                && !selectedDate.isEmpty();
        btnSubmit.setEnabled(ok);
        btnSubmit.setBackgroundTintList(getColorStateList(
                ok ? android.R.color.holo_green_dark
                        : android.R.color.darker_gray));
    }

    private void clearForm() {
        etItemName.setText("");
        etDescription.setText("");
        etLocation.setText("");
        etReportedBy.setText("");
        tvSelectedDate.setText("No date selected");
        tvSelectedDate.setTextColor(getResources().getColor(
                android.R.color.darker_gray, null));
        selectedDate = "";
        btnSubmit.setEnabled(false);
    }
}