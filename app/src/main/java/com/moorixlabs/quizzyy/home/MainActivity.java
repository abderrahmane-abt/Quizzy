package com.moorixlabs.quizzyy.home;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import androidx.appcompat.app.AppCompatActivity;

import com.moorixlabs.quizzyy.R;
import com.moorixlabs.quizzyy.category.CategoryActivity;

public class MainActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        Button startQuizBtn = findViewById(R.id.startQuizBtn);
        Button settingsBtn = findViewById(R.id.SettingsBtn);

        // زر بدء الاختبار
        startQuizBtn.setOnClickListener(v -> {
            Intent intent = new Intent(MainActivity.this, CategoryActivity.class);
            startActivity(intent);
        });

        // زر الإعدادات
        settingsBtn.setOnClickListener(v -> {
            Intent intent = new Intent(MainActivity.this, SettingsActivity.class);
            startActivity(intent);
        });
    }
}