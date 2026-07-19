package com.example.campusconnect.activities;

import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.widget.Button;
import android.widget.TextView;
import android.widget.Toast;
import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;
import com.example.campusconnect.R;

import java.io.*;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Locale;

public class ProfileActivity extends AppCompatActivity {

    TextView tvAvatar, tvProfileName, tvProfileId;
    TextView tvBranch, tvYear;
    TextView tvVisitCount, tvLastVisit, tvSharedPrefsData;
    Button   btnClearLog, btnLogout;

    private static final String LOG_FILE = "profile_log.txt";

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_profile);

        tvAvatar          = findViewById(R.id.tvAvatar);
        tvProfileName     = findViewById(R.id.tvProfileName);
        tvProfileId       = findViewById(R.id.tvProfileId);
        tvBranch          = findViewById(R.id.tvBranch);
        tvYear            = findViewById(R.id.tvYear);
        tvVisitCount      = findViewById(R.id.tvVisitCount);
        tvLastVisit       = findViewById(R.id.tvLastVisit);
        tvSharedPrefsData = findViewById(R.id.tvSharedPrefsData);
        btnClearLog       = findViewById(R.id.btnClearLog);
        btnLogout         = findViewById(R.id.btnLogout);

        loadProfileFromSharedPrefs();

        btnClearLog.setOnClickListener(v -> {
            clearLog();
            Toast.makeText(this, "Activity log cleared.", Toast.LENGTH_SHORT).show();
            loadActivityLog();
        });

        btnLogout.setOnClickListener(v ->
                new AlertDialog.Builder(this)
                        .setTitle("Reset App?")
                        .setMessage("This will clear all your data and restart the app.")
                        .setPositiveButton("Yes, Reset", (d, w) -> {
                            getSharedPreferences("campus_prefs", MODE_PRIVATE)
                                    .edit().clear().apply();
                            clearLog();
                            Intent intent = new Intent(this, SplashActivity.class);
                            intent.setFlags(Intent.FLAG_ACTIVITY_NEW_TASK |
                                    Intent.FLAG_ACTIVITY_CLEAR_TASK);
                            startActivity(intent);
                        })
                        .setNegativeButton("Cancel", (d, w) -> d.dismiss())
                        .show()
        );
    }

    @Override
    protected void onResume() {
        super.onResume();
        logVisit();
        loadActivityLog();
    }

    private void loadProfileFromSharedPrefs() {
        SharedPreferences prefs = getSharedPreferences("campus_prefs", MODE_PRIVATE);
        String name      = prefs.getString("student_name", "Student");
        String collegeId = prefs.getString("college_id",   "—");
        String branch    = prefs.getString("branch",        "—");
        String year      = prefs.getString("year",          "—");

        String initials = name.length() >= 2
                ? (name.charAt(0) + "" + name.charAt(name.indexOf(' ') > 0
                ? name.indexOf(' ') + 1 : 1)).toUpperCase()
                : name.substring(0, 1).toUpperCase();
        tvAvatar.setText(initials);
        tvProfileName.setText(name);
        tvProfileId.setText(collegeId);
        tvBranch.setText(branch);
        tvYear.setText(year);

        String raw =
                "student_name = " + name      + "\n" +
                        "college_id   = " + collegeId + "\n" +
                        "branch       = " + branch    + "\n" +
                        "year         = " + year      + "\n" +
                        "first_run    = " + prefs.getBoolean("first_run", true);
        tvSharedPrefsData.setText(raw);
    }

    private void logVisit() {
        try {
            String timestamp = new SimpleDateFormat(
                    "dd MMM yyyy, hh:mm a", Locale.getDefault()).format(new Date());
            String entry = timestamp + "\n";
            FileOutputStream fos = openFileOutput(LOG_FILE, MODE_APPEND);
            fos.write(entry.getBytes());
            fos.close();
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    private void loadActivityLog() {
        try {
            FileInputStream fis = openFileInput(LOG_FILE);
            BufferedReader reader = new BufferedReader(new InputStreamReader(fis));
            StringBuilder sb = new StringBuilder();
            String line;
            String lastLine = "";
            int count = 0;
            while ((line = reader.readLine()) != null) {
                sb.append(line).append("\n");
                lastLine = line;
                count++;
            }
            fis.close();
            tvVisitCount.setText("Profile viewed: " + count + " time(s)");
            tvLastVisit.setText("Last visit: " + lastLine);
        } catch (IOException e) {
            tvVisitCount.setText("Profile viewed: 0 times");
            tvLastVisit.setText("Last visit: —");
        }
    }

    private void clearLog() {
        try {
            FileOutputStream fos = openFileOutput(LOG_FILE, MODE_PRIVATE);
            fos.write("".getBytes());
            fos.close();
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}