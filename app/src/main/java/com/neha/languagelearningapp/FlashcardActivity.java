package com.neha.languagelearningapp;
import android.content.Intent;
import android.media.AudioAttributes;
import android.media.MediaPlayer;
import android.os.Bundle;
import android.widget.Button;
import android.widget.TextView;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
import java.io.IOException;

public class FlashcardActivity extends AppCompatActivity {

    String language;
    String[][] words;
    int currentIndex = 0;
    MediaPlayer mediaPlayer;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_flashcard);

        language = getIntent().getStringExtra("language");
        words    = LanguageData.getWords(language);

        TextView tvTitle       = findViewById(R.id.tvLanguageTitle);
        TextView tvWord        = findViewById(R.id.tvWord);
        TextView tvTranslation = findViewById(R.id.tvTranslation);
        TextView tvCounter     = findViewById(R.id.tvCounter);
        Button btnPrev         = findViewById(R.id.btnPrev);
        Button btnNext         = findViewById(R.id.btnNext);
        Button btnPronounce    = findViewById(R.id.btnPronounce);
        Button btnGoQuiz       = findViewById(R.id.btnGoQuiz);

        tvTitle.setText(language);

        // Show first card
        showCard(tvWord, tvTranslation, tvCounter);

        // Pronounce button - Google TTS
        btnPronounce.setOnClickListener(v -> {
            String word   = words[currentIndex][1];
            String locale = LanguageData.getLocale(language);
            speakWithGoogle(word, locale);
        });

        // Next button
        btnNext.setOnClickListener(v -> {
            if (currentIndex < words.length - 1) {
                currentIndex++;
                showCard(tvWord, tvTranslation, tvCounter);
            } else {
                Toast.makeText(this, "Last card!", Toast.LENGTH_SHORT).show();
            }
        });

        // Prev button
        btnPrev.setOnClickListener(v -> {
            if (currentIndex > 0) {
                currentIndex--;
                showCard(tvWord, tvTranslation, tvCounter);
            } else {
                Toast.makeText(this, "First card!", Toast.LENGTH_SHORT).show();
            }
        });

        // Go to Quiz
        btnGoQuiz.setOnClickListener(v -> {
            Intent intent = new Intent(this, QuizActivity.class);
            intent.putExtra("language", language);
            startActivity(intent);
        });
    }

    private void speakWithGoogle(String text, String locale) {
        try {
            // Stop any playing audio
            if (mediaPlayer != null) {
                mediaPlayer.release();
                mediaPlayer = null;
            }

            // Google TTS URL - works instantly
            String url = "https://translate.google.com/translate_tts?ie=UTF-8&q="
                    + text.replace(" ", "%20")
                    + "&tl=" + locale
                    + "&client=tw-ob";

            mediaPlayer = new MediaPlayer();
            mediaPlayer.setAudioAttributes(
                    new AudioAttributes.Builder()
                            .setContentType(AudioAttributes.CONTENT_TYPE_MUSIC)
                            .build()
            );
            mediaPlayer.setDataSource(url);
            mediaPlayer.prepareAsync();
            mediaPlayer.setOnPreparedListener(mp -> mp.start());
            mediaPlayer.setOnErrorListener((mp, what, extra) -> {
                Toast.makeText(this,
                        "Error playing audio",
                        Toast.LENGTH_SHORT).show();
                return false;
            });

        } catch (IOException e) {
            e.printStackTrace();
            Toast.makeText(this,
                    "Could not play audio",
                    Toast.LENGTH_SHORT).show();
        }
    }

    private void showCard(TextView tvWord, TextView tvTranslation,
                          TextView tvCounter) {
        tvWord.setText(words[currentIndex][0]);
        tvTranslation.setText(words[currentIndex][1]);
        tvCounter.setText((currentIndex + 1) + " / " + words.length);
    }

    @Override
    protected void onDestroy() {
        if (mediaPlayer != null) {
            mediaPlayer.release();
            mediaPlayer = null;
        }
        super.onDestroy();
    }
}