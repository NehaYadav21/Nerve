package com.neha.languagelearningapp;
import android.os.Bundle;
import android.widget.Button;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Random;

public class QuizActivity extends AppCompatActivity {

    String language;
    String[][] words;
    int score = 0;
    int questionIndex = 0;
    String correctAnswer;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_quiz);

        language = getIntent().getStringExtra("language");
        words    = LanguageData.getWords(language);

        loadQuestion();
    }

    private void loadQuestion() {
        if (questionIndex >= words.length) {
            // Quiz finished
            TextView tvQuestion = findViewById(R.id.tvQuestion);
            TextView tvScore    = findViewById(R.id.tvScore);
            tvQuestion.setText("Quiz Finished! 🎉");
            tvScore.setText("Final Score: " + score + " / " + words.length);
            return;
        }

        TextView tvQuestion = findViewById(R.id.tvQuestion);
        TextView tvScore    = findViewById(R.id.tvScore);
        TextView tvResult   = findViewById(R.id.tvResult);
        Button btn1         = findViewById(R.id.btnOption1);
        Button btn2         = findViewById(R.id.btnOption2);
        Button btn3         = findViewById(R.id.btnOption3);
        Button btn4         = findViewById(R.id.btnOption4);

        tvResult.setText("");
        tvScore.setText("Score: " + score);

        // Set question
        String englishWord = words[questionIndex][0];
        correctAnswer      = words[questionIndex][1];
        tvQuestion.setText("What is the translation of '" + englishWord + "'?");

        // Create options (1 correct + 3 random wrong)
        ArrayList<String> options = new ArrayList<>();
        options.add(correctAnswer);

        Random random = new Random();
        while (options.size() < 4) {
            String wrong = words[random.nextInt(words.length)][1];
            if (!options.contains(wrong)) {
                options.add(wrong);
            }
        }

        Collections.shuffle(options);

        btn1.setText(options.get(0));
        btn2.setText(options.get(1));
        btn3.setText(options.get(2));
        btn4.setText(options.get(3));

        // Click listeners
        btn1.setOnClickListener(v -> checkAnswer(options.get(0), tvResult, tvScore));
        btn2.setOnClickListener(v -> checkAnswer(options.get(1), tvResult, tvScore));
        btn3.setOnClickListener(v -> checkAnswer(options.get(2), tvResult, tvScore));
        btn4.setOnClickListener(v -> checkAnswer(options.get(3), tvResult, tvScore));
    }

    private void checkAnswer(String selected, TextView tvResult, TextView tvScore) {
        if (selected.equals(correctAnswer)) {
            score++;
            tvResult.setText("✅ Correct!");
            tvResult.setTextColor(getColor(android.R.color.holo_green_light));
        } else {
            tvResult.setText("❌ Wrong! Answer: " + correctAnswer);
            tvResult.setTextColor(getColor(android.R.color.holo_red_light));
        }
        questionIndex++;
        tvScore.setText("Score: " + score);

        // Auto load next question after 1 second
        tvResult.postDelayed(this::loadQuestion, 1000);
    }
}
