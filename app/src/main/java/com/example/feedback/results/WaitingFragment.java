package com.example.feedback.results;

import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Toast;
import androidx.fragment.app.Fragment;

import com.example.feedback.R;
import com.example.feedback.activity.MainActivity2;
import com.example.feedback.databinding.FragmentWaitingBinding;
import com.example.feedback.utilities.Constanst;
import com.google.android.gms.tasks.OnFailureListener;
import com.google.android.gms.tasks.OnSuccessListener;
import com.google.firebase.firestore.DocumentReference;
import com.google.firebase.firestore.DocumentSnapshot;
import com.google.firebase.firestore.FirebaseFirestore;
import com.google.firebase.firestore.QuerySnapshot;
import java.util.HashMap;
import java.util.Iterator;

/* JADX INFO: loaded from: classes.dex */
public class WaitingFragment extends Fragment {
    int AllQuestion;
    FragmentWaitingBinding binding;
    private Context mContext;
    int right;
    private SharedPreferences sharedPreferences;

    public WaitingFragment() {
    }

    public WaitingFragment(int i, int i2) {
        this.AllQuestion = i2;
        this.right = i;
    }

    @Override // androidx.fragment.app.Fragment
    public void onAttach(Context context) {
        super.onAttach(context);
        this.mContext = context;
        this.sharedPreferences = requireActivity().getSharedPreferences("UserData", 0);
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        this.binding = FragmentWaitingBinding.inflate(getLayoutInflater());
        String strValueOf = String.valueOf(this.right);
        String strValueOf2 = String.valueOf(this.AllQuestion);
        String strValueOf3 = String.valueOf(this.AllQuestion - this.right);
        this.binding.correct.setText(strValueOf + "Правильно");
        this.binding.wrong.setText(strValueOf3 + "Неправильно");
        this.binding.score.setText("Вы ответили верно на" + strValueOf + " из " + strValueOf2);
        saveAnswer(this.right, this.AllQuestion);
        setListeners();
        return this.binding.getRoot();
    }

    private void saveAnswer(final int i, final int i2) {
        final String string = this.sharedPreferences.getString(Constanst.KEY_USER_ID, "");
        final String string2 = this.sharedPreferences.getString(Constanst.KEY_NAME, "");
        if (!string.isEmpty() && !string2.isEmpty()) {
            final FirebaseFirestore firebaseFirestore = FirebaseFirestore.getInstance();
            firebaseFirestore.collection(Constanst.KEY_COLLECTION_RESULTS_WAITING).whereEqualTo(Constanst.KEY_QUIZER_ID, string).get().addOnSuccessListener(new OnSuccessListener() { // from class: com.example.feedback.results.WaitingFragment$$ExternalSyntheticLambda5
                @Override // com.google.android.gms.tasks.OnSuccessListener
                public final void onSuccess(Object obj) {
                    m211lambda$saveAnswer$4$comexamplefeedbackresultsWaitingFragment(firebaseFirestore, i, i2, string, string2, (QuerySnapshot) obj);
                }
            }).addOnFailureListener(new OnFailureListener() { // from class: com.example.feedback.results.WaitingFragment$$ExternalSyntheticLambda6
                @Override // com.google.android.gms.tasks.OnFailureListener
                public final void onFailure(Exception exc) {
                    m212lambda$saveAnswer$5$comexamplefeedbackresultsWaitingFragment(exc);
                }
            });
        } else {
            showToast("User information not found");
        }
    }

    /* JADX INFO: renamed from: lambda$saveAnswer$4$com-example-feedback-results-WaitingFragment, reason: not valid java name */
    /* synthetic */ void m211lambda$saveAnswer$4$comexamplefeedbackresultsWaitingFragment(FirebaseFirestore firebaseFirestore, int i, int i2, String str, String str2, QuerySnapshot querySnapshot) {
        if (!querySnapshot.isEmpty()) {
            Iterator<DocumentSnapshot> it = querySnapshot.getDocuments().iterator();
            if (it.hasNext()) {
                firebaseFirestore.collection(Constanst.KEY_COLLECTION_RESULTS_WAITING).document(it.next().getId()).update(Constanst.KEY_CORRECT_ANSWER, Integer.valueOf(i), Constanst.KEY_WRONG_ANSWER, Integer.valueOf(i2 - i)).addOnSuccessListener(new OnSuccessListener() { // from class: com.example.feedback.results.WaitingFragment$$ExternalSyntheticLambda1
                    @Override // com.google.android.gms.tasks.OnSuccessListener
                    public final void onSuccess(Object obj) {
                        m207lambda$saveAnswer$0$comexamplefeedbackresultsWaitingFragment((Void) obj);
                    }
                }).addOnFailureListener(new OnFailureListener() { // from class: com.example.feedback.results.WaitingFragment$$ExternalSyntheticLambda2
                    @Override // com.google.android.gms.tasks.OnFailureListener
                    public final void onFailure(Exception exc) {
                        m208lambda$saveAnswer$1$comexamplefeedbackresultsWaitingFragment(exc);
                    }
                });
                return;
            }
            return;
        }
        HashMap map = new HashMap();
        map.put(Constanst.KEY_QUIZER_ID, str);
        map.put(Constanst.KEY_QUIZER_NAME, str2);
        map.put(Constanst.KEY_CORRECT_ANSWER, Integer.valueOf(i));
        map.put(Constanst.KEY_WRONG_ANSWER, Integer.valueOf(i2 - i));
        firebaseFirestore.collection(Constanst.KEY_COLLECTION_RESULTS_WAITING).add(map).addOnSuccessListener(new OnSuccessListener() { // from class: com.example.feedback.results.WaitingFragment$$ExternalSyntheticLambda3
            @Override // com.google.android.gms.tasks.OnSuccessListener
            public final void onSuccess(Object obj) {
                m209lambda$saveAnswer$2$comexamplefeedbackresultsWaitingFragment((DocumentReference) obj);
            }
        }).addOnFailureListener(new OnFailureListener() { // from class: com.example.feedback.results.WaitingFragment$$ExternalSyntheticLambda4
            @Override // com.google.android.gms.tasks.OnFailureListener
            public final void onFailure(Exception exc) {
                m210lambda$saveAnswer$3$comexamplefeedbackresultsWaitingFragment(exc);
            }
        });
    }

    /* JADX INFO: renamed from: lambda$saveAnswer$0$com-example-feedback-results-WaitingFragment, reason: not valid java name */
    /* synthetic */ void m207lambda$saveAnswer$0$comexamplefeedbackresultsWaitingFragment(Void r1) {
        showToast("Results updated successfully");
    }

    /* JADX INFO: renamed from: lambda$saveAnswer$1$com-example-feedback-results-WaitingFragment, reason: not valid java name */
    /* synthetic */ void m208lambda$saveAnswer$1$comexamplefeedbackresultsWaitingFragment(Exception exc) {
        showToast("Failed to update results: " + exc.getMessage());
    }

    /* JADX INFO: renamed from: lambda$saveAnswer$2$com-example-feedback-results-WaitingFragment, reason: not valid java name */
    /* synthetic */ void m209lambda$saveAnswer$2$comexamplefeedbackresultsWaitingFragment(DocumentReference documentReference) {
        showToast("Results saved successfully");
    }

    /* JADX INFO: renamed from: lambda$saveAnswer$3$com-example-feedback-results-WaitingFragment, reason: not valid java name */
    /* synthetic */ void m210lambda$saveAnswer$3$comexamplefeedbackresultsWaitingFragment(Exception exc) {
        showToast("Failed to save results: " + exc.getMessage());
    }

    /* JADX INFO: renamed from: lambda$saveAnswer$5$com-example-feedback-results-WaitingFragment, reason: not valid java name */
    /* synthetic */ void m212lambda$saveAnswer$5$comexamplefeedbackresultsWaitingFragment(Exception exc) {
        showToast("Failed to search for existing documents: " + exc.getMessage());
    }

    private void setListeners() {
        this.binding.imageSignOut.setOnClickListener(new View.OnClickListener() { // from class: com.example.feedback.results.WaitingFragment$$ExternalSyntheticLambda0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                m213xa3b23625(view);
            }
        });
    }

    /* JADX INFO: renamed from: lambda$setListeners$6$com-example-feedback-results-WaitingFragment, reason: not valid java name */
    /* synthetic */ void m213xa3b23625(View view) {
        signOut();
    }

    private void signOut() {
        requireActivity().getSupportFragmentManager()
                .beginTransaction()
                .replace(R.id.wrapper, new com.example.feedback.fragments.HomeFragment())
                .commit();
    }

    private void showToast(String str) {
        Toast.makeText(this.mContext, str, Toast.LENGTH_SHORT).show();
    }
}
