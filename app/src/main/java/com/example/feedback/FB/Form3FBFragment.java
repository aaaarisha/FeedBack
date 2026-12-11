package com.example.feedback.FB;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.content.Context;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.DecelerateInterpolator;
import android.widget.ImageView;
import android.widget.Toast;
import androidx.constraintlayout.motion.widget.Key;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.fragment.app.Fragment;
import com.example.feedback.R;
import com.example.feedback.classes.WheelTextView;
import com.example.feedback.databinding.FragmentForm3FBBinding;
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
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public class Form3FBFragment extends Fragment {
    FragmentForm3FBBinding binding;
    private boolean hasAnswered = true;
    private ImageView imageView;
    private Context mContext;
    private Map<Integer, Form3Model> questionMap;
    private List<Integer> remainingNumbers;
    private SharedPreferences sharedPreferences;
    private WheelTextView wheelTextView;

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        FragmentForm3FBBinding fragmentForm3FBBindingInflate = FragmentForm3FBBinding.inflate(layoutInflater, viewGroup, false);
        this.binding = fragmentForm3FBBindingInflate;
        this.imageView = fragmentForm3FBBindingInflate.imageView2;
        this.wheelTextView = new WheelTextView(getContext());
        this.wheelTextView.setLayoutParams(new ConstraintLayout.LayoutParams(0, 0));
        this.binding.constraintLayout3.addView(this.wheelTextView);
        this.wheelTextView = this.binding.wheelTextView;
        this.remainingNumbers = new ArrayList();
        for (int i = 1; i <= 12; i++) {
            this.remainingNumbers.add(Integer.valueOf(i));
        }
        initQuestions();
        this.wheelTextView.setOnClickListener(new View.OnClickListener() { // from class: com.example.feedback.FB.Form3FBFragment$$ExternalSyntheticLambda0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                m87lambda$onCreateView$0$comexamplefeedbackFBForm3FBFragment(view);
            }
        });
        this.sharedPreferences = requireActivity().getSharedPreferences("UserData", 0);
        return this.binding.getRoot();
    }

    /* JADX INFO: renamed from: lambda$onCreateView$0$com-example-feedback-FB-Form3FBFragment, reason: not valid java name */
    /* synthetic */ void m87lambda$onCreateView$0$comexamplefeedbackFBForm3FBFragment(View view) {
        startAnimations();
    }

    private void initQuestions() {
        HashMap map = new HashMap();
        this.questionMap = map;
        map.put(1, new Form3Model("Были ли Вы довольны качеством представленного материала?", "Да", "Нет"));
        this.questionMap.put(2, new Form3Model("Ощутили ли Вы, что курс был хорошо структурирован?", "Да", "Нет"));
        this.questionMap.put(3, new Form3Model("Считаете ли Вы, что время, выделенное на курс, было использовано эффективно?", "Да", "Нет"));
        this.questionMap.put(4, new Form3Model("Была ли информация, представленная на курсе, актуальной для Вашей профессиональной деятельности?", "Да", "Нет"));
        this.questionMap.put(5, new Form3Model("Помог ли курс вам улучшить Ваши профессиональные навыки?", "Да", "Нет"));
        this.questionMap.put(6, new Form3Model("Были ли задания на курсе достаточно сложными для Вас?", "Да", "Нет"));
        this.questionMap.put(7, new Form3Model("Считаете ли вы, что обучение прошло в комфортной для Вас среде?", "Да", "Нет"));
        this.questionMap.put(8, new Form3Model("Было ли взаимодействие с другими участниками курса полезным для Вас?", "Да", "Нет"));
        this.questionMap.put(9, new Form3Model("Рекомендуете ли Вы этот курс своим коллегам?", "Да", "Нет"));
        this.questionMap.put(10, new Form3Model("Были ли материалы курса легко доступными для понимания и использования?", "Да", "Нет"));
        this.questionMap.put(11, new Form3Model("Ощутили ли Вы, что получили достаточно обратной связи от преподавателя?", "Да", "Нет"));
        this.questionMap.put(12, new Form3Model("Считаете ли Вы, что курс оправдал ваши ожидания?", "Да", "Нет"));
    }

    private void startAnimations() {
        if (!this.hasAnswered) {
            showToast("Please answer the current question before proceeding.");
            return;
        }
        if (this.remainingNumbers.isEmpty()) {
            showToast("All numbers have been used.");
            this.binding.nextButton.setOnClickListener(new View.OnClickListener() { // from class: com.example.feedback.FB.Form3FBFragment$$ExternalSyntheticLambda1
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    m96lambda$startAnimations$1$comexamplefeedbackFBForm3FBFragment(view);
                }
            });
            return;
        }
        ClearOption();
        Collections.shuffle(this.remainingNumbers);
        final int iIntValue = this.remainingNumbers.remove(0).intValue();
        float f = ((iIntValue - 1) * 30.0f) + 1800.0f;
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(this.imageView, Key.ROTATION, 0.0f, f);
        objectAnimatorOfFloat.setDuration(4000L);
        objectAnimatorOfFloat.setInterpolator(new DecelerateInterpolator());
        ObjectAnimator objectAnimatorOfFloat2 = ObjectAnimator.ofFloat(this.wheelTextView, Key.ROTATION, 0.0f, f);
        objectAnimatorOfFloat2.setDuration(4000L);
        objectAnimatorOfFloat2.setInterpolator(new DecelerateInterpolator());
        AnimatorSet animatorSet = new AnimatorSet();
        animatorSet.playTogether(objectAnimatorOfFloat, objectAnimatorOfFloat2);
        animatorSet.start();
        animatorSet.addListener(new AnimatorListenerAdapter() { // from class: com.example.feedback.FB.Form3FBFragment.1
            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public void onAnimationEnd(Animator animator) {
                Form3FBFragment.this.displayQuestion(iIntValue);
            }
        });
        this.hasAnswered = false;
    }

    /* JADX INFO: renamed from: lambda$startAnimations$1$com-example-feedback-FB-Form3FBFragment, reason: not valid java name */
    /* synthetic */ void m96lambda$startAnimations$1$comexamplefeedbackFBForm3FBFragment(View view) {
        getActivity().getSupportFragmentManager().beginTransaction().replace(R.id.wrapper, new ResultFragment()).commit();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void displayQuestion(int i) {
        Form3Model form3Model = this.questionMap.get(Integer.valueOf(i));
        if (form3Model != null) {
            this.binding.questionCon.setText(form3Model.getQuestion());
            this.binding.textYes.setText(form3Model.getYes());
            this.binding.textNo.setText(form3Model.getNo());
            optionCheckUp(form3Model);
        }
    }

    private void ClearOption() {
        this.binding.textYes.setBackgroundResource(R.drawable.question_item);
        this.binding.textNo.setBackgroundResource(R.drawable.question_item);
    }

    private void optionCheckUp(final Form3Model form3Model) {
        this.binding.textYes.setOnClickListener(new View.OnClickListener() { // from class: com.example.feedback.FB.Form3FBFragment$$ExternalSyntheticLambda8
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                m88lambda$optionCheckUp$2$comexamplefeedbackFBForm3FBFragment(form3Model, view);
            }
        });
        this.binding.textNo.setOnClickListener(new View.OnClickListener() { // from class: com.example.feedback.FB.Form3FBFragment$$ExternalSyntheticLambda9
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                m89lambda$optionCheckUp$3$comexamplefeedbackFBForm3FBFragment(form3Model, view);
            }
        });
    }

    /* JADX INFO: renamed from: lambda$optionCheckUp$2$com-example-feedback-FB-Form3FBFragment, reason: not valid java name */
    /* synthetic */ void m88lambda$optionCheckUp$2$comexamplefeedbackFBForm3FBFragment(Form3Model form3Model, View view) {
        saveAnswer(form3Model.getYes());
        this.binding.textYes.setBackgroundResource(R.drawable.gray_item);
        this.hasAnswered = true;
    }

    /* JADX INFO: renamed from: lambda$optionCheckUp$3$com-example-feedback-FB-Form3FBFragment, reason: not valid java name */
    /* synthetic */ void m89lambda$optionCheckUp$3$comexamplefeedbackFBForm3FBFragment(Form3Model form3Model, View view) {
        saveAnswer(form3Model.getNo());
        this.binding.textNo.setBackgroundResource(R.drawable.gray_item);
        this.hasAnswered = true;
    }

    private void saveAnswer(final String str) {
        final String strTrim = this.binding.questionCon.getText().toString().trim();
        final String string = this.sharedPreferences.getString(Constanst.KEY_USER_ID, "");
        final String string2 = this.sharedPreferences.getString(Constanst.KEY_NAME, "");
        if (!strTrim.isEmpty() && !str.isEmpty() && !string.isEmpty() && !string2.isEmpty()) {
            final FirebaseFirestore firebaseFirestore = FirebaseFirestore.getInstance();
            firebaseFirestore.collection(Constanst.KEY_COLLECTION_QUIZ_5).whereEqualTo(Constanst.KEY_QUIZER_ID, string).whereEqualTo(Constanst.KEY_QUESTION, strTrim).get().addOnSuccessListener(new OnSuccessListener() { // from class: com.example.feedback.FB.Form3FBFragment$$ExternalSyntheticLambda6
                @Override // com.google.android.gms.tasks.OnSuccessListener
                public final void onSuccess(Object obj) {
                    m94lambda$saveAnswer$8$comexamplefeedbackFBForm3FBFragment(firebaseFirestore, str, string, string2, strTrim, (QuerySnapshot) obj);
                }
            }).addOnFailureListener(new OnFailureListener() { // from class: com.example.feedback.FB.Form3FBFragment$$ExternalSyntheticLambda7
                @Override // com.google.android.gms.tasks.OnFailureListener
                public final void onFailure(Exception exc) {
                    m95lambda$saveAnswer$9$comexamplefeedbackFBForm3FBFragment(exc);
                }
            });
        } else {
            showToast("User information not found");
        }
    }

    /* JADX INFO: renamed from: lambda$saveAnswer$8$com-example-feedback-FB-Form3FBFragment, reason: not valid java name */
    /* synthetic */ void m94lambda$saveAnswer$8$comexamplefeedbackFBForm3FBFragment(FirebaseFirestore firebaseFirestore, String str, String str2, String str3, String str4, QuerySnapshot querySnapshot) {
        if (!querySnapshot.isEmpty()) {
            Iterator<DocumentSnapshot> it = querySnapshot.getDocuments().iterator();
            if (it.hasNext()) {
                firebaseFirestore.collection(Constanst.KEY_COLLECTION_QUIZ_5).document(it.next().getId()).update(Constanst.KEY_ANSWER, str, new Object[0]).addOnSuccessListener(new OnSuccessListener() { // from class: com.example.feedback.FB.Form3FBFragment$$ExternalSyntheticLambda2
                    @Override // com.google.android.gms.tasks.OnSuccessListener
                    public final void onSuccess(Object obj) {
                        m90lambda$saveAnswer$4$comexamplefeedbackFBForm3FBFragment((Void) obj);
                    }
                }).addOnFailureListener(new OnFailureListener() { // from class: com.example.feedback.FB.Form3FBFragment$$ExternalSyntheticLambda3
                    @Override // com.google.android.gms.tasks.OnFailureListener
                    public final void onFailure(Exception exc) {
                        m91lambda$saveAnswer$5$comexamplefeedbackFBForm3FBFragment(exc);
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
        firebaseFirestore.collection(Constanst.KEY_COLLECTION_QUIZ_5).add(map).addOnSuccessListener(new OnSuccessListener() { // from class: com.example.feedback.FB.Form3FBFragment$$ExternalSyntheticLambda4
            @Override // com.google.android.gms.tasks.OnSuccessListener
            public final void onSuccess(Object obj) {
                m92lambda$saveAnswer$6$comexamplefeedbackFBForm3FBFragment((DocumentReference) obj);
            }
        }).addOnFailureListener(new OnFailureListener() { // from class: com.example.feedback.FB.Form3FBFragment$$ExternalSyntheticLambda5
            @Override // com.google.android.gms.tasks.OnFailureListener
            public final void onFailure(Exception exc) {
                m93lambda$saveAnswer$7$comexamplefeedbackFBForm3FBFragment(exc);
            }
        });
    }

    /* JADX INFO: renamed from: lambda$saveAnswer$4$com-example-feedback-FB-Form3FBFragment, reason: not valid java name */
    /* synthetic */ void m90lambda$saveAnswer$4$comexamplefeedbackFBForm3FBFragment(Void r1) {
        showToast("Answer updated successfully");
        this.hasAnswered = true;
    }

    /* JADX INFO: renamed from: lambda$saveAnswer$5$com-example-feedback-FB-Form3FBFragment, reason: not valid java name */
    /* synthetic */ void m91lambda$saveAnswer$5$comexamplefeedbackFBForm3FBFragment(Exception exc) {
        showToast("Failed to update answer: " + exc.getMessage());
    }

    /* JADX INFO: renamed from: lambda$saveAnswer$6$com-example-feedback-FB-Form3FBFragment, reason: not valid java name */
    /* synthetic */ void m92lambda$saveAnswer$6$comexamplefeedbackFBForm3FBFragment(DocumentReference documentReference) {
        showToast("Answer saved successfully");
        this.hasAnswered = true;
    }

    /* JADX INFO: renamed from: lambda$saveAnswer$7$com-example-feedback-FB-Form3FBFragment, reason: not valid java name */
    /* synthetic */ void m93lambda$saveAnswer$7$comexamplefeedbackFBForm3FBFragment(Exception exc) {
        showToast("Failed to save answer: " + exc.getMessage());
    }

    /* JADX INFO: renamed from: lambda$saveAnswer$9$com-example-feedback-FB-Form3FBFragment, reason: not valid java name */
    /* synthetic */ void m95lambda$saveAnswer$9$comexamplefeedbackFBForm3FBFragment(Exception exc) {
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
