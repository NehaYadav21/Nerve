package com.neha.languagelearningapp;
import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        setupButton(R.id.btnHindi,    "Hindi");
        setupButton(R.id.btnSpanish,  "Spanish");
        setupButton(R.id.btnFrench,   "French");
        setupButton(R.id.btnGerman,   "German");
        setupButton(R.id.btnJapanese, "Japanese");
        setupButton(R.id.btnItalian,  "Italian");
    }

    private void setupButton(int buttonId, String language) {
        Button btn = findViewById(buttonId);
        btn.setOnClickListener(v -> {
            Intent intent = new Intent(this, FlashcardActivity.class);
            intent.putExtra("language", language);
            startActivity(intent);
        });
    }
}