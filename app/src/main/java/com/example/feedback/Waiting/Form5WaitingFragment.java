package com.example.feedback.Waiting;

import android.content.Context;
import android.graphics.Typeface;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.Animation;
import android.view.animation.AnimationUtils;
import android.widget.EditText;
import android.widget.LinearLayout;
import android.widget.TextView;
import android.widget.Toast;
import androidx.fragment.app.Fragment;
import com.example.feedback.R;
import com.example.feedback.databinding.FragmentForm5WaitingBinding;
import com.example.feedback.modelClass.QuestionModel;
import com.example.feedback.results.ResultWaitingFragment;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public class Form5WaitingFragment extends Fragment {
    private int allQuestions;
    private FragmentForm5WaitingBinding binding;
    private List<TextView> letterTextViews;
    private Context mContext;
    private int maxPresCounter;
    private List<QuestionModel> questionList;
    private QuestionModel questionModel;
    private Animation smallbigforth;
    private int presCounter = 0;
    private int position = 0;

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        this.binding = FragmentForm5WaitingBinding.inflate(layoutInflater, viewGroup, false);
        Context context = getContext();
        this.mContext = context;
        this.smallbigforth = AnimationUtils.loadAnimation(context, R.anim.smallbigforth);
        initQuestions();
        loadNextQuestion();
        this.binding.nextButton.setOnClickListener(new View.OnClickListener() { // from class: com.example.feedback.Waiting.Form5WaitingFragment$$ExternalSyntheticLambda1
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                m188xe0c5cb4a(view);
            }
        });
        return this.binding.getRoot();
    }

    /* JADX INFO: renamed from: lambda$onCreateView$0$com-example-feedback-Waiting-Form5WaitingFragment, reason: not valid java name */
    /* synthetic */ void m188xe0c5cb4a(View view) {
        saveAnswer();
    }

    private void initQuestions() {
        ArrayList arrayList = new ArrayList();
        this.questionList = arrayList;
        arrayList.add(new QuestionModel("Какое ключевое качество Вы хотите развить на этом курсе?", new String[]{"О", "Т", "Р", "Л", "И", "Е", "В", "С", "Д"}, "Лидерство"));
        this.questionList.add(new QuestionModel("Какой формат обучения для Вас наиболее удобен?", new String[]{"Н", "А", "Й", "Н", "О", "Л"}, "Онлайн"));
        this.questionList.add(new QuestionModel("Что для Вас самое важное в содержании курса?", new String[]{"И", "Т", "П", "Р", "К", "А", "К", "А"}, "Практика"));
        this.questionList.add(new QuestionModel("Какую основную проблему Вы хотите решить, пройдя этот курс?", new String[]{"В", "Ы", "Н", "А", "И", "К", "А"}, "Навыки"));
        this.questionList.add(new QuestionModel("Что мотивирует Вас проходить этот курс?", new String[]{"Р", "А", "Е", "Р", "Ь", "К", "А"}, "Карьера"));
        this.questionList.add(new QuestionModel("Какую роль для Вас играет общение с коллегами на курсе?", new String[]{"С", "О", "А", "Е", "В", "И", "З", "Й", "И", "Е", "Д", "Т", "Е", "В", "М"}, "Взаимодействие"));
        this.questionList.add(new QuestionModel("Какой длительности курс Вы считаете идеальным?", new String[]{"Е", "Ц", "М", "Я", "С"}, "Месяц"));
        this.allQuestions = this.questionList.size();
        updateQuestionCounter();
    }

    private void loadNextQuestion() {
        if (this.position < this.questionList.size()) {
            updateQuestionCounter();
            displayQuestion(this.questionList.get(this.position));
        }
    }

    private void displayQuestion(QuestionModel questionModel) {
        this.binding.textQuestion.setText(questionModel.getQuestion());
        this.maxPresCounter = questionModel.getAnswer().length();
        this.presCounter = 0;
        this.binding.editText.setText("");
        this.binding.layoutParent1.removeAllViews();
        String[] strArrShuffleArray = shuffleArray(questionModel.getLetters());
        this.letterTextViews = new ArrayList();
        LinearLayout linearLayoutCreateNewRow = createNewRow();
        for (String str : strArrShuffleArray) {
            if (linearLayoutCreateNewRow.getChildCount() >= 5) {
                this.binding.layoutParent1.addView(linearLayoutCreateNewRow);
                linearLayoutCreateNewRow = createNewRow();
            }
            this.letterTextViews.add(addView(linearLayoutCreateNewRow, str, this.binding.editText));
        }
        this.binding.layoutParent1.addView(linearLayoutCreateNewRow);
    }

    private LinearLayout createNewRow() {
        LinearLayout linearLayout = new LinearLayout(this.mContext);
        linearLayout.setLayoutParams(new LinearLayout.LayoutParams(-1, -2));
        linearLayout.setOrientation(0);
        return linearLayout;
    }

    private String[] shuffleArray(String[] strArr) {
        ArrayList arrayList = new ArrayList();
        Collections.addAll(arrayList, strArr);
        Collections.shuffle(arrayList);
        return (String[]) arrayList.toArray(new String[0]);
    }

    private TextView addView(LinearLayout linearLayout, final String str, final EditText editText) {
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-2, -2);
        layoutParams.rightMargin = 30;
        final TextView textView = new TextView(this.mContext);
        textView.setLayoutParams(layoutParams);
        textView.setBackground(this.mContext.getResources().getDrawable(R.drawable.bgpink));
        textView.setTextColor(this.mContext.getResources().getColor(R.color.black));
        textView.setGravity(17);
        textView.setText(str);
        textView.setClickable(true);
        textView.setFocusable(true);
        textView.setTextSize(32.0f);
        Typeface typefaceCreateFromAsset = Typeface.createFromAsset(this.mContext.getAssets(), "fonts/FredokaOneRegular.ttf");
        textView.setTypeface(typefaceCreateFromAsset);
        editText.setTypeface(typefaceCreateFromAsset);
        textView.setOnClickListener(new View.OnClickListener() { // from class: com.example.feedback.Waiting.Form5WaitingFragment$$ExternalSyntheticLambda0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                m187x35827357(editText, str, textView, view);
            }
        });
        linearLayout.addView(textView);
        return textView;
    }

    /* JADX INFO: renamed from: lambda$addView$1$com-example-feedback-Waiting-Form5WaitingFragment, reason: not valid java name */
    /* synthetic */ void m187x35827357(EditText editText, String str, TextView textView, View view) {
        int i = this.presCounter;
        if (i < this.maxPresCounter) {
            if (i == 0) {
                editText.setText("");
            }
            editText.setText(editText.getText().toString() + str);
            textView.startAnimation(this.smallbigforth);
            textView.animate().alpha(0.0f).setDuration(300L);
            this.presCounter++;
        }
    }

    private void saveAnswer() {
        EditText editText = this.binding.editText;
        if (editText.getText().toString().trim().toLowerCase().equals(this.questionList.get(this.position).getAnswer().toLowerCase())) {
            int i = this.position + 1;
            this.position = i;
            if (i < this.allQuestions) {
                loadNextQuestion();
                return;
            }
            getActivity().getSupportFragmentManager().beginTransaction().replace(R.id.wrapper, new ResultWaitingFragment()).commit();
            this.questionList.clear();
            this.position = 0;
            return;
        }
        editText.setText("");
        this.presCounter = 0;
        Iterator<TextView> it = this.letterTextViews.iterator();
        while (it.hasNext()) {
            it.next().setAlpha(1.0f);
        }
        Toast.makeText(this.mContext, "Неправильно", 0).show();
    }

    private void updateQuestionCounter() {
        this.binding.qNo.setText(String.valueOf(this.position + 1));
        this.binding.totalQ.setText("/" + this.allQuestions);
    }
}
