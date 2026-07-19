package com.example.campusconnect.activities;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import com.example.campusconnect.R;

public class QuizResultActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_quiz_result);

        int score = getIntent().getIntExtra("score", 0);
        int total = getIntent().getIntExtra("total", 5);

        TextView tvScore   = findViewById(R.id.tvScore);
        TextView tvResult  = findViewById(R.id.tvResult);
        TextView tvMessage = findViewById(R.id.tvMessage);

        tvScore.setText(score + " / " + total);

        if (score == total) {
            tvResult.setText("Perfect!");
            tvResult.setTextColor(getColor(android.R.color.holo_green_dark));
            tvMessage.setText("Outstanding! You know RCOEM inside out.");
        } else if (score >= 3) {
            tvResult.setText("Passed");
            tvResult.setTextColor(getColor(android.R.color.holo_green_dark));
            tvMessage.setText("Good job! Keep learning more about your college.");
        } else {
            tvResult.setText("Try Again");
            tvResult.setTextColor(getColor(android.R.color.holo_red_dark));
            tvMessage.setText("Don't worry! Brush up and give it another shot.");
        }

        findViewById(R.id.btnTryAgain).setOnClickListener(v -> {
            startActivity(new Intent(this, CollegeQuizActivity.class));
            finish();
        });

        findViewById(R.id.btnHome).setOnClickListener(v -> {
            startActivity(new Intent(this, HomeActivity.class));
            finish();
        });
    }
}