package com.example.campusconnect.activities;

import android.content.Intent;
import android.database.Cursor;
import android.os.Bundle;
import android.widget.*;
import androidx.appcompat.app.AppCompatActivity;
import com.example.campusconnect.R;
import com.example.campusconnect.database.DatabaseHelper;
import java.util.ArrayList;

public class AllReportsActivity extends AppCompatActivity {

    DatabaseHelper db;
    ListView       listReports;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_all_reports);

        db          = new DatabaseHelper(this);
        listReports = findViewById(R.id.listReports);

        loadReports();

        listReports.setOnItemLongClickListener((parent, view, position, id) -> {
            String item = ((TextView) view).getText().toString();
            Intent share = new Intent(Intent.ACTION_SEND);
            share.setType("text/plain");
            share.putExtra(Intent.EXTRA_TEXT,
                    "Lost item reported at RBU:\n" + item);
            startActivity(Intent.createChooser(share, "Share report via"));
            return true;
        });
    }

    private void loadReports() {
        ArrayList<String> reportList = new ArrayList<>();
        Cursor cursor = db.getAllLostItems();

        if (cursor.moveToFirst()) {
            do {
                String entry =
                        "Item: "     + cursor.getString(cursor.getColumnIndexOrThrow(
                                DatabaseHelper.COL_ITEM_NAME))   + "\n" +
                                "Location: " + cursor.getString(cursor.getColumnIndexOrThrow(
                                DatabaseHelper.COL_LOCATION))    + "\n" +
                                "Reported by: " + cursor.getString(cursor.getColumnIndexOrThrow(
                                DatabaseHelper.COL_REPORTED_BY)) + "\n" +
                                "Date: "     + cursor.getString(cursor.getColumnIndexOrThrow(
                                DatabaseHelper.COL_REPORT_DATE)) + "\n" +
                                "Status: "   + cursor.getString(cursor.getColumnIndexOrThrow(
                                DatabaseHelper.COL_STATUS));
                reportList.add(entry);
            } while (cursor.moveToNext());
        } else {
            reportList.add("No reports found. Be the first to submit one!");
        }
        cursor.close();

        listReports.setAdapter(new ArrayAdapter<>(this,
                android.R.layout.simple_list_item_1, reportList));
    }
}