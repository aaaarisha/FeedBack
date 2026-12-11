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
import com.example.feedback.databinding.FragmentForm4FBBinding;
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
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public class Form4FBFragment extends Fragment {
    int AllQuestion;
    FragmentForm4FBBinding binding;
    Form3Model form3Model;
    String listSize;
    private Context mContext;
    String positionNo;
    private Map<Integer, Form3Model> questionMap;
    private SharedPreferences sharedPreferences;
    private ArrayList<Form3Model> list = new ArrayList<>();
    private int position = 0;

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        this.binding = FragmentForm4FBBinding.inflate(layoutInflater, viewGroup, false);
        this.sharedPreferences = requireActivity().getSharedPreferences("UserData", 0);
        LoadTextQuestion();
        this.binding.nextButton.setOnClickListener(new View.OnClickListener() { // from class: com.example.feedback.FB.Form4FBFragment$$ExternalSyntheticLambda0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                m97lambda$onCreateView$0$comexamplefeedbackFBForm4FBFragment(view);
            }
        });
        return this.binding.getRoot();
    }

    /* JADX INFO: renamed from: lambda$onCreateView$0$com-example-feedback-FB-Form4FBFragment, reason: not valid java name */
    /* synthetic */ void m97lambda$onCreateView$0$comexamplefeedbackFBForm4FBFragment(View view) {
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
        this.list.add(new Form3Model("Была ли программа курса адаптирована под Ваши профессиональные нужды?", "Да", "Нет"));
        this.list.add(new Form3Model("Чувствовали ли Вы, что время, потраченное на курс, было продуктивным?", "Да", "Нет"));
        this.list.add(new Form3Model("Были ли примеры и кейсы на курсе полезными и релевантными Вашей работе?", "Да", "Нет"));
        this.list.add(new Form3Model("Считаете ли вы, что курс улучшил Вашу способность к взаимодействию с коллегами?", "Да", "Нет"));
        this.list.add(new Form3Model("Были ли Ваши ожидания от курса оправданы?", "Да", "Нет"));
        this.list.add(new Form3Model("Чувствовали ли Вы, что преподаватели курса владели глубокими знаниями по теме?", "Да", "Нет"));
        this.list.add(new Form3Model("Помог ли курс Вам в разработке новых учебных материалов для ваших студентов?", "Да", "Нет"));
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
        this.binding.textYes.setOnClickListener(new View.OnClickListener() { // from class: com.example.feedback.FB.Form4FBFragment$$ExternalSyntheticLambda7
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                m98lambda$optionCheckUp$1$comexamplefeedbackFBForm4FBFragment(form3Model, view);
            }
        });
        this.binding.textNo.setOnClickListener(new View.OnClickListener() { // from class: com.example.feedback.FB.Form4FBFragment$$ExternalSyntheticLambda8
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                m99lambda$optionCheckUp$2$comexamplefeedbackFBForm4FBFragment(form3Model, view);
            }
        });
    }

    /* JADX INFO: renamed from: lambda$optionCheckUp$1$com-example-feedback-FB-Form4FBFragment, reason: not valid java name */
    /* synthetic */ void m98lambda$optionCheckUp$1$comexamplefeedbackFBForm4FBFragment(Form3Model form3Model, View view) {
        saveAnswer(form3Model.getYes());
        this.binding.textYes.setBackgroundResource(R.drawable.gray_item);
    }

    /* JADX INFO: renamed from: lambda$optionCheckUp$2$com-example-feedback-FB-Form4FBFragment, reason: not valid java name */
    /* synthetic */ void m99lambda$optionCheckUp$2$comexamplefeedbackFBForm4FBFragment(Form3Model form3Model, View view) {
        saveAnswer(form3Model.getNo());
        this.binding.textNo.setBackgroundResource(R.drawable.gray_item);
    }

    private void saveAnswer(final String str) {
        final String strTrim = this.binding.questionCon.getText().toString().trim();
        final String string = this.sharedPreferences.getString(Constanst.KEY_USER_ID, "");
        final String string2 = this.sharedPreferences.getString(Constanst.KEY_NAME, "");
        if (!strTrim.isEmpty() && !str.isEmpty() && !string.isEmpty() && !string2.isEmpty()) {
            final FirebaseFirestore firebaseFirestore = FirebaseFirestore.getInstance();
            firebaseFirestore.collection(Constanst.KEY_COLLECTION_QUIZ_6).whereEqualTo(Constanst.KEY_QUIZER_ID, string).whereEqualTo(Constanst.KEY_QUESTION, strTrim).get().addOnSuccessListener(new OnSuccessListener() { // from class: com.example.feedback.FB.Form4FBFragment$$ExternalSyntheticLambda1
                @Override // com.google.android.gms.tasks.OnSuccessListener
                public final void onSuccess(Object obj) {
                    m104lambda$saveAnswer$7$comexamplefeedbackFBForm4FBFragment(firebaseFirestore, str, string, string2, strTrim, (QuerySnapshot) obj);
                }
            }).addOnFailureListener(new OnFailureListener() { // from class: com.example.feedback.FB.Form4FBFragment$$ExternalSyntheticLambda2
                @Override // com.google.android.gms.tasks.OnFailureListener
                public final void onFailure(Exception exc) {
                    m105lambda$saveAnswer$8$comexamplefeedbackFBForm4FBFragment(exc);
                }
            });
        } else {
            showToast("User information not found");
        }
    }

    /* JADX INFO: renamed from: lambda$saveAnswer$7$com-example-feedback-FB-Form4FBFragment, reason: not valid java name */
    /* synthetic */ void m104lambda$saveAnswer$7$comexamplefeedbackFBForm4FBFragment(FirebaseFirestore firebaseFirestore, String str, String str2, String str3, String str4, QuerySnapshot querySnapshot) {
        if (!querySnapshot.isEmpty()) {
            Iterator<DocumentSnapshot> it = querySnapshot.getDocuments().iterator();
            if (it.hasNext()) {
                firebaseFirestore.collection(Constanst.KEY_COLLECTION_QUIZ_6).document(it.next().getId()).update(Constanst.KEY_ANSWER, str, new Object[0]).addOnSuccessListener(new OnSuccessListener() { // from class: com.example.feedback.FB.Form4FBFragment$$ExternalSyntheticLambda3
                    @Override // com.google.android.gms.tasks.OnSuccessListener
                    public final void onSuccess(Object obj) {
                        m100lambda$saveAnswer$3$comexamplefeedbackFBForm4FBFragment((Void) obj);
                    }
                }).addOnFailureListener(new OnFailureListener() { // from class: com.example.feedback.FB.Form4FBFragment$$ExternalSyntheticLambda4
                    @Override // com.google.android.gms.tasks.OnFailureListener
                    public final void onFailure(Exception exc) {
                        m101lambda$saveAnswer$4$comexamplefeedbackFBForm4FBFragment(exc);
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
        firebaseFirestore.collection(Constanst.KEY_COLLECTION_QUIZ_6).add(map).addOnSuccessListener(new OnSuccessListener() { // from class: com.example.feedback.FB.Form4FBFragment$$ExternalSyntheticLambda5
            @Override // com.google.android.gms.tasks.OnSuccessListener
            public final void onSuccess(Object obj) {
                m102lambda$saveAnswer$5$comexamplefeedbackFBForm4FBFragment((DocumentReference) obj);
            }
        }).addOnFailureListener(new OnFailureListener() { // from class: com.example.feedback.FB.Form4FBFragment$$ExternalSyntheticLambda6
            @Override // com.google.android.gms.tasks.OnFailureListener
            public final void onFailure(Exception exc) {
                m103lambda$saveAnswer$6$comexamplefeedbackFBForm4FBFragment(exc);
            }
        });
    }

    /* JADX INFO: renamed from: lambda$saveAnswer$3$com-example-feedback-FB-Form4FBFragment, reason: not valid java name */
    /* synthetic */ void m100lambda$saveAnswer$3$comexamplefeedbackFBForm4FBFragment(Void r1) {
        showToast("Answer updated successfully");
    }

    /* JADX INFO: renamed from: lambda$saveAnswer$4$com-example-feedback-FB-Form4FBFragment, reason: not valid java name */
    /* synthetic */ void m101lambda$saveAnswer$4$comexamplefeedbackFBForm4FBFragment(Exception exc) {
        showToast("Failed to update answer: " + exc.getMessage());
    }

    /* JADX INFO: renamed from: lambda$saveAnswer$5$com-example-feedback-FB-Form4FBFragment, reason: not valid java name */
    /* synthetic */ void m102lambda$saveAnswer$5$comexamplefeedbackFBForm4FBFragment(DocumentReference documentReference) {
        showToast("Answer saved successfully");
    }

    /* JADX INFO: renamed from: lambda$saveAnswer$6$com-example-feedback-FB-Form4FBFragment, reason: not valid java name */
    /* synthetic */ void m103lambda$saveAnswer$6$comexamplefeedbackFBForm4FBFragment(Exception exc) {
        showToast("Failed to save answer: " + exc.getMessage());
    }

    /* JADX INFO: renamed from: lambda$saveAnswer$8$com-example-feedback-FB-Form4FBFragment, reason: not valid java name */
    /* synthetic */ void m105lambda$saveAnswer$8$comexamplefeedbackFBForm4FBFragment(Exception exc) {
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
