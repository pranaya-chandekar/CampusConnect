package com.example.campusconnect.activities;

import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.os.Handler;
import android.util.Log;
import androidx.appcompat.app.AppCompatActivity;
import com.example.campusconnect.R;

public class SplashActivity extends AppCompatActivity {

    private static final String TAG = "LIFECYCLE";

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        Log.d(TAG, "onCreate called");
        setContentView(R.layout.activity_main);

        new Handler().postDelayed(() -> {
            SharedPreferences prefs = getSharedPreferences("campus_prefs", MODE_PRIVATE);
            boolean firstRun = prefs.getBoolean("first_run", true);
            Intent intent;
            if (firstRun) {
                intent = new Intent(this, SignupActivity.class);
            } else {
                intent = new Intent(this, HomeActivity.class);
            }
            startActivity(intent);
            finish();
        }, 1500);
    }

    @Override protected void onStart()   { super.onStart();   Log.d(TAG, "onStart called");   }
    @Override protected void onResume()  { super.onResume();  Log.d(TAG, "onResume called");  }
    @Override protected void onPause()   { super.onPause();   Log.d(TAG, "onPause called");   }
    @Override protected void onStop()    { super.onStop();    Log.d(TAG, "onStop called");     }
    @Override protected void onDestroy() { super.onDestroy(); Log.d(TAG, "onDestroy called"); }
}