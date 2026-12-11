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
import com.example.feedback.databinding.FragmentForm1WPart3Binding;
import com.example.feedback.modelClass.TextQuizModel;
import com.example.feedback.results.ResultWaitingFragment;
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
public class Form1WPart3Fragment extends Fragment {
    int AllQuestion;
    FragmentForm1WPart3Binding binding;
    String listSize;
    private Context mContext;
    String positionNo;
    private SharedPreferences sharedPreferences;
    TextQuizModel textQuizModel;
    private ArrayList<TextQuizModel> list = new ArrayList<>();
    private int position = 2;

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        this.binding = FragmentForm1WPart3Binding.inflate(layoutInflater, viewGroup, false);
        this.sharedPreferences = requireActivity().getSharedPreferences("UserData", 0);
        LoadTextQuestion();
        this.binding.nextButton.setOnClickListener(new View.OnClickListener() { // from class: com.example.feedback.Waiting.Form1WPart3Fragment$$ExternalSyntheticLambda0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                m143x75554fa8(view);
            }
        });
        return this.binding.getRoot();
    }

    /* JADX INFO: renamed from: lambda$onCreateView$0$com-example-feedback-Waiting-Form1WPart3Fragment, reason: not valid java name */
    /* synthetic */ void m143x75554fa8(View view) {
        if (isAnswerProvided()) {
            saveAnswer();
            this.binding.editText.setText("");
            this.position++;
            if (!this.list.isEmpty() && this.position < this.list.size()) {
                LoadTextQuestion();
            }
            checkNext();
            return;
        }
        showToast("Please provide an answer");
    }

    private boolean isAnswerProvided() {
        return !this.binding.editText.getText().toString().trim().isEmpty();
    }

    private void checkNext() {
        if (this.position == this.AllQuestion) {
            getActivity().getSupportFragmentManager().beginTransaction().replace(R.id.wrapper, new ResultWaitingFragment()).commit();
            this.list.clear();
            this.position = 0;
        }
    }

    private void LoadTextQuestion() {
        this.list.add(new TextQuizModel("Какие дополнительные материалы или ресурсы Вы хотели бы получить в рамках курса?"));
        this.list.add(new TextQuizModel("Как Вы считаете, каким должен быть идеальный преподаватель курса повышения квалификации? Опишите основные качества и навыки"));
        this.list.add(new TextQuizModel("Какие темы или навыки Вы считаете наиболее важными для изучения на курсе повышения квалификации?"));
        this.list.add(new TextQuizModel("Какие ожидания у Вас относительно организации учебного процесса (например, расписание занятий, формат лекций, доступ к учебным материалам и т.д.)?"));
        this.list.add(new TextQuizModel("Пожалуйста, укажите любые другие комментарии или предложения, которые помогут нам сделать курс более эффективным и полезным для Вас"));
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
        this.textQuizModel = this.list.get(this.position);
        this.binding.questionCon.setText(this.textQuizModel.getQuestion());
    }

    private void saveAnswer() {
        final String strTrim = this.binding.questionCon.getText().toString().trim();
        final String strTrim2 = this.binding.editText.getText().toString().trim();
        final String string = this.sharedPreferences.getString(Constanst.KEY_USER_ID, "");
        final String string2 = this.sharedPreferences.getString(Constanst.KEY_NAME, "");
        if (!strTrim.isEmpty() && !strTrim2.isEmpty() && !string.isEmpty() && !string2.isEmpty()) {
            final FirebaseFirestore firebaseFirestore = FirebaseFirestore.getInstance();
            firebaseFirestore.collection(Constanst.KEY_COLLECTION_WAITING_QUIZ_3).whereEqualTo(Constanst.KEY_QUIZER_ID, string).whereEqualTo(Constanst.KEY_QUESTION, strTrim).get().addOnSuccessListener(new OnSuccessListener() { // from class: com.example.feedback.Waiting.Form1WPart3Fragment$$ExternalSyntheticLambda5
                @Override // com.google.android.gms.tasks.OnSuccessListener
                public final void onSuccess(Object obj) {
                    m148x617fe888(firebaseFirestore, strTrim2, string, string2, strTrim, (QuerySnapshot) obj);
                }
            }).addOnFailureListener(new OnFailureListener() { // from class: com.example.feedback.Waiting.Form1WPart3Fragment$$ExternalSyntheticLambda6
                @Override // com.google.android.gms.tasks.OnFailureListener
                public final void onFailure(Exception exc) {
                    m149x53298ea7(exc);
                }
            });
        } else {
            showToast("User information not found");
        }
    }

    /* JADX INFO: renamed from: lambda$saveAnswer$5$com-example-feedback-Waiting-Form1WPart3Fragment, reason: not valid java name */
    /* synthetic */ void m148x617fe888(FirebaseFirestore firebaseFirestore, String str, String str2, String str3, String str4, QuerySnapshot querySnapshot) {
        if (!querySnapshot.isEmpty()) {
            Iterator<DocumentSnapshot> it = querySnapshot.getDocuments().iterator();
            if (it.hasNext()) {
                firebaseFirestore.collection(Constanst.KEY_COLLECTION_WAITING_QUIZ_3).document(it.next().getId()).update(Constanst.KEY_ANSWER, str, new Object[0]).addOnSuccessListener(new OnSuccessListener() { // from class: com.example.feedback.Waiting.Form1WPart3Fragment$$ExternalSyntheticLambda1
                    @Override // com.google.android.gms.tasks.OnSuccessListener
                    public final void onSuccess(Object obj) {
                        m144x9ad9500c((Void) obj);
                    }
                }).addOnFailureListener(new OnFailureListener() { // from class: com.example.feedback.Waiting.Form1WPart3Fragment$$ExternalSyntheticLambda2
                    @Override // com.google.android.gms.tasks.OnFailureListener
                    public final void onFailure(Exception exc) {
                        m145x8c82f62b(exc);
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
        firebaseFirestore.collection(Constanst.KEY_COLLECTION_WAITING_QUIZ_3).add(map).addOnSuccessListener(new OnSuccessListener() { // from class: com.example.feedback.Waiting.Form1WPart3Fragment$$ExternalSyntheticLambda3
            @Override // com.google.android.gms.tasks.OnSuccessListener
            public final void onSuccess(Object obj) {
                m146x7e2c9c4a((DocumentReference) obj);
            }
        }).addOnFailureListener(new OnFailureListener() { // from class: com.example.feedback.Waiting.Form1WPart3Fragment$$ExternalSyntheticLambda4
            @Override // com.google.android.gms.tasks.OnFailureListener
            public final void onFailure(Exception exc) {
                m147x6fd64269(exc);
            }
        });
    }

    /* JADX INFO: renamed from: lambda$saveAnswer$1$com-example-feedback-Waiting-Form1WPart3Fragment, reason: not valid java name */
    /* synthetic */ void m144x9ad9500c(Void r1) {
        showToast("Answer updated successfully");
    }

    /* JADX INFO: renamed from: lambda$saveAnswer$2$com-example-feedback-Waiting-Form1WPart3Fragment, reason: not valid java name */
    /* synthetic */ void m145x8c82f62b(Exception exc) {
        showToast("Failed to update answer: " + exc.getMessage());
    }

    /* JADX INFO: renamed from: lambda$saveAnswer$3$com-example-feedback-Waiting-Form1WPart3Fragment, reason: not valid java name */
    /* synthetic */ void m146x7e2c9c4a(DocumentReference documentReference) {
        showToast("Answer saved successfully");
    }

    /* JADX INFO: renamed from: lambda$saveAnswer$4$com-example-feedback-Waiting-Form1WPart3Fragment, reason: not valid java name */
    /* synthetic */ void m147x6fd64269(Exception exc) {
        showToast("Failed to save answer: " + exc.getMessage());
    }

    /* JADX INFO: renamed from: lambda$saveAnswer$6$com-example-feedback-Waiting-Form1WPart3Fragment, reason: not valid java name */
    /* synthetic */ void m149x53298ea7(Exception exc) {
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
