package com.neha.fitnesstracker;
import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;

public class DatabaseHelper extends SQLiteOpenHelper {

    private static final String DB_NAME    = "fitness.db";
    private static final int    DB_VERSION = 1;
    private static final String TABLE      = "fitness";

    public DatabaseHelper(Context context) {
        super(context, DB_NAME, null, DB_VERSION);
    }

    @Override
    public void onCreate(SQLiteDatabase db) {
        db.execSQL("CREATE TABLE " + TABLE + " (" +
                "id INTEGER PRIMARY KEY AUTOINCREMENT, " +
                "steps INTEGER, " +
                "calories INTEGER, " +
                "workouts INTEGER, " +
                "date TEXT)");
    }

    @Override
    public void onUpgrade(SQLiteDatabase db, int oldVersion, int newVersion) {
        db.execSQL("DROP TABLE IF EXISTS " + TABLE);
        onCreate(db);
    }

    // Save data
    public void insertData(int steps, int calories, int workouts, String date) {
        SQLiteDatabase db = this.getWritableDatabase();
        ContentValues values = new ContentValues();
        values.put("steps",    steps);
        values.put("calories", calories);
        values.put("workouts", workouts);
        values.put("date",     date);
        db.insert(TABLE, null, values);
        db.close();
    }

    // Get today's data
    public Cursor getTodayData(String date) {
        SQLiteDatabase db = this.getReadableDatabase();
        return db.rawQuery("SELECT * FROM " + TABLE + " WHERE date=?", new String[]{date});
    }
    // Get this week's data
    public Cursor getWeeklyData(String startDate) {
        SQLiteDatabase db = this.getReadableDatabase();
        return db.rawQuery("SELECT * FROM " + TABLE + " WHERE date >= ?", new String[]{startDate});
    }
}