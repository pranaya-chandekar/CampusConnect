package com.example.campusconnect.database;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;

public class DatabaseHelper extends SQLiteOpenHelper {

    private static final String DB_NAME    = "campusconnect.db";
    private static final int    DB_VERSION = 1;

    public static final String TABLE_EVENTS     = "events";
    public static final String TABLE_LOST_ITEMS = "lost_items";

    public static final String COL_EVENT_ID       = "id";
    public static final String COL_STUDENT_NAME   = "student_name";
    public static final String COL_PHONE          = "phone";
    public static final String COL_EVENT_NAME     = "event_name";
    public static final String COL_EVENT_DATE     = "event_date";
    public static final String COL_TIME_SLOT      = "time_slot";

    public static final String COL_ITEM_ID        = "id";
    public static final String COL_ITEM_NAME      = "item_name";
    public static final String COL_DESCRIPTION    = "description";
    public static final String COL_LOCATION       = "location";
    public static final String COL_REPORTED_BY    = "reported_by";
    public static final String COL_REPORT_DATE    = "report_date";
    public static final String COL_STATUS         = "status";

    private static final String CREATE_EVENTS =
            "CREATE TABLE " + TABLE_EVENTS + " (" +
                    COL_EVENT_ID     + " INTEGER PRIMARY KEY AUTOINCREMENT, " +
                    COL_STUDENT_NAME + " TEXT NOT NULL, " +
                    COL_PHONE        + " TEXT NOT NULL, " +
                    COL_EVENT_NAME   + " TEXT NOT NULL, " +
                    COL_EVENT_DATE   + " TEXT NOT NULL, " +
                    COL_TIME_SLOT    + " TEXT NOT NULL);";

    private static final String CREATE_LOST_ITEMS =
            "CREATE TABLE " + TABLE_LOST_ITEMS + " (" +
                    COL_ITEM_ID     + " INTEGER PRIMARY KEY AUTOINCREMENT, " +
                    COL_ITEM_NAME   + " TEXT NOT NULL, " +
                    COL_DESCRIPTION + " TEXT, " +
                    COL_LOCATION    + " TEXT NOT NULL, " +
                    COL_REPORTED_BY + " TEXT NOT NULL, " +
                    COL_REPORT_DATE + " TEXT NOT NULL, " +
                    COL_STATUS      + " TEXT DEFAULT 'open');";

    public DatabaseHelper(Context context) {
        super(context, DB_NAME, null, DB_VERSION);
    }

    @Override
    public void onCreate(SQLiteDatabase db) {
        db.execSQL(CREATE_EVENTS);
        db.execSQL(CREATE_LOST_ITEMS);
    }

    @Override
    public void onUpgrade(SQLiteDatabase db, int oldVersion, int newVersion) {
        db.execSQL("DROP TABLE IF EXISTS " + TABLE_EVENTS);
        db.execSQL("DROP TABLE IF EXISTS " + TABLE_LOST_ITEMS);
        onCreate(db);
    }

    public long insertEvent(String studentName, String phone,
                            String eventName, String date, String slot) {
        SQLiteDatabase db = this.getWritableDatabase();
        ContentValues cv = new ContentValues();
        cv.put(COL_STUDENT_NAME, studentName);
        cv.put(COL_PHONE,        phone);
        cv.put(COL_EVENT_NAME,   eventName);
        cv.put(COL_EVENT_DATE,   date);
        cv.put(COL_TIME_SLOT,    slot);
        long result = db.insert(TABLE_EVENTS, null, cv);
        db.close();
        return result;
    }

    public Cursor getAllEvents() {
        SQLiteDatabase db = this.getReadableDatabase();
        return db.rawQuery("SELECT * FROM " + TABLE_EVENTS, null);
    }


    public long insertLostItem(String itemName, String description,
                               String location, String reportedBy, String date) {
        SQLiteDatabase db = this.getWritableDatabase();
        ContentValues cv = new ContentValues();
        cv.put(COL_ITEM_NAME,   itemName);
        cv.put(COL_DESCRIPTION, description);
        cv.put(COL_LOCATION,    location);
        cv.put(COL_REPORTED_BY, reportedBy);
        cv.put(COL_REPORT_DATE, date);
        cv.put(COL_STATUS,      "open");
        long result = db.insert(TABLE_LOST_ITEMS, null, cv);
        db.close();
        return result;
    }

    public Cursor getAllLostItems() {
        SQLiteDatabase db = this.getReadableDatabase();
        return db.rawQuery("SELECT * FROM " + TABLE_LOST_ITEMS, null);
    }
}
