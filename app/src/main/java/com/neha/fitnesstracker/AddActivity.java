package com.neha.fitnesstracker;
import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Locale;

public class AddActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_add);

        EditText etSteps    = findViewById(R.id.etSteps);
        EditText etCalories = findViewById(R.id.etCalories);
        EditText etWorkouts = findViewById(R.id.etWorkouts);
        Button btnSave      = findViewById(R.id.btnSave);

        btnSave.setOnClickListener(v -> {
            String s = etSteps.getText().toString();
            String c = etCalories.getText().toString();
            String w = etWorkouts.getText().toString();

            if (s.isEmpty() || c.isEmpty() || w.isEmpty()) {
                Toast.makeText(this, "Please fill all fields", Toast.LENGTH_SHORT).show();
                return;
            }

            int steps    = Integer.parseInt(s);
            int calories = Integer.parseInt(c);
            int workouts = Integer.parseInt(w);

            String today = new SimpleDateFormat("yyyy-MM-dd", Locale.getDefault()).format(new Date());

            DatabaseHelper db = new DatabaseHelper(this);
            db.insertData(steps, calories, workouts, today);

            Toast.makeText(this, "Data Saved!", Toast.LENGTH_SHORT).show();
            finish(); // Go back to dashboard
        });
    }
}
