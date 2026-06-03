package com.neha.fitnesstracker;
import android.content.Intent;
import android.database.Cursor;
import android.os.Bundle;
import android.widget.Button;
import android.widget.ProgressBar;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Date;
import java.util.Locale;

public class MainActivity extends AppCompatActivity {

    // Daily views
    ProgressBar progressSteps, progressCalories, progressWorkouts;
    TextView tvSteps, tvCalories, tvWorkouts;

    // Weekly views
    ProgressBar progressWeeklySteps, progressWeeklyCalories, progressWeeklyWorkouts;
    TextView tvWeeklySteps, tvWeeklyCalories, tvWeeklyWorkouts;

    DatabaseHelper db;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        db = new DatabaseHelper(this);

        // Daily
        progressSteps    = findViewById(R.id.progressSteps);
        progressCalories = findViewById(R.id.progressCalories);
        progressWorkouts = findViewById(R.id.progressWorkouts);
        tvSteps          = findViewById(R.id.tvSteps);
        tvCalories       = findViewById(R.id.tvCalories);
        tvWorkouts       = findViewById(R.id.tvWorkouts);

        // Weekly
        progressWeeklySteps    = findViewById(R.id.progressWeeklySteps);
        progressWeeklyCalories = findViewById(R.id.progressWeeklyCalories);
        progressWeeklyWorkouts = findViewById(R.id.progressWeeklyWorkouts);
        tvWeeklySteps          = findViewById(R.id.tvWeeklySteps);
        tvWeeklyCalories       = findViewById(R.id.tvWeeklyCalories);
        tvWeeklyWorkouts       = findViewById(R.id.tvWeeklyWorkouts);

        Button btnAdd = findViewById(R.id.btnAddData);
        btnAdd.setOnClickListener(v -> {
            startActivity(new Intent(this, AddActivity.class));
        });

        loadTodayData();
        loadWeeklyData();
    }

    @Override
    protected void onResume() {
        super.onResume();
        loadTodayData();
        loadWeeklyData();
    }

    // Load today's data
    private void loadTodayData() {
        String today = new SimpleDateFormat("yyyy-MM-dd", Locale.getDefault()).format(new Date());
        Cursor cursor = db.getTodayData(today);

        int totalSteps = 0, totalCalories = 0, totalWorkouts = 0;
        while (cursor.moveToNext()) {
            totalSteps    += cursor.getInt(1);
            totalCalories += cursor.getInt(2);
            totalWorkouts += cursor.getInt(3);
        }
        cursor.close();

        progressSteps.setProgress(totalSteps);
        progressCalories.setProgress(totalCalories);
        progressWorkouts.setProgress(totalWorkouts);

        tvSteps.setText(totalSteps + " / 10000 steps");
        tvCalories.setText(totalCalories + " / 2000 calories");
        tvWorkouts.setText(totalWorkouts + " / 5 workouts");
    }

    // Load this week's data
    private void loadWeeklyData() {
        // Get date 7 days ago
        Calendar calendar = Calendar.getInstance();
        calendar.add(Calendar.DAY_OF_YEAR, -6);
        String startDate = new SimpleDateFormat("yyyy-MM-dd", Locale.getDefault())
                .format(calendar.getTime());

        Cursor cursor = db.getWeeklyData(startDate);

        int totalSteps = 0, totalCalories = 0, totalWorkouts = 0;
        while (cursor.moveToNext()) {
            totalSteps    += cursor.getInt(1);
            totalCalories += cursor.getInt(2);
            totalWorkouts += cursor.getInt(3);
        }
        cursor.close();

        progressWeeklySteps.setProgress(totalSteps);
        progressWeeklyCalories.setProgress(totalCalories);
        progressWeeklyWorkouts.setProgress(totalWorkouts);

        tvWeeklySteps.setText(totalSteps + " / 70000 steps");
        tvWeeklyCalories.setText(totalCalories + " / 14000 calories");
        tvWeeklyWorkouts.setText(totalWorkouts + " / 35 workouts");
    }
}