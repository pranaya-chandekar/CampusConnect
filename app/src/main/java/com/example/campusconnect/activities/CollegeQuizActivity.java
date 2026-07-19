package com.example.campusconnect.activities;

import android.app.NotificationChannel;
import android.app.NotificationManager;
import android.app.PendingIntent;
import android.content.Intent;
import android.os.Build;
import android.os.Bundle;
import android.widget.*;
import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.app.NotificationCompat;
import androidx.core.app.NotificationManagerCompat;
import com.example.campusconnect.R;

public class CollegeQuizActivity extends AppCompatActivity {

    RadioGroup rg1, rg2, rg3, rg4, rg5;

    final int[] correctAnswers = {
            R.id.q1a,
            R.id.q2c,
            R.id.q3b,
            R.id.q4b,
            R.id.q5b
    };

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_quiz);

        rg1 = findViewById(R.id.rg1);
        rg2 = findViewById(R.id.rg2);
        rg3 = findViewById(R.id.rg3);
        rg4 = findViewById(R.id.rg4);
        rg5 = findViewById(R.id.rg5);

        createNotificationChannel();

        findViewById(R.id.btnSubmitQuiz).setOnClickListener(v -> showSubmitDialog());
    }

    private void showSubmitDialog() {
        new AlertDialog.Builder(this)
                .setTitle("Submit Quiz?")
                .setMessage("Are you sure you want to submit? You cannot change answers after this.")
                .setPositiveButton("Yes, Submit", (dialog, which) -> {
                    int score = calculateScore();
                    sendResultNotification(score);
                })
                .setNegativeButton("Cancel", (dialog, which) -> dialog.dismiss())
                .show();
    }

    private int calculateScore() {
        RadioGroup[] groups = {rg1, rg2, rg3, rg4, rg5};
        int score = 0;
        for (int i = 0; i < groups.length; i++) {
            if (groups[i].getCheckedRadioButtonId() == correctAnswers[i]) {
                score++;
            }
        }
        return score;
    }

    private void sendResultNotification(int score) {
        Intent resultIntent = new Intent(this, QuizResultActivity.class);
        resultIntent.putExtra("score", score);
        resultIntent.putExtra("total", 5);
        resultIntent.setFlags(Intent.FLAG_ACTIVITY_NEW_TASK |
                Intent.FLAG_ACTIVITY_CLEAR_TASK);

        PendingIntent pendingIntent = PendingIntent.getActivity(
                this, 0, resultIntent,
                PendingIntent.FLAG_UPDATE_CURRENT | PendingIntent.FLAG_IMMUTABLE);

        NotificationCompat.Builder builder =
                new NotificationCompat.Builder(this, "quiz_channel")
                        .setSmallIcon(android.R.drawable.ic_dialog_info)
                        .setContentTitle("CampusConnect Quiz")
                        .setContentText("Your results are ready! Score: " + score + "/5")
                        .setPriority(NotificationCompat.PRIORITY_HIGH)
                        .setAutoCancel(true)
                        .setContentIntent(pendingIntent);

        try {
            NotificationManagerCompat.from(this).notify(1, builder.build());
        } catch (SecurityException e) {
            e.printStackTrace();
        }

        startActivity(resultIntent);
        finish();
    }

    private void createNotificationChannel() {
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.O) {
            NotificationChannel channel = new NotificationChannel(
                    "quiz_channel",
                    "Quiz Notifications",
                    NotificationManager.IMPORTANCE_HIGH);
            channel.setDescription("Notifications for quiz results");
            getSystemService(NotificationManager.class).createNotificationChannel(channel);
        }
    }
}
