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
import com.example.feedback.databinding.FragmentForm4WaitingBinding;
import com.example.feedback.modelClass.Form3Model;
import com.example.feedback.results.ResultFragment;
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

/* JADX INFO: loaded from: classes.dex */
public class Form4WaitingFragment extends Fragment {
    int AllQuestion;
    FragmentForm4WaitingBinding binding;
    Form3Model form3Model;
    String listSize;
    private Context mContext;
    String positionNo;
    private SharedPreferences sharedPreferences;
    private ArrayList<Form3Model> list = new ArrayList<>();
    private int position = 0;

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        this.binding = FragmentForm4WaitingBinding.inflate(layoutInflater, viewGroup, false);
        this.sharedPreferences = requireActivity().getSharedPreferences("UserData", 0);
        LoadTextQuestion();
        this.binding.nextButton.setOnClickListener(new View.OnClickListener() { // from class: com.example.feedback.Waiting.Form4WaitingFragment$$ExternalSyntheticLambda8
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                m178xff33ed6b(view);
            }
        });
        return this.binding.getRoot();
    }

    /* JADX INFO: renamed from: lambda$onCreateView$0$com-example-feedback-Waiting-Form4WaitingFragment, reason: not valid java name */
    /* synthetic */ void m178xff33ed6b(View view) {
        ClearOption();
        this.position++;
        LoadTextQuestion();
        checkNext();
    }

    private void checkNext() {
        if (this.position == this.AllQuestion) {
            getActivity().getSupportFragmentManager().beginTransaction().replace(R.id.wrapper, new ResultFragment()).commit();
            this.list.clear();
            this.position = 0;
        }
    }

    private void LoadTextQuestion() {
        this.list.add(new Form3Model("Считаете ли Вы важным повышение квалификации преподавателей для качественного образования?", "Да", "Нет"));
        this.list.add(new Form3Model("Предпочитаете ли Вы онлайн-формат обучения для повышения квалификации?", "Да", "Нет"));
        this.list.add(new Form3Model("Считаете ли Вы необходимым наличие сертификата у преподавателей?", "Да", "Нет"));
        this.list.add(new Form3Model("Полезны ли, по Вашему мнению, неформальные образовательные платформы для повышения квалификации?", "Да", "Нет"));
        this.list.add(new Form3Model("Интересуют ли Вас международные образовательные программы и проекты для повышения квалификации?", "Да", "Нет"));
        this.list.add(new Form3Model("Считаете ли Вы, что длительность курса повышения квалификации должна быть не более одного месяца?", "Да", "Нет"));
        this.list.add(new Form3Model("Считаете ли Вы эффективными современные методики и педагогические подходы для повышения профессиональных компетенций преподавателей?", "Да", "Нет"));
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
        this.form3Model = this.list.get(this.position);
        this.binding.questionCon.setText(this.form3Model.getQuestion());
        this.binding.textYes.setText(this.form3Model.getYes());
        this.binding.textNo.setText(this.form3Model.getNo());
        optionCheckUp(this.form3Model);
    }

    private void ClearOption() {
        this.binding.textYes.setBackgroundResource(R.drawable.question_item);
        this.binding.textNo.setBackgroundResource(R.drawable.question_item);
    }

    private void optionCheckUp(final Form3Model form3Model) {
        this.binding.textYes.setOnClickListener(new View.OnClickListener() { // from class: com.example.feedback.Waiting.Form4WaitingFragment$$ExternalSyntheticLambda0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                m179x72333be0(form3Model, view);
            }
        });
        this.binding.textNo.setOnClickListener(new View.OnClickListener() { // from class: com.example.feedback.Waiting.Form4WaitingFragment$$ExternalSyntheticLambda1
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                m180xb5be59a1(form3Model, view);
            }
        });
    }

    /* JADX INFO: renamed from: lambda$optionCheckUp$1$com-example-feedback-Waiting-Form4WaitingFragment, reason: not valid java name */
    /* synthetic */ void m179x72333be0(Form3Model form3Model, View view) {
        saveAnswer(form3Model.getYes());
        this.binding.textYes.setBackgroundResource(R.drawable.gray_item);
    }

    /* JADX INFO: renamed from: lambda$optionCheckUp$2$com-example-feedback-Waiting-Form4WaitingFragment, reason: not valid java name */
    /* synthetic */ void m180xb5be59a1(Form3Model form3Model, View view) {
        saveAnswer(form3Model.getNo());
        this.binding.textNo.setBackgroundResource(R.drawable.gray_item);
    }

    private void saveAnswer(final String str) {
        final String strTrim = this.binding.questionCon.getText().toString().trim();
        final String string = this.sharedPreferences.getString(Constanst.KEY_USER_ID, "");
        final String string2 = this.sharedPreferences.getString(Constanst.KEY_NAME, "");
        if (!strTrim.isEmpty() && !str.isEmpty() && !string.isEmpty() && !string2.isEmpty()) {
            final FirebaseFirestore firebaseFirestore = FirebaseFirestore.getInstance();
            firebaseFirestore.collection(Constanst.KEY_COLLECTION_WAITING_QUIZ_6).whereEqualTo(Constanst.KEY_QUIZER_ID, string).whereEqualTo(Constanst.KEY_QUESTION, strTrim).get().addOnSuccessListener(new OnSuccessListener() { // from class: com.example.feedback.Waiting.Form4WaitingFragment$$ExternalSyntheticLambda6
                @Override // com.google.android.gms.tasks.OnSuccessListener
                public final void onSuccess(Object obj) {
                    m185x1f72ac0d(firebaseFirestore, str, string, string2, strTrim, (QuerySnapshot) obj);
                }
            }).addOnFailureListener(new OnFailureListener() { // from class: com.example.feedback.Waiting.Form4WaitingFragment$$ExternalSyntheticLambda7
                @Override // com.google.android.gms.tasks.OnFailureListener
                public final void onFailure(Exception exc) {
                    m186x62fdc9ce(exc);
                }
            });
        } else {
            showToast("User information not found");
        }
    }

    /* JADX INFO: renamed from: lambda$saveAnswer$7$com-example-feedback-Waiting-Form4WaitingFragment, reason: not valid java name */
    /* synthetic */ void m185x1f72ac0d(FirebaseFirestore firebaseFirestore, String str, String str2, String str3, String str4, QuerySnapshot querySnapshot) {
        if (!querySnapshot.isEmpty()) {
            Iterator<DocumentSnapshot> it = querySnapshot.getDocuments().iterator();
            if (it.hasNext()) {
                firebaseFirestore.collection(Constanst.KEY_COLLECTION_WAITING_QUIZ_6).document(it.next().getId()).update(Constanst.KEY_ANSWER, str, new Object[0]).addOnSuccessListener(new OnSuccessListener() { // from class: com.example.feedback.Waiting.Form4WaitingFragment$$ExternalSyntheticLambda2
                    @Override // com.google.android.gms.tasks.OnSuccessListener
                    public final void onSuccess(Object obj) {
                        m181x11463509((Void) obj);
                    }
                }).addOnFailureListener(new OnFailureListener() { // from class: com.example.feedback.Waiting.Form4WaitingFragment$$ExternalSyntheticLambda3
                    @Override // com.google.android.gms.tasks.OnFailureListener
                    public final void onFailure(Exception exc) {
                        m182x54d152ca(exc);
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
        firebaseFirestore.collection(Constanst.KEY_COLLECTION_WAITING_QUIZ_6).add(map).addOnSuccessListener(new OnSuccessListener() { // from class: com.example.feedback.Waiting.Form4WaitingFragment$$ExternalSyntheticLambda4
            @Override // com.google.android.gms.tasks.OnSuccessListener
            public final void onSuccess(Object obj) {
                m183x985c708b((DocumentReference) obj);
            }
        }).addOnFailureListener(new OnFailureListener() { // from class: com.example.feedback.Waiting.Form4WaitingFragment$$ExternalSyntheticLambda5
            @Override // com.google.android.gms.tasks.OnFailureListener
            public final void onFailure(Exception exc) {
                m184xdbe78e4c(exc);
            }
        });
    }

    /* JADX INFO: renamed from: lambda$saveAnswer$3$com-example-feedback-Waiting-Form4WaitingFragment, reason: not valid java name */
    /* synthetic */ void m181x11463509(Void r1) {
        showToast("Answer updated successfully");
    }

    /* JADX INFO: renamed from: lambda$saveAnswer$4$com-example-feedback-Waiting-Form4WaitingFragment, reason: not valid java name */
    /* synthetic */ void m182x54d152ca(Exception exc) {
        showToast("Failed to update answer: " + exc.getMessage());
    }

    /* JADX INFO: renamed from: lambda$saveAnswer$5$com-example-feedback-Waiting-Form4WaitingFragment, reason: not valid java name */
    /* synthetic */ void m183x985c708b(DocumentReference documentReference) {
        showToast("Answer saved successfully");
    }

    /* JADX INFO: renamed from: lambda$saveAnswer$6$com-example-feedback-Waiting-Form4WaitingFragment, reason: not valid java name */
    /* synthetic */ void m184xdbe78e4c(Exception exc) {
        showToast("Failed to save answer: " + exc.getMessage());
    }

    /* JADX INFO: renamed from: lambda$saveAnswer$8$com-example-feedback-Waiting-Form4WaitingFragment, reason: not valid java name */
    /* synthetic */ void m186x62fdc9ce(Exception exc) {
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
