package com.moorixlabs.quizzyy.result;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.ProgressBar;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

import com.moorixlabs.quizzyy.Quiz.Gaming.Easy.GamingEasyQuiz;
import com.moorixlabs.quizzyy.Quiz.Sport.Easy.SportEasyQuiz;
import com.moorixlabs.quizzyy.R;
import com.moorixlabs.quizzyy.home.MainActivity;

import java.util.Locale;

public class ResultsActivity extends AppCompatActivity {

    private String category;
    private String difficulty;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_results);

        // Find all views
        TextView scoreText = findViewById(R.id.scoreText);
        TextView percentageText = findViewById(R.id.percentageText);
        TextView feedbackText = findViewById(R.id.feedbackText);
        TextView correctAnswersCount = findViewById(R.id.correctAnswersCount);
        TextView wrongAnswersCount = findViewById(R.id.wrongAnswersCount);
        ProgressBar scoreProgressBar = findViewById(R.id.scoreProgressBar);
        Button retryBtn = findViewById(R.id.retryBtn);
        Button homeBtn = findViewById(R.id.homeBtn);

        // Get data from the Intent
        int score = getIntent().getIntExtra("SCORE", 0);
        int total = getIntent().getIntExtra("TOTAL", 0);
        category = getIntent().getStringExtra("CATEGORY");
        difficulty = getIntent().getStringExtra("DIFFICULTY");

        // Calculations
        int wrong = total - score;
        int percentage = (total > 0) ? (int) (((double) score / total) * 100) : 0;

        // Set the data to the views
        scoreText.setText(String.format(Locale.US, "%d/%d", score, total));
        percentageText.setText(String.format(Locale.US, "%d%%", percentage));
        correctAnswersCount.setText(String.valueOf(score));
        wrongAnswersCount.setText(String.valueOf(wrong));
        scoreProgressBar.setProgress(percentage);

        // Set dynamic feedback message based on score
        if (percentage > 80) {
            feedbackText.setText(getString(R.string.feedback_excellent));
        } else if (percentage > 50) {
            feedbackText.setText(getString(R.string.feedback_good));
        } else {
            feedbackText.setText(getString(R.string.feedback_average));
        }

        // Set button listeners
        homeBtn.setOnClickListener(v -> {
            Intent intent = new Intent(ResultsActivity.this, MainActivity.class);
            intent.addFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP | Intent.FLAG_ACTIVITY_NEW_TASK);
            startActivity(intent);
            finish();
        });

        retryBtn.setOnClickListener(v -> retryQuiz());
    }

    private void retryQuiz() {
        Intent intent = null;
        // This router determines which quiz to restart
        // Inside retryQuiz() in ResultsActivity.java
        if ("GAMING".equals(category) && "Easy".equals(difficulty)) {
            intent = new Intent(this, GamingEasyQuiz.class);
            // Inside retryQuiz() method
        } else if ("SPORTS".equals(category) && "Easy".equals(difficulty)) {
            // We need to import the correct class at the top of the file as well
            // import com.moorixlabs.quizzyy.Quiz.Sport.Easy.SportEasyQuiz;
            intent = new Intent(this, SportEasyQuiz.class);
        }

        if (intent != null) {
            startActivity(intent);
        }
        finish(); // Close the results screen
    }
}