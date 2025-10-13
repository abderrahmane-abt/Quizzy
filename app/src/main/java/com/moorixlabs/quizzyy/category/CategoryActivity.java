// In CategoryActivity.java
package com.moorixlabs.quizzyy.category;

import android.content.Intent;
import android.os.Bundle;
import androidx.appcompat.app.AppCompatActivity;
import androidx.cardview.widget.CardView; // Import CardView

import com.moorixlabs.quizzyy.R;
import com.moorixlabs.quizzyy.difficulty.DifficultyActivity; // Import DifficultyActivity

public class CategoryActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_category); //

        // Find the Gaming CardView by its ID from the XML
        CardView gamingCard = findViewById(R.id.gamingCard); //

        gamingCard.setOnClickListener(v -> {
            Intent intent = new Intent(CategoryActivity.this, DifficultyActivity.class);
            // Use the key "CATEGORY" that DifficultyActivity expects
            intent.putExtra("CATEGORY", "GAMING");
            startActivity(intent);
        });

        // Inside onCreate() in CategoryActivity.java
        CardView sportsCard = findViewById(R.id.sportsCard);
        sportsCard.setOnClickListener(v -> {
            Intent intent = new Intent(CategoryActivity.this, DifficultyActivity.class);
            intent.putExtra("CATEGORY", "SPORTS");
            startActivity(intent);
        });

        // TODO: Add OnClickListeners for the other category buttons
    }
}