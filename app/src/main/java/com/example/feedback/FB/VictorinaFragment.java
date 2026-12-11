package com.example.feedback.FB;

import android.content.Context;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Toast;
import androidx.fragment.app.Fragment;
import com.example.feedback.R;
import com.example.feedback.databinding.FragmentVictorinaBinding;
import com.example.feedback.modelClass.Form2Model;
import com.example.feedback.results.FBFragment;
import com.example.feedback.utilities.Constanst;
import com.google.android.gms.tasks.OnFailureListener;
import com.google.android.gms.tasks.OnSuccessListener;
import com.google.firebase.firestore.DocumentReference;
import com.google.firebase.firestore.DocumentSnapshot;
import com.google.firebase.firestore.FirebaseFirestore;
import com.google.firebase.firestore.QuerySnapshot;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Objects;

/* JADX INFO: loaded from: classes.dex */
public class VictorinaFragment extends Fragment {
    private static String answer;
    int AllQuestion;
    FragmentVictorinaBinding binding;
    Form2Model form2Model;
    String listSize;
    private Context mContext;
    String positionNo;
    private SharedPreferences sharedPreferences;
    private int position = 0;
    int right = 0;
    private ArrayList<Form2Model> list = new ArrayList<>();

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        this.binding = FragmentVictorinaBinding.inflate(layoutInflater, viewGroup, false);
        this.sharedPreferences = requireActivity().getSharedPreferences("UserData", 0);
        LoadTextQuestion();
        EnableOption();
        ClearOption();
        this.binding.nextButton.setOnClickListener(new View.OnClickListener() { // from class: com.example.feedback.FB.VictorinaFragment$$ExternalSyntheticLambda1
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                m122lambda$onCreateView$0$comexamplefeedbackFBVictorinaFragment(view);
            }
        });
        return this.binding.getRoot();
    }

    /* JADX INFO: renamed from: lambda$onCreateView$0$com-example-feedback-FB-VictorinaFragment, reason: not valid java name */
    /* synthetic */ void m122lambda$onCreateView$0$comexamplefeedbackFBVictorinaFragment(View view) {
        this.position++;
        LoadTextQuestion();
        EnableOption();
        ClearOption();
        checkNext();
    }

    private void ClearOption() {
        this.binding.op1.setBackgroundResource(R.drawable.question_item);
        this.binding.op2.setBackgroundResource(R.drawable.question_item);
        this.binding.op3.setBackgroundResource(R.drawable.question_item);
        this.binding.op4.setBackgroundResource(R.drawable.question_item);
    }

    private void EnableOption() {
        this.binding.op1.setEnabled(true);
        this.binding.op2.setEnabled(true);
        this.binding.op3.setEnabled(true);
        this.binding.op4.setEnabled(true);
        this.binding.nextButton.setEnabled(false);
    }

    private void checkNext() {
        if (this.position == this.AllQuestion) {
            getActivity().getSupportFragmentManager().beginTransaction().replace(R.id.wrapper, new FBFragment(this.right, this.AllQuestion)).commit();
            this.list.clear();
            this.position = 0;
        }
    }

    private void LoadTextQuestion() {
        this.list.add(new Form2Model("Какое понятие описывает идею о том, что уровень развития ребенка, которого он может достичь самостоятельно, и уровень развития, который может достичь при поддержке взрослого, образуют \"зону ближайшего развития\"?", "a) Диссонанс когнитивного развития", "b) Социокультурный разрыв", "c) Психологическая дистанция", "d) Зона ближайшего развития", "d) Зона ближайшего развития"));
        this.list.add(new Form2Model("Какая теория обучения утверждает, что поведение формируется на основе последствий, включая награды и наказания?", "a) Теория обучения посредством наград и усиления", "b) Теория оперантного условного рефлекса", "c) Теория когнитивного развития", "d) Теория конструктивизма", "b) Теория оперантного условного рефлекса"));
        this.list.add(new Form2Model("Какие факторы влияют на мотивацию учащихся согласно теории самоопределения?", "a) Внешние стимулы и награды", "b) Внутренняя мотивация, компетентность, связь и автономия", "c) Только внешние награды", "d) Финансовые стимулы и премии", "b) Внутренняя мотивация, компетентность, связь и автономия"));
        this.list.add(new Form2Model("Какой метод обучения акцентирует внимание на реальных проблемах и задачах, ставя перед учащимися цели, которые они должны достичь?", "a) Репетиторство", "b) Проектное обучение", "c) Метод лекций", "d) Обучение через чтение учебников", "b) Проектное обучение"));
        this.list.add(new Form2Model("Что предполагает теория конструктивизма в контексте обучения?", "a) Пассивное усвоение знаний от преподавателя", "b) Учащиеся активно строят свои знания и понимание", "c) Передача готовых знаний учителем", "d) Подчинение учеников авторитету преподавателя", "b) Учащиеся активно строят свои знания и понимание"));
        this.list.add(new Form2Model("Какое значение имеет понятие \"метакогнитивные стратегии\" в контексте психологии обучения?", "a) Способы оценки собственного понимания и контроля над ним", "b) Оценка психологического состояния ученика", "c) Методы оценки успеваемости учащихся", "d) Использование технологий в процессе обучения", "a) Способы оценки собственного понимания и контроля над ним"));
        this.list.add(new Form2Model("Как социокультурный контекст влияет на процесс обучения?", "a) Не оказывает существенного влияния", "b) Важен для формирования знаний и умений учащихся", "c) Влияет только на поведение учеников в классе", "d) Влияет только на обучение детей с особыми потребностями", "b) Важен для формирования знаний и умений учащихся"));
        this.AllQuestion = 7;
        this.listSize = String.valueOf(7);
        this.binding.totalQ.setText("/" + this.listSize);
        int i = this.position;
        if (i != this.AllQuestion) {
            this.positionNo = String.valueOf(i + 1);
            this.binding.qNo.setText(this.positionNo);
        } else {
            this.positionNo = String.valueOf(i);
            this.binding.qNo.setText(this.positionNo);
        }
        Form2Model form2Model = this.list.get(this.position);
        this.form2Model = form2Model;
        answer = form2Model.getCorrectAns();
        this.binding.questionCon.setText(this.form2Model.getQuestion());
        this.binding.op1.setText(this.form2Model.getOp1());
        this.binding.op2.setText(this.form2Model.getOp2());
        this.binding.op3.setText(this.form2Model.getOp3());
        this.binding.op4.setText(this.form2Model.getOp4());
        optionCheckUp();
    }

    private void optionCheckUp() {
        this.binding.op1.setOnClickListener(new View.OnClickListener() { // from class: com.example.feedback.FB.VictorinaFragment$$ExternalSyntheticLambda5
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                m123lambda$optionCheckUp$1$comexamplefeedbackFBVictorinaFragment(view);
            }
        });
        this.binding.op2.setOnClickListener(new View.OnClickListener() { // from class: com.example.feedback.FB.VictorinaFragment$$ExternalSyntheticLambda6
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                m124lambda$optionCheckUp$2$comexamplefeedbackFBVictorinaFragment(view);
            }
        });
        this.binding.op3.setOnClickListener(new View.OnClickListener() { // from class: com.example.feedback.FB.VictorinaFragment$$ExternalSyntheticLambda7
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                m125lambda$optionCheckUp$3$comexamplefeedbackFBVictorinaFragment(view);
            }
        });
        this.binding.op4.setOnClickListener(new View.OnClickListener() { // from class: com.example.feedback.FB.VictorinaFragment$$ExternalSyntheticLambda8
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                m126lambda$optionCheckUp$4$comexamplefeedbackFBVictorinaFragment(view);
            }
        });
    }

    /* JADX INFO: renamed from: lambda$optionCheckUp$1$com-example-feedback-FB-VictorinaFragment, reason: not valid java name */
    /* synthetic */ void m123lambda$optionCheckUp$1$comexamplefeedbackFBVictorinaFragment(View view) {
        saveAnswer(this.form2Model.getOp1());
        if (Objects.equals(this.form2Model.getOp1(), this.form2Model.getCorrectAns())) {
            this.right++;
            this.binding.op1.setBackgroundResource(R.drawable.right_bg);
        } else {
            ShowRightAnswer();
            this.binding.op1.setBackgroundResource(R.drawable.wrong_bg);
        }
        DisableOption();
    }

    /* JADX INFO: renamed from: lambda$optionCheckUp$2$com-example-feedback-FB-VictorinaFragment, reason: not valid java name */
    /* synthetic */ void m124lambda$optionCheckUp$2$comexamplefeedbackFBVictorinaFragment(View view) {
        saveAnswer(this.form2Model.getOp2());
        if (Objects.equals(this.form2Model.getOp2(), this.form2Model.getCorrectAns())) {
            this.right++;
            this.binding.op2.setBackgroundResource(R.drawable.right_bg);
        } else {
            ShowRightAnswer();
            this.binding.op2.setBackgroundResource(R.drawable.wrong_bg);
        }
        DisableOption();
    }

    /* JADX INFO: renamed from: lambda$optionCheckUp$3$com-example-feedback-FB-VictorinaFragment, reason: not valid java name */
    /* synthetic */ void m125lambda$optionCheckUp$3$comexamplefeedbackFBVictorinaFragment(View view) {
        saveAnswer(this.form2Model.getOp3());
        if (Objects.equals(this.form2Model.getOp3(), this.form2Model.getCorrectAns())) {
            this.right++;
            this.binding.op3.setBackgroundResource(R.drawable.right_bg);
        } else {
            ShowRightAnswer();
            this.binding.op3.setBackgroundResource(R.drawable.wrong_bg);
        }
        DisableOption();
    }

    /* JADX INFO: renamed from: lambda$optionCheckUp$4$com-example-feedback-FB-VictorinaFragment, reason: not valid java name */
    /* synthetic */ void m126lambda$optionCheckUp$4$comexamplefeedbackFBVictorinaFragment(View view) {
        saveAnswer(this.form2Model.getOp4());
        if (Objects.equals(this.form2Model.getOp4(), this.form2Model.getCorrectAns())) {
            this.right++;
            this.binding.op4.setBackgroundResource(R.drawable.right_bg);
        } else {
            ShowRightAnswer();
            this.binding.op4.setBackgroundResource(R.drawable.wrong_bg);
        }
        DisableOption();
    }

    private void DisableOption() {
        this.binding.op1.setEnabled(false);
        this.binding.op2.setEnabled(false);
        this.binding.op3.setEnabled(false);
        this.binding.op4.setEnabled(false);
        this.binding.nextButton.setEnabled(true);
    }

    private void ShowRightAnswer() {
        if (Objects.equals(this.form2Model.getOp1(), this.form2Model.getCorrectAns())) {
            this.binding.op1.setBackgroundResource(R.drawable.right_bg);
            return;
        }
        if (Objects.equals(this.form2Model.getOp2(), this.form2Model.getCorrectAns())) {
            this.binding.op2.setBackgroundResource(R.drawable.right_bg);
        } else if (Objects.equals(this.form2Model.getOp3(), this.form2Model.getCorrectAns())) {
            this.binding.op3.setBackgroundResource(R.drawable.right_bg);
        } else if (Objects.equals(this.form2Model.getOp4(), this.form2Model.getCorrectAns())) {
            this.binding.op4.setBackgroundResource(R.drawable.right_bg);
        }
    }

    private void saveAnswer(final String str) {
        final String strTrim = this.binding.questionCon.getText().toString().trim();
        final String string = this.sharedPreferences.getString(Constanst.KEY_USER_ID, "");
        final String string2 = this.sharedPreferences.getString(Constanst.KEY_NAME, "");
        if (!strTrim.isEmpty() && !str.isEmpty() && !string.isEmpty() && !string2.isEmpty()) {
            final FirebaseFirestore firebaseFirestore = FirebaseFirestore.getInstance();
            firebaseFirestore.collection(Constanst.KEY_COLLECTION_QUIZ_4).whereEqualTo(Constanst.KEY_QUIZER_ID, string).whereEqualTo(Constanst.KEY_QUESTION, strTrim).get().addOnSuccessListener(new OnSuccessListener() { // from class: com.example.feedback.FB.VictorinaFragment$$ExternalSyntheticLambda9
                @Override // com.google.android.gms.tasks.OnSuccessListener
                public final void onSuccess(Object obj) {
                    m132lambda$saveAnswer$9$comexamplefeedbackFBVictorinaFragment(firebaseFirestore, str, string, string2, strTrim, (QuerySnapshot) obj);
                }
            }).addOnFailureListener(new OnFailureListener() { // from class: com.example.feedback.FB.VictorinaFragment$$ExternalSyntheticLambda10
                @Override // com.google.android.gms.tasks.OnFailureListener
                public final void onFailure(Exception exc) {
                    m127lambda$saveAnswer$10$comexamplefeedbackFBVictorinaFragment(exc);
                }
            });
        } else {
            showToast("User information not found");
        }
    }

    /* JADX INFO: renamed from: lambda$saveAnswer$9$com-example-feedback-FB-VictorinaFragment, reason: not valid java name */
    /* synthetic */ void m132lambda$saveAnswer$9$comexamplefeedbackFBVictorinaFragment(FirebaseFirestore firebaseFirestore, String str, String str2, String str3, String str4, QuerySnapshot querySnapshot) {
        if (!querySnapshot.isEmpty()) {
            Iterator<DocumentSnapshot> it = querySnapshot.getDocuments().iterator();
            if (it.hasNext()) {
                firebaseFirestore.collection(Constanst.KEY_COLLECTION_QUIZ_4).document(it.next().getId()).update(Constanst.KEY_ANSWER, str, Constanst.KEY_CORRECT_ANSWER, this.form2Model.getCorrectAns()).addOnSuccessListener(new OnSuccessListener() { // from class: com.example.feedback.FB.VictorinaFragment$$ExternalSyntheticLambda0
                    @Override // com.google.android.gms.tasks.OnSuccessListener
                    public final void onSuccess(Object obj) {
                        m128lambda$saveAnswer$5$comexamplefeedbackFBVictorinaFragment((Void) obj);
                    }
                }).addOnFailureListener(new OnFailureListener() { // from class: com.example.feedback.FB.VictorinaFragment$$ExternalSyntheticLambda2
                    @Override // com.google.android.gms.tasks.OnFailureListener
                    public final void onFailure(Exception exc) {
                        m129lambda$saveAnswer$6$comexamplefeedbackFBVictorinaFragment(exc);
                    }
                });
                return;
            }
        }
        HashMap map = new HashMap();
        map.put(Constanst.KEY_QUIZER_ID, str2);
        map.put(Constanst.KEY_QUIZER_NAME, str3);
        map.put(Constanst.KEY_QUESTION, str4);
        map.put(Constanst.KEY_ANSWER, str);
        map.put(Constanst.KEY_CORRECT_ANSWER, this.form2Model.getCorrectAns());
        firebaseFirestore.collection(Constanst.KEY_COLLECTION_QUIZ_4).add(map).addOnSuccessListener(new OnSuccessListener() { // from class: com.example.feedback.FB.VictorinaFragment$$ExternalSyntheticLambda3
            @Override // com.google.android.gms.tasks.OnSuccessListener
            public final void onSuccess(Object obj) {
                m130lambda$saveAnswer$7$comexamplefeedbackFBVictorinaFragment((DocumentReference) obj);
            }
        }).addOnFailureListener(new OnFailureListener() { // from class: com.example.feedback.FB.VictorinaFragment$$ExternalSyntheticLambda4
            @Override // com.google.android.gms.tasks.OnFailureListener
            public final void onFailure(Exception exc) {
                m131lambda$saveAnswer$8$comexamplefeedbackFBVictorinaFragment(exc);
            }
        });
    }

    /* JADX INFO: renamed from: lambda$saveAnswer$5$com-example-feedback-FB-VictorinaFragment, reason: not valid java name */
    /* synthetic */ void m128lambda$saveAnswer$5$comexamplefeedbackFBVictorinaFragment(Void r1) {
        showToast("Answer updated successfully");
    }

    /* JADX INFO: renamed from: lambda$saveAnswer$6$com-example-feedback-FB-VictorinaFragment, reason: not valid java name */
    /* synthetic */ void m129lambda$saveAnswer$6$comexamplefeedbackFBVictorinaFragment(Exception exc) {
        showToast("Failed to update answer: " + exc.getMessage());
    }

    /* JADX INFO: renamed from: lambda$saveAnswer$7$com-example-feedback-FB-VictorinaFragment, reason: not valid java name */
    /* synthetic */ void m130lambda$saveAnswer$7$comexamplefeedbackFBVictorinaFragment(DocumentReference documentReference) {
        showToast("Answer saved successfully");
    }

    /* JADX INFO: renamed from: lambda$saveAnswer$8$com-example-feedback-FB-VictorinaFragment, reason: not valid java name */
    /* synthetic */ void m131lambda$saveAnswer$8$comexamplefeedbackFBVictorinaFragment(Exception exc) {
        showToast("Failed to save answer: " + exc.getMessage());
    }

    /* JADX INFO: renamed from: lambda$saveAnswer$10$com-example-feedback-FB-VictorinaFragment, reason: not valid java name */
    /* synthetic */ void m127lambda$saveAnswer$10$comexamplefeedbackFBVictorinaFragment(Exception exc) {
        showToast("Failed to search for existing documents: " + exc.getMessage());
    }

    @Override // androidx.fragment.app.Fragment
    public void onAttach(Context context) {
        super.onAttach(context);
        this.mContext = context;
    }

    private void showToast(String str) {
        Toast.makeText(this.mContext, str, 0).show();
    }
}
