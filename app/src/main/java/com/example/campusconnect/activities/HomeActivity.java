package com.example.campusconnect.activities;

import android.content.Intent;
import android.content.SharedPreferences;
import android.net.Uri;
import android.os.Bundle;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import com.example.campusconnect.R;

public class HomeActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_home);

        SharedPreferences prefs = getSharedPreferences("campus_prefs", MODE_PRIVATE);
        String name      = prefs.getString("student_name", "Student");
        String collegeId = prefs.getString("college_id", "RBU");
        String branch    = prefs.getString("branch", "");
        String year      = prefs.getString("year", "");

        ((TextView) findViewById(R.id.tvStudentName)).setText(name);
        ((TextView) findViewById(R.id.tvCollegeId))
                .setText(collegeId + " · " + branch + " · " + year);

        LinearLayout cardEvents    = findViewById(R.id.cardEvents);
        LinearLayout cardLostFound = findViewById(R.id.cardLostFound);
        LinearLayout cardQuiz      = findViewById(R.id.cardQuiz);
        LinearLayout cardProfile   = findViewById(R.id.cardProfile);

        cardEvents.setOnClickListener(v ->
                startActivity(new Intent(this, EventRegistrationActivity.class)));

        cardLostFound.setOnClickListener(v ->
                startActivity(new Intent(this, LostFoundActivity.class)));

        cardQuiz.setOnClickListener(v ->
                startActivity(new Intent(this, CollegeQuizActivity.class)));

        cardProfile.setOnClickListener(v ->
                startActivity(new Intent(this, ProfileActivity.class)));


        findViewById(R.id.btnCall).setOnClickListener(v ->
                startActivity(new Intent(Intent.ACTION_DIAL,
                        Uri.parse("tel:07122750372"))));

        findViewById(R.id.btnMaps).setOnClickListener(v ->
                startActivity(new Intent(Intent.ACTION_VIEW,
                        Uri.parse("geo:21.1458,79.0882?q=Ramdeobaba+University+Nagpur"))));
    }
}