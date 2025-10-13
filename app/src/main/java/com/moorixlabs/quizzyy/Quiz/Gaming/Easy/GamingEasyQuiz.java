// In GamingEasyQuiz.java
package com.moorixlabs.quizzyy.Quiz.Gaming.Easy;

import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.RadioButton;
import android.widget.RadioGroup;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;
import androidx.cardview.widget.CardView;

import com.moorixlabs.quizzyy.Question;
import com.moorixlabs.quizzyy.R;
import com.moorixlabs.quizzyy.result.ResultsActivity; // <-- IMPORT a nossa nova ResultsActivity

import java.util.Collections;
import java.util.List;

public class GamingEasyQuiz extends AppCompatActivity {

    private TextView questionCounter, questionText;
    private ImageView questionImage;
    private RadioGroup optionsGroup;
    private RadioButton option1, option2, option3, option4;
    private Button prevBtn, nextBtn, submitBtn;

    private List<Question> questionList;
    private int currentQuestionIndex = 0;
    private int[] userAnswers;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_quiz);

        initializeViews();
        loadQuestions();

        userAnswers = new int[questionList.size()];
        java.util.Arrays.fill(userAnswers, -1);

        displayQuestion();
        setupListeners(); // Call a single method to set up all listeners
    }

    private void initializeViews() {
        questionCounter = findViewById(R.id.questionCounter);
        questionText = findViewById(R.id.questionText);
        questionImage = findViewById(R.id.questionImage);
        optionsGroup = findViewById(R.id.optionsGroup);
        option1 = findViewById(R.id.option1);
        option2 = findViewById(R.id.option2);
        option3 = findViewById(R.id.option3);
        option4 = findViewById(R.id.option4);
        prevBtn = findViewById(R.id.prevBtn);
        nextBtn = findViewById(R.id.nextBtn);
        submitBtn = findViewById(R.id.submitBtn);
    }

    private void loadQuestions() {
        SharedPreferences prefs = getSharedPreferences("QuizSettings", MODE_PRIVATE);
        String language = prefs.getString("language", "ar");

        if ("en".equals(language)) {
            questionList = GamingEasyBank.getEnglishQuestions();
        } else {
            questionList = GamingEasyBank.getArabicQuestions();
        }
        Collections.shuffle(questionList);
    }

    private void displayQuestion() {
        // Temporarily remove listener to prevent it from firing when we set the saved answer
        optionsGroup.setOnCheckedChangeListener(null);
        optionsGroup.clearCheck();

        Question currentQuestion = questionList.get(currentQuestionIndex);
        questionCounter.setText("Question " + (currentQuestionIndex + 1) + "/" + questionList.size());
        questionText.setText(currentQuestion.getQuestionText());
        option1.setText(currentQuestion.getOptions().get(0));
        option2.setText(currentQuestion.getOptions().get(1));
        option3.setText(currentQuestion.getOptions().get(2));
        option4.setText(currentQuestion.getOptions().get(3));

        if (currentQuestion.getImageResId() != 0) {
            ((CardView) questionImage.getParent()).setVisibility(View.VISIBLE);
            questionImage.setImageResource(currentQuestion.getImageResId());
        } else {
            ((CardView) questionImage.getParent()).setVisibility(View.GONE);
        }

        if (userAnswers[currentQuestionIndex] != -1) {
            ((RadioButton) optionsGroup.getChildAt(userAnswers[currentQuestionIndex])).setChecked(true);
        }

        // Re-attach the listener
        optionsGroup.setOnCheckedChangeListener((group, checkedId) -> {
            View radioButton = optionsGroup.findViewById(checkedId);
            userAnswers[currentQuestionIndex] = optionsGroup.indexOfChild(radioButton);
        });

        updateNavigationButtons();
    }

    private void setupListeners() {
        prevBtn.setOnClickListener(v -> {
            if (currentQuestionIndex > 0) {
                currentQuestionIndex--;
                displayQuestion();
            }
        });

        nextBtn.setOnClickListener(v -> {
            // **IMPROVEMENT FROM YOUR CODE**: Force the user to answer
            if (userAnswers[currentQuestionIndex] == -1) {
                Toast.makeText(this, "Please select an answer", Toast.LENGTH_SHORT).show();
                return; // Stop the click
            }
            if (currentQuestionIndex < questionList.size() - 1) {
                currentQuestionIndex++;
                displayQuestion();
            }
        });

        submitBtn.setOnClickListener(v -> {
            // **IMPROVEMENT FROM YOUR CODE**: Force the user to answer the last question
            if (userAnswers[currentQuestionIndex] == -1) {
                Toast.makeText(this, "Please select an answer", Toast.LENGTH_SHORT).show();
                return; // Stop the click
            }
            showResults(); // Go to the results screen
        });
    }

    private void updateNavigationButtons() {
        prevBtn.setVisibility(currentQuestionIndex > 0 ? View.VISIBLE : View.INVISIBLE);
        if (currentQuestionIndex == questionList.size() - 1) {
            nextBtn.setVisibility(View.GONE);
            submitBtn.setVisibility(View.VISIBLE);
        } else {
            nextBtn.setVisibility(View.VISIBLE);
            submitBtn.setVisibility(View.GONE);
        }
    }

    // **IMPROVEMENT FROM YOUR CODE**: Launch a dedicated results activity
    // In GamingEasyQuiz.java

    private void showResults() {
        int score = 0;
        for (int i = 0; i < questionList.size(); i++) {
            if (userAnswers[i] == questionList.get(i).getCorrectAnswerIndex()) {
                score++;
            }
        }

        Intent intent = new Intent(GamingEasyQuiz.this, ResultsActivity.class);
        intent.putExtra("SCORE", score);
        intent.putExtra("TOTAL", questionList.size());
        // **ADD THESE TWO LINES** to enable the "Retry" button
        intent.putExtra("CATEGORY", "GAMING");
        intent.putExtra("DIFFICULTY", "Easy");
        startActivity(intent);
        finish();
    }
}