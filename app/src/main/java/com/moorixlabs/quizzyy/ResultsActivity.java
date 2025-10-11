package com.moorixlabs.quizzyy;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.ProgressBar;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;

// ResultsActivity هي شاشة عرض النتائج النهائية
public class ResultsActivity extends AppCompatActivity {

    // تعريف متغيرات لعناصر واجهة المستخدم
    private ImageView resultIcon;
    private TextView resultTitle;
    private TextView feedbackText;
    private TextView scoreText;
    private TextView percentageText;
    private TextView correctAnswersCount;
    private TextView wrongAnswersCount;
    private ProgressBar scoreProgressBar;
    private Button retryBtn;
    private Button homeBtn;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        // ربط ملف التصميم (activity_results.xml) بهذه الشاشة
        setContentView(R.layout.activity_results);

        // استدعاء الدوال لتهيئة الشاشة
        initViews();
        displayResults();
        setupListeners();
    }

    // دالة لربط المتغيرات بعناصر التصميم
    private void initViews() {
        resultIcon = findViewById(R.id.resultIcon);
        resultTitle = findViewById(R.id.resultTitle);
        feedbackText = findViewById(R.id.feedbackText);
        scoreText = findViewById(R.id.scoreText);
        percentageText = findViewById(R.id.percentageText);
        correctAnswersCount = findViewById(R.id.correctAnswersCount);
        wrongAnswersCount = findViewById(R.id.wrongAnswersCount);
        scoreProgressBar = findViewById(R.id.scoreProgressBar);
        retryBtn = findViewById(R.id.retryBtn);
        homeBtn = findViewById(R.id.homeBtn);
    }

    // دالة لعرض النتائج
    private void displayResults() {
        // استقبال البيانات (النتيجة والعدد الكلي) من شاشة الاختبار
        Intent intent = getIntent();
        int score = intent.getIntExtra("SCORE", 0);
        int totalQuestions = intent.getIntExtra("TOTAL", 5);

        // حساب النسبة المئوية وعدد الإجابات الخاطئة
        double percentage = (score * 100.0) / totalQuestions;
        int wrongAnswers = totalQuestions - score;

        // تحديث النصوص في واجهة المستخدم
        scoreText.setText(score + "/" + totalQuestions);
        percentageText.setText(String.format("%.0f%%", percentage));
        correctAnswersCount.setText(String.valueOf(score));
        wrongAnswersCount.setText(String.valueOf(wrongAnswers));

        // تحديث شريط التقدم (ProgressBar)
        scoreProgressBar.setProgress((int) percentage);

        // تحديد الرسالة والأيقونة بناءً على النسبة المئوية
        String feedback;
        int iconResource;

        if (percentage >= 80) {
            feedback = "عمل ممتاز! 👑";
            iconResource = R.drawable.trophy;
            resultTitle.setText("مذهل!");
        } else if (percentage >= 60) {
            feedback = "عمل جيد! 👍";
            iconResource = R.drawable.trophy;
            resultTitle.setText("أحسنت!");
        } else if (percentage >= 40) {
            feedback = "ليس سيئاً! 🤓";
            iconResource = R.drawable.trophy;
            resultTitle.setText("استمر في التدريب!");
        } else {
            feedback = "استمر في المحاولة! 💪";
            iconResource = R.drawable.trophy;
            resultTitle.setText("حاول مرة أخرى!");
        }

        // عرض الرسالة والأيقونة
        feedbackText.setText(feedback);
        resultIcon.setImageResource(iconResource);
    }

    // دالة لتهيئة وظائف أزرار "إعادة" و "الرئيسية"
    private void setupListeners() {
        // وظيفة زر "إعادة المحاولة"
        retryBtn.setOnClickListener(v -> {
            // إعادة تشغيل الاختبار
            Intent intent = new Intent(ResultsActivity.this, QuizActivity.class);
            intent.addFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP | Intent.FLAG_ACTIVITY_NEW_TASK);
            startActivity(intent);
            finish(); // إغلاق شاشة النتائج
        });

        // وظيفة زر "العودة للرئيسية"
        homeBtn.setOnClickListener(v -> {
            // العودة إلى الشاشة الرئيسية
            Intent intent = new Intent(ResultsActivity.this, MainActivity.class);
            intent.addFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP | Intent.FLAG_ACTIVITY_NEW_TASK);
            startActivity(intent);
            finish(); // إغلاق شاشة النتائج
        });
    }

    // دالة خاصة للتحكم في زر "الرجوع" في الهاتف
    @Override
    public void onBackPressed() {
        // عند الضغط على زر الرجوع، يتم الانتقال إلى الشاشة الرئيسية
        Intent intent = new Intent(ResultsActivity.this, MainActivity.class);
        intent.addFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP | Intent.FLAG_ACTIVITY_NEW_TASK);
        startActivity(intent);
        finish(); // إغلاق الشاشة الحالية
        super.onBackPressed();
    }
}