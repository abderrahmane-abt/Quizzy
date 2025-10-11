package com.moorixlabs.quizzyy; // تأكد من أن اسم الحزمة يطابق اسم مشروعك

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import androidx.appcompat.app.AppCompatActivity;

// MainActivity هي الشاشة الأولى التي تظهر عند تشغيل التطبيق
public class MainActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        // ربط ملف التصميم (activity_main.xml) بهذه الشاشة
        setContentView(R.layout.activity_main);

        // العثور على زر "ابدأ" في التصميم عن طريق الـ ID الخاص به
        Button startQuizBtn = findViewById(R.id.startQuizBtn);

        // تعيين وظيفة للزر عند الضغط عليه
        startQuizBtn.setOnClickListener(v -> {
            // إنشاء Intent للانتقال من الشاشة الحالية (MainActivity) إلى شاشة الاختبار (QuizActivity)
            Intent intent = new Intent(MainActivity.this, QuizActivity.class);
            // بدء الانتقال إلى الشاشة الجديدة
            startActivity(intent);
        });
    }
}