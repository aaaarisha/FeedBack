package com.example.feedback.FB;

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
import com.example.feedback.databinding.FragmentForm5FBBinding;
import com.example.feedback.modelClass.QuestionModel;
import com.example.feedback.results.ResultFragment;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public class Form5FBFragment extends Fragment {
    private int allQuestions;
    FragmentForm5FBBinding binding;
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
        this.binding = FragmentForm5FBBinding.inflate(layoutInflater, viewGroup, false);
        Context context = getContext();
        this.mContext = context;
        this.smallbigforth = AnimationUtils.loadAnimation(context, R.anim.smallbigforth);
        initQuestions();
        loadNextQuestion();
        this.binding.nextButton.setOnClickListener(new View.OnClickListener() { // from class: com.example.feedback.FB.Form5FBFragment$$ExternalSyntheticLambda1
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                m107lambda$onCreateView$0$comexamplefeedbackFBForm5FBFragment(view);
            }
        });
        return this.binding.getRoot();
    }

    /* JADX INFO: renamed from: lambda$onCreateView$0$com-example-feedback-FB-Form5FBFragment, reason: not valid java name */
    /* synthetic */ void m107lambda$onCreateView$0$comexamplefeedbackFBForm5FBFragment(View view) {
        saveAnswer();
    }

    private void initQuestions() {
        ArrayList arrayList = new ArrayList();
        this.questionList = arrayList;
        arrayList.add(new QuestionModel("Какое основное достижение вы получили, пройдя этот курс?", new String[]{"О", "Н", "И", "З", "А", "Н", "И", "Е"}, "Знание"));
        this.questionList.add(new QuestionModel("Какой метод обучения вам понравился больше всего?", new String[]{"Я", "Л", "Е", "Ц", "К", "И", "А"}, "Лекция"));
        this.questionList.add(new QuestionModel("Что для вас стало самым полезным из содержания курса?", new String[]{"А", "М", "Т", "О", "Д", "И", "К", "Е", "М"}, "Методика"));
        this.questionList.add(new QuestionModel("Какую ключевую компетенцию вы развили на этом курсе?", new String[]{"Е", "Н", "А", "Н", "И", "И", "В", "М", "А"}, "Внимание"));
        this.questionList.add(new QuestionModel("Что вас больше всего вдохновило во время прохождения курса?", new String[]{"О", "Д", "С", "Ж", "Т", "И", "Н", "И", "Е", "Е"}, "Достижение"));
        this.questionList.add(new QuestionModel("Какая часть курса оказалась для вас самой увлекательной?", new String[]{"Т", "Р", "А", "Б", "А", "О", "Л"}, "Работа"));
        this.questionList.add(new QuestionModel("Какой тип задания вы считаете наиболее эффективным?", new String[]{"С", "Е", "Т", "Т", "И"}, "Тест"));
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
        textView.setOnClickListener(new View.OnClickListener() { // from class: com.example.feedback.FB.Form5FBFragment$$ExternalSyntheticLambda0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                m106lambda$addView$1$comexamplefeedbackFBForm5FBFragment(editText, str, textView, view);
            }
        });
        linearLayout.addView(textView);
        return textView;
    }

    /* JADX INFO: renamed from: lambda$addView$1$com-example-feedback-FB-Form5FBFragment, reason: not valid java name */
    /* synthetic */ void m106lambda$addView$1$comexamplefeedbackFBForm5FBFragment(EditText editText, String str, TextView textView, View view) {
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
            getActivity().getSupportFragmentManager().beginTransaction().replace(R.id.wrapper, new ResultFragment()).commit();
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
