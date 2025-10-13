// In Question.java
package com.moorixlabs.quizzyy;

import java.util.List;

public class Question {
    private final String questionText;
    private final List<String> options;
    private final int correctAnswerIndex;
    private final int imageResId; // <-- ADD THIS to store the image ID

    // Modify the constructor to accept an image resource ID
    public Question(String questionText, List<String> options, int correctAnswerIndex, int imageResId) {
        this.questionText = questionText;
        this.options = options;
        this.correctAnswerIndex = correctAnswerIndex;
        this.imageResId = imageResId; // <-- ADD THIS line
    }

    public String getQuestionText() {
        return questionText;
    }

    public List<String> getOptions() {
        return options;
    }

    public int getCorrectAnswerIndex() {
        return correctAnswerIndex;
    }

    // Add a getter for the image ID
    public int getImageResId() {
        return imageResId;
    }
}