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
import com.example.feedback.databinding.FragmentFBBinding;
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
public class FBFragment extends Fragment {
    int AllQuestion;
    FragmentFBBinding binding;
    private Context mContext;
    int right;
    private SharedPreferences sharedPreferences;

    public FBFragment() {
    }

    public FBFragment(int i, int i2) {
        this.right = i;
        this.AllQuestion = i2;
    }

    @Override // androidx.fragment.app.Fragment
    public void onAttach(Context context) {
        super.onAttach(context);
        this.mContext = context;
        this.sharedPreferences = requireActivity().getSharedPreferences("UserData", 0);
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        this.binding = FragmentFBBinding.inflate(getLayoutInflater());
        String strValueOf = String.valueOf(this.right);
        String strValueOf2 = String.valueOf(this.AllQuestion);
        String strValueOf3 = String.valueOf(this.AllQuestion - this.right);
        this.binding.correct.setText(strValueOf + " Правильно");
        this.binding.wrong.setText(strValueOf3 + " Неправильно");
        this.binding.score.setText("Вы ответили верно на " + strValueOf + " из " + strValueOf2);
        saveAnswer(this.right, this.AllQuestion);
        setListeners();
        return this.binding.getRoot();
    }

    private void saveAnswer(final int i, final int i2) {
        final String string = this.sharedPreferences.getString(Constanst.KEY_USER_ID, "");
        final String string2 = this.sharedPreferences.getString(Constanst.KEY_NAME, "");
        if (!string.isEmpty() && !string2.isEmpty()) {
            final FirebaseFirestore firebaseFirestore = FirebaseFirestore.getInstance();
            firebaseFirestore.collection(Constanst.KEY_COLLECTION_RESULTS).whereEqualTo(Constanst.KEY_QUIZER_ID, string).get().addOnSuccessListener(new OnSuccessListener() { // from class: com.example.feedback.results.FBFragment$$ExternalSyntheticLambda4
                @Override // com.google.android.gms.tasks.OnSuccessListener
                public final void onSuccess(Object obj) {
                    m202lambda$saveAnswer$4$comexamplefeedbackresultsFBFragment(firebaseFirestore, i, i2, string, string2, (QuerySnapshot) obj);
                }
            }).addOnFailureListener(new OnFailureListener() { // from class: com.example.feedback.results.FBFragment$$ExternalSyntheticLambda5
                @Override // com.google.android.gms.tasks.OnFailureListener
                public final void onFailure(Exception exc) {
                    m203lambda$saveAnswer$5$comexamplefeedbackresultsFBFragment(exc);
                }
            });
        } else {
            showToast("User information not found");
        }
    }

    /* JADX INFO: renamed from: lambda$saveAnswer$4$com-example-feedback-results-FBFragment, reason: not valid java name */
    /* synthetic */ void m202lambda$saveAnswer$4$comexamplefeedbackresultsFBFragment(FirebaseFirestore firebaseFirestore, int i, int i2, String str, String str2, QuerySnapshot querySnapshot) {
        if (!querySnapshot.isEmpty()) {
            Iterator<DocumentSnapshot> it = querySnapshot.getDocuments().iterator();
            if (it.hasNext()) {
                firebaseFirestore.collection(Constanst.KEY_COLLECTION_RESULTS).document(it.next().getId()).update(Constanst.KEY_CORRECT_ANSWER, Integer.valueOf(i), Constanst.KEY_WRONG_ANSWER, Integer.valueOf(i2 - i)).addOnSuccessListener(new OnSuccessListener() { // from class: com.example.feedback.results.FBFragment$$ExternalSyntheticLambda0
                    @Override // com.google.android.gms.tasks.OnSuccessListener
                    public final void onSuccess(Object obj) {
                        m198lambda$saveAnswer$0$comexamplefeedbackresultsFBFragment((Void) obj);
                    }
                }).addOnFailureListener(new OnFailureListener() { // from class: com.example.feedback.results.FBFragment$$ExternalSyntheticLambda1
                    @Override // com.google.android.gms.tasks.OnFailureListener
                    public final void onFailure(Exception exc) {
                        m199lambda$saveAnswer$1$comexamplefeedbackresultsFBFragment(exc);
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
        firebaseFirestore.collection(Constanst.KEY_COLLECTION_RESULTS).add(map).addOnSuccessListener(new OnSuccessListener() { // from class: com.example.feedback.results.FBFragment$$ExternalSyntheticLambda2
            @Override // com.google.android.gms.tasks.OnSuccessListener
            public final void onSuccess(Object obj) {
                m200lambda$saveAnswer$2$comexamplefeedbackresultsFBFragment((DocumentReference) obj);
            }
        }).addOnFailureListener(new OnFailureListener() { // from class: com.example.feedback.results.FBFragment$$ExternalSyntheticLambda3
            @Override // com.google.android.gms.tasks.OnFailureListener
            public final void onFailure(Exception exc) {
                m201lambda$saveAnswer$3$comexamplefeedbackresultsFBFragment(exc);
            }
        });
    }

    /* JADX INFO: renamed from: lambda$saveAnswer$0$com-example-feedback-results-FBFragment, reason: not valid java name */
    /* synthetic */ void m198lambda$saveAnswer$0$comexamplefeedbackresultsFBFragment(Void r1) {
        showToast("Results updated successfully");
    }

    /* JADX INFO: renamed from: lambda$saveAnswer$1$com-example-feedback-results-FBFragment, reason: not valid java name */
    /* synthetic */ void m199lambda$saveAnswer$1$comexamplefeedbackresultsFBFragment(Exception exc) {
        showToast("Failed to update results: " + exc.getMessage());
    }

    /* JADX INFO: renamed from: lambda$saveAnswer$2$com-example-feedback-results-FBFragment, reason: not valid java name */
    /* synthetic */ void m200lambda$saveAnswer$2$comexamplefeedbackresultsFBFragment(DocumentReference documentReference) {
        showToast("Results saved successfully");
    }

    /* JADX INFO: renamed from: lambda$saveAnswer$3$com-example-feedback-results-FBFragment, reason: not valid java name */
    /* synthetic */ void m201lambda$saveAnswer$3$comexamplefeedbackresultsFBFragment(Exception exc) {
        showToast("Failed to save results: " + exc.getMessage());
    }

    /* JADX INFO: renamed from: lambda$saveAnswer$5$com-example-feedback-results-FBFragment, reason: not valid java name */
    /* synthetic */ void m203lambda$saveAnswer$5$comexamplefeedbackresultsFBFragment(Exception exc) {
        showToast("Failed to search for existing documents: " + exc.getMessage());
    }

    private void setListeners() {
        this.binding.imageSignOut.setOnClickListener(new View.OnClickListener() { // from class: com.example.feedback.results.FBFragment$$ExternalSyntheticLambda6
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                m204lambda$setListeners$6$comexamplefeedbackresultsFBFragment(view);
            }
        });
    }

    /* JADX INFO: renamed from: lambda$setListeners$6$com-example-feedback-results-FBFragment, reason: not valid java name */
    /* synthetic */ void m204lambda$setListeners$6$comexamplefeedbackresultsFBFragment(View view) {
        signOut();
    }

    private void signOut() {
        requireActivity().getSupportFragmentManager()
                .beginTransaction()
                .replace(R.id.wrapper, new com.example.feedback.fragments.HomeFragment())
                .commit();
    }

    private void showToast(String str) {
        Toast.makeText(this.mContext, str, 0).show();
    }
}
