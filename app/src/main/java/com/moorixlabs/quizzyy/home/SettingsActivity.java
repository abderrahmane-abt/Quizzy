package com.moorixlabs.quizzyy.home;

import android.content.Intent;
import android.content.SharedPreferences;
import android.content.res.Configuration;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.ImageButton;

import androidx.appcompat.app.AppCompatActivity;
import androidx.cardview.widget.CardView;

import com.moorixlabs.quizzyy.R;

import java.util.Locale;

public class SettingsActivity extends AppCompatActivity {

    // Views from the new layout
    private CardView arabicCard, englishCard;
    private View arabicBorder, englishBorder;
    private Button saveButton;
    private ImageButton backButton;

    private SharedPreferences prefs;
    private String selectedLanguage; // To hold the currently selected language code ("ar" or "en")

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_settings);

        // Initialize all the new views
        initializeViews();

        // Load the previously saved language, defaulting to Arabic ("ar") if none is saved
        prefs = getSharedPreferences("QuizSettings", MODE_PRIVATE);
        selectedLanguage = prefs.getString("language", "ar");

        // Set the initial visual state based on the saved language
        updateSelectionUI();

        // Set listeners for all clickable elements
        setupClickListeners();
    }

    private void initializeViews() {
        arabicCard = findViewById(R.id.arabicCard);
        englishCard = findViewById(R.id.englishCard);
        arabicBorder = findViewById(R.id.arabicBorder);
        englishBorder = findViewById(R.id.englishBorder);
        saveButton = findViewById(R.id.saveButton);
        backButton = findViewById(R.id.backButton);
    }

    private void setupClickListeners() {
        // When the Arabic card is clicked...
        arabicCard.setOnClickListener(v -> {
            selectedLanguage = "ar"; // Update the selected language
            updateSelectionUI(); // Update the visuals
        });

        // When the English card is clicked...
        englishCard.setOnClickListener(v -> {
            selectedLanguage = "en"; // Update the selected language
            updateSelectionUI(); // Update the visuals
        });

        // When the Save button is clicked...
        saveButton.setOnClickListener(v -> {
            // Save the selected language to SharedPreferences
            prefs.edit().putString("language", selectedLanguage).apply();

            // Apply the language change to the app
            setLocale(selectedLanguage);

            // Restart the app to see the changes everywhere
            Intent intent = new Intent(SettingsActivity.this, MainActivity.class);
            intent.setFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP | Intent.FLAG_ACTIVITY_NEW_TASK);
            startActivity(intent);
            finish();
        });

        // When the back arrow is clicked, simply go back
        backButton.setOnClickListener(v -> onBackPressed());
    }

    /**
     * Updates the UI to show a border around the currently selected language card.
     */
    private void updateSelectionUI() {
        if (selectedLanguage.equals("ar")) {
            arabicBorder.setVisibility(View.VISIBLE);
            englishBorder.setVisibility(View.GONE);
        } else {
            englishBorder.setVisibility(View.VISIBLE);
            arabicBorder.setVisibility(View.GONE);
        }
    }

    /**
     * Sets the app's locale to the chosen language code.
     * @param languageCode The language code (e.g., "ar" or "en").
     */
    private void setLocale(String languageCode) {
        Locale locale = new Locale(languageCode);
        Locale.setDefault(locale);
        Configuration config = new Configuration(getResources().getConfiguration());
        config.setLocale(locale);
        getResources().updateConfiguration(config, getResources().getDisplayMetrics());
    }
}