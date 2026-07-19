package com.example.campusconnect.activities;

import android.app.DatePickerDialog;
import android.content.Intent;
import android.os.Bundle;
import android.text.Editable;
import android.text.TextWatcher;
import android.widget.*;
import androidx.appcompat.app.AppCompatActivity;
import com.example.campusconnect.R;
import java.util.Calendar;

public class EventRegistrationActivity extends AppCompatActivity {

    EditText    etStudentName, etPhone;
    Spinner     spinnerEvent;
    Button      btnPickDate, btnRegister;
    TextView    tvSelectedDate;
    RadioGroup  radioGroupSlot;

    String selectedDate = "";

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_event_registration);

        etStudentName  = findViewById(R.id.etStudentName);
        etPhone        = findViewById(R.id.etPhone);
        spinnerEvent   = findViewById(R.id.spinnerEvent);
        btnPickDate    = findViewById(R.id.btnPickDate);
        btnRegister    = findViewById(R.id.btnRegister);
        tvSelectedDate = findViewById(R.id.tvSelectedDate);
        radioGroupSlot = findViewById(R.id.radioGroupSlot);

        String[] events = {"Sports Day", "Cultural Fest", "Tech Symposium",
                "Workshop", "Annual Day", "Hackathon"};
        spinnerEvent.setAdapter(new ArrayAdapter<>(this,
                android.R.layout.simple_spinner_dropdown_item, events));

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
        etStudentName.addTextChangedListener(watcher);
        etPhone.addTextChangedListener(watcher);

        radioGroupSlot.setOnCheckedChangeListener((group, id) -> validateForm());

        btnRegister.setOnClickListener(v -> {
            String slot = ((RadioButton) findViewById(
                    radioGroupSlot.getCheckedRadioButtonId())).getText().toString();

            Toast.makeText(this,
                    "Registered for " + spinnerEvent.getSelectedItem(),
                    Toast.LENGTH_SHORT).show();

            Intent intent = new Intent(this, ConfirmationActivity.class);
            intent.putExtra("student_name", etStudentName.getText().toString().trim());
            intent.putExtra("phone",        etPhone.getText().toString().trim());
            intent.putExtra("event_name",   spinnerEvent.getSelectedItem().toString());
            intent.putExtra("event_date",   selectedDate);
            intent.putExtra("time_slot",    slot);
            startActivity(intent);
        });
    }

    private void validateForm() {
        boolean nameOk  = !etStudentName.getText().toString().trim().isEmpty();
        boolean phoneOk = etPhone.getText().toString().trim().length() == 10;
        boolean dateOk  = !selectedDate.isEmpty();
        boolean slotOk  = radioGroupSlot.getCheckedRadioButtonId() != -1;

        btnRegister.setEnabled(nameOk && phoneOk && dateOk && slotOk);
        btnRegister.setBackgroundTintList(getColorStateList(
                (nameOk && phoneOk && dateOk && slotOk)
                        ? android.R.color.holo_green_dark
                        : android.R.color.darker_gray));
    }
}