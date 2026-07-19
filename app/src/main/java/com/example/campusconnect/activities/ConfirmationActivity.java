package com.example.campusconnect.activities;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import com.example.campusconnect.R;

public class ConfirmationActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_confirmation);

        String name  = getIntent().getStringExtra("student_name");
        String phone = getIntent().getStringExtra("phone");
        String event = getIntent().getStringExtra("event_name");
        String date  = getIntent().getStringExtra("event_date");
        String slot  = getIntent().getStringExtra("time_slot");

        ((TextView) findViewById(R.id.tvName)) .setText("Name:  " + name);
        ((TextView) findViewById(R.id.tvPhone)).setText("Phone: " + phone);
        ((TextView) findViewById(R.id.tvEvent)).setText("Event: " + event);
        ((TextView) findViewById(R.id.tvDate)) .setText("Date:  " + date);
        ((TextView) findViewById(R.id.tvSlot)) .setText("Slot:  " + slot);

        Button btnShare = findViewById(R.id.btnShare);
        btnShare.setOnClickListener(v -> {
            String message = "I just registered for " + event +
                    " on " + date + " (" + slot + " slot) at RBU!";
            Intent share = new Intent(Intent.ACTION_SEND);
            share.setType("text/plain");
            share.putExtra(Intent.EXTRA_TEXT, message);
            startActivity(Intent.createChooser(share, "Share via"));
        });

        findViewById(R.id.btnBack).setOnClickListener(v -> {
            startActivity(new Intent(this, HomeActivity.class));
            finish();
        });
    }
}