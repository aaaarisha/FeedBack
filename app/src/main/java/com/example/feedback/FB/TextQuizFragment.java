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
import com.example.feedback.databinding.FragmentTextQuizBinding;
import com.example.feedback.modelClass.TextQuizModel;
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
public class TextQuizFragment extends Fragment {
    int AllQuestion;
    FragmentTextQuizBinding binding;
    String listSize;
    private Context mContext;
    String positionNo;
    private SharedPreferences sharedPreferences;
    TextQuizModel textQuizModel;
    private ArrayList<TextQuizModel> list = new ArrayList<>();
    private int position = 2;

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        this.binding = FragmentTextQuizBinding.inflate(layoutInflater, viewGroup, false);
        this.sharedPreferences = requireActivity().getSharedPreferences("UserData", 0);
        LoadTextQuestion();
        this.binding.nextButton.setOnClickListener(new View.OnClickListener() { // from class: com.example.feedback.FB.TextQuizFragment$$ExternalSyntheticLambda0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                m115lambda$onCreateView$0$comexamplefeedbackFBTextQuizFragment(view);
            }
        });
        return this.binding.getRoot();
    }

    /* JADX INFO: renamed from: lambda$onCreateView$0$com-example-feedback-FB-TextQuizFragment, reason: not valid java name */
    /* synthetic */ void m115lambda$onCreateView$0$comexamplefeedbackFBTextQuizFragment(View view) {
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
            getActivity().getSupportFragmentManager().beginTransaction().replace(R.id.wrapper, new ResultFragment()).commit();
            this.list.clear();
            this.position = 0;
        }
    }

    private void LoadTextQuestion() {
        this.list.add(new TextQuizModel("Что конкретно из полученных знаний Вы будете использовать в своей практической работе?"));
        this.list.add(new TextQuizModel("На каких занятиях Вы смогли получить новые современные теоретические и практические знания?"));
        this.list.add(new TextQuizModel("Какие занятия Вас не удовлетворили? Почему? "));
        this.list.add(new TextQuizModel("Дайте, пожалуйста, общую оценку  по содержанию и организации учебных занятий по 10-бальной системе"));
        this.list.add(new TextQuizModel("Ваши замечания и предложения по совершенствованию организации образовательного процесса"));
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
            firebaseFirestore.collection(Constanst.KEY_COLLECTION_QUIZ_3).whereEqualTo(Constanst.KEY_QUIZER_ID, string).whereEqualTo(Constanst.KEY_QUESTION, strTrim).get().addOnSuccessListener(new OnSuccessListener() { // from class: com.example.feedback.FB.TextQuizFragment$$ExternalSyntheticLambda1
                @Override // com.google.android.gms.tasks.OnSuccessListener
                public final void onSuccess(Object obj) {
                    m120lambda$saveAnswer$5$comexamplefeedbackFBTextQuizFragment(firebaseFirestore, strTrim2, string, string2, strTrim, (QuerySnapshot) obj);
                }
            }).addOnFailureListener(new OnFailureListener() { // from class: com.example.feedback.FB.TextQuizFragment$$ExternalSyntheticLambda2
                @Override // com.google.android.gms.tasks.OnFailureListener
                public final void onFailure(Exception exc) {
                    m121lambda$saveAnswer$6$comexamplefeedbackFBTextQuizFragment(exc);
                }
            });
        } else {
            showToast("User information not found");
        }
    }

    /* JADX INFO: renamed from: lambda$saveAnswer$5$com-example-feedback-FB-TextQuizFragment, reason: not valid java name */
    /* synthetic */ void m120lambda$saveAnswer$5$comexamplefeedbackFBTextQuizFragment(FirebaseFirestore firebaseFirestore, String str, String str2, String str3, String str4, QuerySnapshot querySnapshot) {
        if (!querySnapshot.isEmpty()) {
            Iterator<DocumentSnapshot> it = querySnapshot.getDocuments().iterator();
            if (it.hasNext()) {
                firebaseFirestore.collection(Constanst.KEY_COLLECTION_QUIZ_3).document(it.next().getId()).update(Constanst.KEY_ANSWER, str, new Object[0]).addOnSuccessListener(new OnSuccessListener() { // from class: com.example.feedback.FB.TextQuizFragment$$ExternalSyntheticLambda3
                    @Override // com.google.android.gms.tasks.OnSuccessListener
                    public final void onSuccess(Object obj) {
                        m116lambda$saveAnswer$1$comexamplefeedbackFBTextQuizFragment((Void) obj);
                    }
                }).addOnFailureListener(new OnFailureListener() { // from class: com.example.feedback.FB.TextQuizFragment$$ExternalSyntheticLambda4
                    @Override // com.google.android.gms.tasks.OnFailureListener
                    public final void onFailure(Exception exc) {
                        m117lambda$saveAnswer$2$comexamplefeedbackFBTextQuizFragment(exc);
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
        firebaseFirestore.collection(Constanst.KEY_COLLECTION_QUIZ_3).add(map).addOnSuccessListener(new OnSuccessListener() { // from class: com.example.feedback.FB.TextQuizFragment$$ExternalSyntheticLambda5
            @Override // com.google.android.gms.tasks.OnSuccessListener
            public final void onSuccess(Object obj) {
                m118lambda$saveAnswer$3$comexamplefeedbackFBTextQuizFragment((DocumentReference) obj);
            }
        }).addOnFailureListener(new OnFailureListener() { // from class: com.example.feedback.FB.TextQuizFragment$$ExternalSyntheticLambda6
            @Override // com.google.android.gms.tasks.OnFailureListener
            public final void onFailure(Exception exc) {
                m119lambda$saveAnswer$4$comexamplefeedbackFBTextQuizFragment(exc);
            }
        });
    }

    /* JADX INFO: renamed from: lambda$saveAnswer$1$com-example-feedback-FB-TextQuizFragment, reason: not valid java name */
    /* synthetic */ void m116lambda$saveAnswer$1$comexamplefeedbackFBTextQuizFragment(Void r1) {
        showToast("Answer updated successfully");
    }

    /* JADX INFO: renamed from: lambda$saveAnswer$2$com-example-feedback-FB-TextQuizFragment, reason: not valid java name */
    /* synthetic */ void m117lambda$saveAnswer$2$comexamplefeedbackFBTextQuizFragment(Exception exc) {
        showToast("Failed to update answer: " + exc.getMessage());
    }

    /* JADX INFO: renamed from: lambda$saveAnswer$3$com-example-feedback-FB-TextQuizFragment, reason: not valid java name */
    /* synthetic */ void m118lambda$saveAnswer$3$comexamplefeedbackFBTextQuizFragment(DocumentReference documentReference) {
        showToast("Answer saved successfully");
    }

    /* JADX INFO: renamed from: lambda$saveAnswer$4$com-example-feedback-FB-TextQuizFragment, reason: not valid java name */
    /* synthetic */ void m119lambda$saveAnswer$4$comexamplefeedbackFBTextQuizFragment(Exception exc) {
        showToast("Failed to save answer: " + exc.getMessage());
    }

    /* JADX INFO: renamed from: lambda$saveAnswer$6$com-example-feedback-FB-TextQuizFragment, reason: not valid java name */
    /* synthetic */ void m121lambda$saveAnswer$6$comexamplefeedbackFBTextQuizFragment(Exception exc) {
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
