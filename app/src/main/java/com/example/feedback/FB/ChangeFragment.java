package com.example.feedback.FB;

import android.content.SharedPreferences;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Toast;
import androidx.fragment.app.Fragment;
import com.example.feedback.R;
import com.example.feedback.databinding.FragmentChangeBinding;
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
public class ChangeFragment extends Fragment {
    FragmentChangeBinding binding;
    FirebaseFirestore database;
    private SharedPreferences sharedPreferences;

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        this.binding = FragmentChangeBinding.inflate(layoutInflater, viewGroup, false);
        this.database = FirebaseFirestore.getInstance();
        this.sharedPreferences = requireActivity().getSharedPreferences("UserData", 0);
        displayQuestion();
        setListeners();
        return this.binding.getRoot();
    }

    private void displayQuestion() {
        this.binding.questionCon.setText(getString(R.string.question_con));
    }

    private void setListeners() {
        this.binding.textView10.setOnClickListener(new View.OnClickListener() { // from class: com.example.feedback.FB.ChangeFragment$$ExternalSyntheticLambda6
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                m83lambda$setListeners$0$comexamplefeedbackFBChangeFragment(view);
            }
        });
        this.binding.textView8.setOnClickListener(new View.OnClickListener() { // from class: com.example.feedback.FB.ChangeFragment$$ExternalSyntheticLambda7
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                m84lambda$setListeners$1$comexamplefeedbackFBChangeFragment(view);
            }
        });
        this.binding.textView9.setOnClickListener(new View.OnClickListener() { // from class: com.example.feedback.FB.ChangeFragment$$ExternalSyntheticLambda8
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                m85lambda$setListeners$2$comexamplefeedbackFBChangeFragment(view);
            }
        });
        this.binding.nextButton.setOnClickListener(new View.OnClickListener() { // from class: com.example.feedback.FB.ChangeFragment$$ExternalSyntheticLambda9
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                m86lambda$setListeners$3$comexamplefeedbackFBChangeFragment(view);
            }
        });
    }

    /* JADX INFO: renamed from: lambda$setListeners$0$com-example-feedback-FB-ChangeFragment, reason: not valid java name */
    /* synthetic */ void m83lambda$setListeners$0$comexamplefeedbackFBChangeFragment(View view) {
        saveAnswer("1. Максимально");
    }

    /* JADX INFO: renamed from: lambda$setListeners$1$com-example-feedback-FB-ChangeFragment, reason: not valid java name */
    /* synthetic */ void m84lambda$setListeners$1$comexamplefeedbackFBChangeFragment(View view) {
        saveAnswer("2. Частично");
    }

    /* JADX INFO: renamed from: lambda$setListeners$2$com-example-feedback-FB-ChangeFragment, reason: not valid java name */
    /* synthetic */ void m85lambda$setListeners$2$comexamplefeedbackFBChangeFragment(View view) {
        saveAnswer("3. Не буду использовать");
    }

    /* JADX INFO: renamed from: lambda$setListeners$3$com-example-feedback-FB-ChangeFragment, reason: not valid java name */
    /* synthetic */ void m86lambda$setListeners$3$comexamplefeedbackFBChangeFragment(View view) {
        navigateToNextFragment();
    }

    private void saveAnswer(final String str) {
        final String string = this.sharedPreferences.getString(Constanst.KEY_USER_ID, "");
        final String string2 = this.sharedPreferences.getString(Constanst.KEY_NAME, "");
        if (!string.isEmpty() && !string2.isEmpty()) {
            this.database.collection(Constanst.KEY_COLLECTION_QUIZ_2).whereEqualTo(Constanst.KEY_QUIZER_ID, string).get().addOnSuccessListener(new OnSuccessListener() { // from class: com.example.feedback.FB.ChangeFragment$$ExternalSyntheticLambda4
                @Override // com.google.android.gms.tasks.OnSuccessListener
                public final void onSuccess(Object obj) {
                    m81lambda$saveAnswer$8$comexamplefeedbackFBChangeFragment(str, string, string2, (QuerySnapshot) obj);
                }
            }).addOnFailureListener(new OnFailureListener() { // from class: com.example.feedback.FB.ChangeFragment$$ExternalSyntheticLambda5
                @Override // com.google.android.gms.tasks.OnFailureListener
                public final void onFailure(Exception exc) {
                    m82lambda$saveAnswer$9$comexamplefeedbackFBChangeFragment(exc);
                }
            });
        } else {
            showToast("User data not found");
        }
    }

    /* JADX INFO: renamed from: lambda$saveAnswer$8$com-example-feedback-FB-ChangeFragment, reason: not valid java name */
    /* synthetic */ void m81lambda$saveAnswer$8$comexamplefeedbackFBChangeFragment(String str, String str2, String str3, QuerySnapshot querySnapshot) {
        if (!querySnapshot.isEmpty()) {
            Iterator<DocumentSnapshot> it = querySnapshot.getDocuments().iterator();
            if (it.hasNext()) {
                this.database.collection(Constanst.KEY_COLLECTION_QUIZ_2).document(it.next().getId()).update(Constanst.KEY_ANSWER, str, new Object[0]).addOnSuccessListener(new OnSuccessListener() { // from class: com.example.feedback.FB.ChangeFragment$$ExternalSyntheticLambda0
                    @Override // com.google.android.gms.tasks.OnSuccessListener
                    public final void onSuccess(Object obj) {
                        m77lambda$saveAnswer$4$comexamplefeedbackFBChangeFragment((Void) obj);
                    }
                }).addOnFailureListener(new OnFailureListener() { // from class: com.example.feedback.FB.ChangeFragment$$ExternalSyntheticLambda1
                    @Override // com.google.android.gms.tasks.OnFailureListener
                    public final void onFailure(Exception exc) {
                        m78lambda$saveAnswer$5$comexamplefeedbackFBChangeFragment(exc);
                    }
                });
                return;
            }
        }
        HashMap map = new HashMap();
        map.put(Constanst.KEY_QUESTION, getString(R.string.question_con));
        map.put(Constanst.KEY_ANSWER, str);
        map.put(Constanst.KEY_QUIZER_ID, str2);
        map.put(Constanst.KEY_QUIZER_NAME, str3);
        this.database.collection(Constanst.KEY_COLLECTION_QUIZ_2).add(map).addOnSuccessListener(new OnSuccessListener() { // from class: com.example.feedback.FB.ChangeFragment$$ExternalSyntheticLambda2
            @Override // com.google.android.gms.tasks.OnSuccessListener
            public final void onSuccess(Object obj) {
                m79lambda$saveAnswer$6$comexamplefeedbackFBChangeFragment((DocumentReference) obj);
            }
        }).addOnFailureListener(new OnFailureListener() { // from class: com.example.feedback.FB.ChangeFragment$$ExternalSyntheticLambda3
            @Override // com.google.android.gms.tasks.OnFailureListener
            public final void onFailure(Exception exc) {
                m80lambda$saveAnswer$7$comexamplefeedbackFBChangeFragment(exc);
            }
        });
    }

    /* JADX INFO: renamed from: lambda$saveAnswer$4$com-example-feedback-FB-ChangeFragment, reason: not valid java name */
    /* synthetic */ void m77lambda$saveAnswer$4$comexamplefeedbackFBChangeFragment(Void r1) {
        showToast("Answer updated successfully");
    }

    /* JADX INFO: renamed from: lambda$saveAnswer$5$com-example-feedback-FB-ChangeFragment, reason: not valid java name */
    /* synthetic */ void m78lambda$saveAnswer$5$comexamplefeedbackFBChangeFragment(Exception exc) {
        showToast("Failed to update answer: " + exc.getMessage());
    }

    /* JADX INFO: renamed from: lambda$saveAnswer$6$com-example-feedback-FB-ChangeFragment, reason: not valid java name */
    /* synthetic */ void m79lambda$saveAnswer$6$comexamplefeedbackFBChangeFragment(DocumentReference documentReference) {
        showToast("Answer saved successfully");
    }

    /* JADX INFO: renamed from: lambda$saveAnswer$7$com-example-feedback-FB-ChangeFragment, reason: not valid java name */
    /* synthetic */ void m80lambda$saveAnswer$7$comexamplefeedbackFBChangeFragment(Exception exc) {
        showToast("Failed to save answer: " + exc.getMessage());
    }

    /* JADX INFO: renamed from: lambda$saveAnswer$9$com-example-feedback-FB-ChangeFragment, reason: not valid java name */
    /* synthetic */ void m82lambda$saveAnswer$9$comexamplefeedbackFBChangeFragment(Exception exc) {
        showToast("Failed to fetch user data: " + exc.getMessage());
    }

    private void navigateToNextFragment() {
        getActivity().getSupportFragmentManager().beginTransaction().replace(R.id.wrapper, new TextQuizFragment()).commit();
    }

    private void showToast(String str) {
        Toast.makeText(getContext(), str, 0).show();
    }
}
