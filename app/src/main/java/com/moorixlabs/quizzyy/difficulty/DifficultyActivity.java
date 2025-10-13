package com.moorixlabs.quizzyy.difficulty;

import android.content.Intent;
import android.os.Bundle;
import android.widget.ImageButton;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;
import androidx.cardview.widget.CardView;
import com.moorixlabs.quizzyy.Quiz.Gaming.Easy.GamingEasyQuiz;
import com.moorixlabs.quizzyy.Quiz.Sport.Easy.SportEasyQuiz; // CORRECTED: Now uses singular "Sport"
import com.moorixlabs.quizzyy.R;

public class DifficultyActivity extends AppCompatActivity {

    private String chosenCategory;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_difficulty);

        chosenCategory = getIntent().getStringExtra("CATEGORY");

        // Initialize views from the modern UI
        CardView easyCard = findViewById(R.id.easy_button);
        CardView mediumCard = findViewById(R.id.medium_button);
        CardView hardCard = findViewById(R.id.hard_button);
        ImageButton backButton = findViewById(R.id.backButton);

        // Set listeners
        easyCard.setOnClickListener(v -> launchQuiz("Easy"));
        mediumCard.setOnClickListener(v -> launchQuiz("Medium"));
        hardCard.setOnClickListener(v -> launchQuiz("Hard"));
        backButton.setOnClickListener(v -> onBackPressed());
    }

    private void launchQuiz(String difficulty) {
        Intent intent = null;

        if ("GAMING".equals(chosenCategory) && "Easy".equals(difficulty)) {
            intent = new Intent(this, GamingEasyQuiz.class);
        } else if ("SPORTS".equals(chosenCategory) && "Easy".equals(difficulty)) {
            // CORRECTED: Points to your SportEasyQuiz class
            intent = new Intent(this, SportEasyQuiz.class);
        } else {
            Toast.makeText(this, "This quiz is coming soon!", Toast.LENGTH_SHORT).show();
        }

        if (intent != null) {
            startActivity(intent);
        }
    }
}