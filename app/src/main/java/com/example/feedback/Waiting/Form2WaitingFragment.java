package com.example.feedback.Waiting;

import android.content.Context;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Toast;
import androidx.fragment.app.Fragment;
import com.example.feedback.R;
import com.example.feedback.databinding.FragmentForm2WaitingBinding;
import com.example.feedback.modelClass.Form2Model;
import com.example.feedback.results.WaitingFragment;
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
public class Form2WaitingFragment extends Fragment {
    private static String answer;
    int AllQuestion;
    FragmentForm2WaitingBinding binding;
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
        this.binding = FragmentForm2WaitingBinding.inflate(layoutInflater, viewGroup, false);
        this.sharedPreferences = requireActivity().getSharedPreferences("UserData", 0);
        LoadTextQuestion();
        EnableOption();
        ClearOption();
        this.binding.nextButton.setOnClickListener(new View.OnClickListener() { // from class: com.example.feedback.Waiting.Form2WaitingFragment$$ExternalSyntheticLambda5
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                m157x3c1031ad(view);
            }
        });
        return this.binding.getRoot();
    }

    /* JADX INFO: renamed from: lambda$onCreateView$0$com-example-feedback-Waiting-Form2WaitingFragment, reason: not valid java name */
    /* synthetic */ void m157x3c1031ad(View view) {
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
            getActivity().getSupportFragmentManager().beginTransaction().replace(R.id.wrapper, new WaitingFragment(this.right, this.AllQuestion)).commit();
            this.list.clear();
            this.position = 0;
        }
    }

    private void LoadTextQuestion() {
        this.list.add(new Form2Model("Какая из следующих характеристик наиболее типична для геймификации в образовательном процессе?", "a) Сосредоточение на теоретических аспектах предмета", "b) Применение игровых элементов для повышения мотивации и вовлеченности", "c) Использование исключительно традиционных методов обучения", "d) Преподавание через лекции и семинары", "b) Применение игровых элементов для повышения мотивации и вовлеченности"));
        this.list.add(new Form2Model("Какое преимущество проектного обучения делает его особенно эффективным?", "a) Оно фокусируется на заучивании фактов", "b) Оно способствует развитию навыков самостоятельного решения проблем и критического мышления", "c) Оно исключает работу в группах", "d) Оно не требует участия учителя", "b) Оно способствует развитию навыков самостоятельного решения проблем и критического мышления"));
        this.list.add(new Form2Model("Какие технологии чаще всего применяются в дистанционном обучении?", "a) Традиционные учебники и тетради", "b) Преподавание в классе с доской и мелом", "c) Видеоконференции и платформы для онлайн-обучения", "d) Прямое взаимодействие с учителем", "c) Видеоконференции и платформы для онлайн-обучения"));
        this.list.add(new Form2Model("В проектном обучении роль учителя чаще всего заключается в...", "a) Направлении и консультировании студентов в процессе работы над проектами", "b) Передаче знаний через лекции", "c) Контроле за дисциплиной", "d) Проведении экзаменов", "a) Направлении и консультировании студентов в процессе работы над проектами"));
        this.list.add(new Form2Model("Какой из перечисленных методов лучше всего способствует развитию критического мышления у студентов?", "a) Чтение лекций", "b) Мнемоническое заучивание", "c) Просмотр видеоуроков", "d) Проектное обучение", "d) Проектное обучение"));
        this.list.add(new Form2Model("Как геймификация влияет на учебный процесс?", "a) Снижает интерес учащихся", "b) Повышает уровень вовлеченности и мотивации учащихся", "c) Усложняет процесс обучения", "d) Исключает практическое применение знаний", "b) Повышает уровень вовлеченности и мотивации учащихся"));
        this.list.add(new Form2Model("Какой подход к обучению способствует индивидуализации образовательного процесса?", "a) Традиционные классы и лекции", "b) Интеграция цифровых технологий и онлайн-ресурсов", "c) Унифицированное обучение для всех", "d) Исключительно теоретическое обучение", "b) Интеграция цифровых технологий и онлайн-ресурсов"));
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
        this.binding.op1.setOnClickListener(new View.OnClickListener() { // from class: com.example.feedback.Waiting.Form2WaitingFragment$$ExternalSyntheticLambda0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                m158xaf0f8022(view);
            }
        });
        this.binding.op2.setOnClickListener(new View.OnClickListener() { // from class: com.example.feedback.Waiting.Form2WaitingFragment$$ExternalSyntheticLambda2
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                m159xf29a9de3(view);
            }
        });
        this.binding.op3.setOnClickListener(new View.OnClickListener() { // from class: com.example.feedback.Waiting.Form2WaitingFragment$$ExternalSyntheticLambda3
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                m160x3625bba4(view);
            }
        });
        this.binding.op4.setOnClickListener(new View.OnClickListener() { // from class: com.example.feedback.Waiting.Form2WaitingFragment$$ExternalSyntheticLambda4
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                m161x79b0d965(view);
            }
        });
    }

    /* JADX INFO: renamed from: lambda$optionCheckUp$1$com-example-feedback-Waiting-Form2WaitingFragment, reason: not valid java name */
    /* synthetic */ void m158xaf0f8022(View view) {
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

    /* JADX INFO: renamed from: lambda$optionCheckUp$2$com-example-feedback-Waiting-Form2WaitingFragment, reason: not valid java name */
    /* synthetic */ void m159xf29a9de3(View view) {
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

    /* JADX INFO: renamed from: lambda$optionCheckUp$3$com-example-feedback-Waiting-Form2WaitingFragment, reason: not valid java name */
    /* synthetic */ void m160x3625bba4(View view) {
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

    /* JADX INFO: renamed from: lambda$optionCheckUp$4$com-example-feedback-Waiting-Form2WaitingFragment, reason: not valid java name */
    /* synthetic */ void m161x79b0d965(View view) {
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
            firebaseFirestore.collection(Constanst.KEY_COLLECTION_WAITING_QUIZ_4).whereEqualTo(Constanst.KEY_QUIZER_ID, string).whereEqualTo(Constanst.KEY_QUESTION, strTrim).get().addOnSuccessListener(new OnSuccessListener() { // from class: com.example.feedback.Waiting.Form2WaitingFragment$$ExternalSyntheticLambda6
                @Override // com.google.android.gms.tasks.OnSuccessListener
                public final void onSuccess(Object obj) {
                    m167xe3652bd1(firebaseFirestore, str, string, string2, strTrim, (QuerySnapshot) obj);
                }
            }).addOnFailureListener(new OnFailureListener() { // from class: com.example.feedback.Waiting.Form2WaitingFragment$$ExternalSyntheticLambda7
                @Override // com.google.android.gms.tasks.OnFailureListener
                public final void onFailure(Exception exc) {
                    m162x5c3d86cf(exc);
                }
            });
        } else {
            showToast("User information not found");
        }
    }

    /* JADX INFO: renamed from: lambda$saveAnswer$9$com-example-feedback-Waiting-Form2WaitingFragment, reason: not valid java name */
    /* synthetic */ void m167xe3652bd1(FirebaseFirestore firebaseFirestore, String str, String str2, String str3, String str4, QuerySnapshot querySnapshot) {
        if (!querySnapshot.isEmpty()) {
            Iterator<DocumentSnapshot> it = querySnapshot.getDocuments().iterator();
            if (it.hasNext()) {
                firebaseFirestore.collection(Constanst.KEY_COLLECTION_WAITING_QUIZ_4).document(it.next().getId()).update(Constanst.KEY_ANSWER, str, Constanst.KEY_CORRECT_ANSWER, this.form2Model.getCorrectAns()).addOnSuccessListener(new OnSuccessListener() { // from class: com.example.feedback.Waiting.Form2WaitingFragment$$ExternalSyntheticLambda8
                    @Override // com.google.android.gms.tasks.OnSuccessListener
                    public final void onSuccess(Object obj) {
                        m163xd538b4cd((Void) obj);
                    }
                }).addOnFailureListener(new OnFailureListener() { // from class: com.example.feedback.Waiting.Form2WaitingFragment$$ExternalSyntheticLambda9
                    @Override // com.google.android.gms.tasks.OnFailureListener
                    public final void onFailure(Exception exc) {
                        m164x18c3d28e(exc);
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
        firebaseFirestore.collection(Constanst.KEY_COLLECTION_WAITING_QUIZ_4).add(map).addOnSuccessListener(new OnSuccessListener() { // from class: com.example.feedback.Waiting.Form2WaitingFragment$$ExternalSyntheticLambda10
            @Override // com.google.android.gms.tasks.OnSuccessListener
            public final void onSuccess(Object obj) {
                m165x5c4ef04f((DocumentReference) obj);
            }
        }).addOnFailureListener(new OnFailureListener() { // from class: com.example.feedback.Waiting.Form2WaitingFragment$$ExternalSyntheticLambda1
            @Override // com.google.android.gms.tasks.OnFailureListener
            public final void onFailure(Exception exc) {
                m166x9fda0e10(exc);
            }
        });
    }

    /* JADX INFO: renamed from: lambda$saveAnswer$5$com-example-feedback-Waiting-Form2WaitingFragment, reason: not valid java name */
    /* synthetic */ void m163xd538b4cd(Void r1) {
        showToast("Answer updated successfully");
    }

    /* JADX INFO: renamed from: lambda$saveAnswer$6$com-example-feedback-Waiting-Form2WaitingFragment, reason: not valid java name */
    /* synthetic */ void m164x18c3d28e(Exception exc) {
        showToast("Failed to update answer: " + exc.getMessage());
    }

    /* JADX INFO: renamed from: lambda$saveAnswer$7$com-example-feedback-Waiting-Form2WaitingFragment, reason: not valid java name */
    /* synthetic */ void m165x5c4ef04f(DocumentReference documentReference) {
        showToast("Answer saved successfully");
    }

    /* JADX INFO: renamed from: lambda$saveAnswer$8$com-example-feedback-Waiting-Form2WaitingFragment, reason: not valid java name */
    /* synthetic */ void m166x9fda0e10(Exception exc) {
        showToast("Failed to save answer: " + exc.getMessage());
    }

    /* JADX INFO: renamed from: lambda$saveAnswer$10$com-example-feedback-Waiting-Form2WaitingFragment, reason: not valid java name */
    /* synthetic */ void m162x5c3d86cf(Exception exc) {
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
