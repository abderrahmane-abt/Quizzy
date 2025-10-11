package com.moorixlabs.quizzyy;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.RadioButton;
import android.widget.RadioGroup;
import android.widget.TextView;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
import java.util.ArrayList;

// QuizActivity هي شاشة الاختبار الرئيسية
public class QuizActivity extends AppCompatActivity {

    // تعريف متغيرات لعناصر واجهة المستخدم (UI)
    private ImageView questionImage; // صورة السؤال
    private TextView questionText; // نص السؤال
    private TextView questionCounter; // عداد الأسئلة (مثال: السؤال 1/5)
    private RadioGroup optionsGroup; // مجموعة خيارات الإجابة
    private RadioButton option1, option2, option3, option4; // خيارات الإجابة الأربعة
    private Button prevBtn, nextBtn, submitBtn; // أزرار التنقل (السابق، التالي، إرسال)

    // متغيرات لتخزين بيانات الاختبار
    private ArrayList<Question> questions; // قائمة لتخزين جميع الأسئلة
    private int currentQuestionIndex = 0; // مؤشر لتتبع رقم السؤال الحالي
    private int score = 0; // متغير لحفظ النتيجة
    private int[] userAnswers; // مصفوفة لتخزين إجابات المستخدم لكل سؤال

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        // ربط ملف التصميم (activity_quiz.xml) بهذه الشاشة
        setContentView(R.layout.activity_quiz);

        // استدعاء الدوال لتهيئة التطبيق
        initViews(); // لربط المتغيرات بعناصر التصميم
        loadQuestions(); // لتحميل الأسئلة
        // تهيئة مصفوفة إجابات المستخدم بقيمة افتراضية (-1) تعني "لم تتم الإجابة"
        userAnswers = new int[questions.size()];
        for (int i = 0; i < userAnswers.length; i++) {
            userAnswers[i] = -1;
        }
        displayQuestion(); // لعرض السؤال الأول
        initializeListeners(); // لتهيئة وظائف الأزرار
    }

    // دالة لربط المتغيرات بعناصر التصميم (XML) عن طريق الـ ID
    private void initViews() {
        questionImage = findViewById(R.id.questionImage);
        questionText = findViewById(R.id.questionText);
        questionCounter = findViewById(R.id.questionCounter);
        optionsGroup = findViewById(R.id.optionsGroup);
        option1 = findViewById(R.id.option1);
        option2 = findViewById(R.id.option2);
        option3 = findViewById(R.id.option3);
        option4 = findViewById(R.id.option4);
        prevBtn = findViewById(R.id.prevBtn);
        nextBtn = findViewById(R.id.nextBtn);
        submitBtn = findViewById(R.id.submitBtn);
    }

    // دالة لإنشاء وتحميل الأسئلة في القائمة
    private void loadQuestions() {
        questions = new ArrayList<>();
        // إضافة الأسئلة (نص السؤال، الخيارات، رقم الإجابة الصحيحة، صورة السؤال)
        questions.add(new Question("ما هي عاصمة فرنسا؟", new String[]{"لندن", "برلين", "باريس", "مدريد"}, 2, R.drawable.france));
        questions.add(new Question("أي كوكب يُعرف بالكوكب الأحمر؟", new String[]{"الزهرة", "المريخ", "المشتري", "زحل"}, 1, R.drawable.mars));
        questions.add(new Question("ما هو حاصل جمع 2 + 2؟", new String[]{"3", "4", "5", "6"}, 1, R.drawable.math));
        questions.add(new Question("من رسم الموناليزا؟", new String[]{"فان جوخ", "بيكاسو", "دافنشي", "مايكل أنجلو"}, 2, R.drawable.monalisa));
        questions.add(new Question("ما هو أكبر محيط على وجه الأرض؟", new String[]{"الأطلسي", "الهندي", "المتجمد الشمالي", "الهادئ"}, 3, R.drawable.ocean));
    }

    // دالة لعرض السؤال الحالي وتحديث واجهة المستخدم
    private void displayQuestion() {
        // الحصول على السؤال الحالي من القائمة
        Question current = questions.get(currentQuestionIndex);

        // تحديث نص السؤال والعداد
        questionText.setText(current.getQuestion());
        questionCounter.setText("السؤال " + (currentQuestionIndex + 1) + "/" + questions.size());

        // عرض الصورة إذا كانت موجودة، وإخفاؤها إذا لم تكن موجودة
        if (current.getImageResource() != 0) {
            questionImage.setVisibility(View.VISIBLE);
            questionImage.setImageResource(current.getImageResource());
        } else {
            questionImage.setVisibility(View.GONE);
        }

        // تحديث نصوص الخيارات
        option1.setText(current.getOptions()[0]);
        option2.setText(current.getOptions()[1]);
        option3.setText(current.getOptions()[2]);
        option4.setText(current.getOptions()[3]);

        // إلغاء تحديد أي خيار تم اختياره سابقًا عند عرض سؤال جديد
        optionsGroup.setOnCheckedChangeListener(null);
        optionsGroup.clearCheck();

        // إذا كان المستخدم قد أجاب على هذا السؤال من قبل (عند العودة للخلف)، يتم تحديد إجابته المحفوظة
        if (userAnswers[currentQuestionIndex] != -1) {
            RadioButton savedOption = (RadioButton) optionsGroup.getChildAt(userAnswers[currentQuestionIndex]);
            if (savedOption != null) {
                savedOption.setChecked(true);
            }
        }
        // إعادة تفعيل مراقبة الخيارات لتسجيل الإجابات الجديدة
        setupRadioGroupListener();

        // إظهار أو إخفاء زر "السابق" حسب رقم السؤال
        prevBtn.setVisibility(currentQuestionIndex == 0 ? View.INVISIBLE : View.VISIBLE);
        // إظهار زر "إرسال" وإخفاء زر "التالي" في السؤال الأخير
        if (currentQuestionIndex == questions.size() - 1) {
            nextBtn.setVisibility(View.GONE);
            submitBtn.setVisibility(View.VISIBLE);
        } else {
            nextBtn.setVisibility(View.VISIBLE);
            submitBtn.setVisibility(View.GONE);
        }
    }

    // دالة لتهيئة وظائف الأزرار عند الضغط عليها
    private void initializeListeners() {
        // وظيفة زر "السابق"
        prevBtn.setOnClickListener(v -> {
            if (currentQuestionIndex > 0) {
                currentQuestionIndex--;
                displayQuestion(); // عرض السؤال السابق
            }
        });

        // وظيفة زر "التالي"
        nextBtn.setOnClickListener(v -> {
            // التأكد من أن المستخدم قد اختار إجابة
            if (userAnswers[currentQuestionIndex] == -1) {
                Toast.makeText(this, "الرجاء اختيار إجابة", Toast.LENGTH_SHORT).show();
                return;
            }
            if (currentQuestionIndex < questions.size() - 1) {
                currentQuestionIndex++;
                displayQuestion(); // عرض السؤال التالي
            }
        });

        // وظيفة زر "إرسال"
        submitBtn.setOnClickListener(v -> {
            if (userAnswers[currentQuestionIndex] == -1) {
                Toast.makeText(this, "الرجاء اختيار إجابة", Toast.LENGTH_SHORT).show();
                return;
            }
            calculateScore(); // حساب النتيجة
            showResults(); // عرض شاشة النتائج
        });
    }

    // دالة لتسجيل إجابة المستخدم عند اختيار أحد الخيارات
    private void setupRadioGroupListener() {
        optionsGroup.setOnCheckedChangeListener((group, checkedId) -> {
            View radioButton = optionsGroup.findViewById(checkedId);
            // حفظ رقم الخيار الذي اختاره المستخدم في مصفوفة الإجابات
            userAnswers[currentQuestionIndex] = optionsGroup.indexOfChild(radioButton);
        });
    }

    // دالة لحساب النتيجة النهائية
    private void calculateScore() {
        score = 0;
        for (int i = 0; i < questions.size(); i++) {
            // مقارنة إجابة المستخدم بالإجابة الصحيحة
            if (userAnswers[i] == questions.get(i).getCorrectAnswer()) {
                score++; // زيادة النتيجة بواحد
            }
        }
    }

    // دالة للانتقال إلى شاشة النتائج وإرسال البيانات
    private void showResults() {
        Intent intent = new Intent(QuizActivity.this, ResultsActivity.class);
        intent.putExtra("SCORE", score); // إرسال النتيجة
        intent.putExtra("TOTAL", questions.size()); // إرسال العدد الكلي للأسئلة
        startActivity(intent);
        finish(); // إغلاق شاشة الاختبار الحالية
    }

    // Class داخلي لتنظيم بيانات كل سؤال
    private static class Question {
        private String question;
        private String[] options;
        private int correctAnswer;
        private int imageResource;

        public Question(String question, String[] options, int correctAnswer, int imageResource) {
            this.question = question;
            this.options = options;
            this.correctAnswer = correctAnswer;
            this.imageResource = imageResource;
        }

        // دوال لجلب بيانات السؤال
        public String getQuestion() { return question; }
        public String[] getOptions() { return options; }
        public int getCorrectAnswer() { return correctAnswer; }
        public int getImageResource() { return imageResource; }
    }
}