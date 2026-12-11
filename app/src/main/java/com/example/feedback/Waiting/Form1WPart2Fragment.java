package com.example.feedback.Waiting;

import android.content.SharedPreferences;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Toast;
import androidx.fragment.app.Fragment;
import com.example.feedback.R;
import com.example.feedback.databinding.FragmentForm1WPart2Binding;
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
public class Form1WPart2Fragment extends Fragment {
    FragmentForm1WPart2Binding binding;
    FirebaseFirestore database;
    private SharedPreferences sharedPreferences;

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        this.binding = FragmentForm1WPart2Binding.inflate(layoutInflater, viewGroup, false);
        this.database = FirebaseFirestore.getInstance();
        this.sharedPreferences = requireActivity().getSharedPreferences("UserData", 0);
        displayQuestion();
        setListeners();
        return this.binding.getRoot();
    }

    private void displayQuestion() {
        this.binding.questionCon.setText(getString(R.string.questionCon));
    }

    private void setListeners() {
        this.binding.textView10.setOnClickListener(new View.OnClickListener() { // from class: com.example.feedback.Waiting.Form1WPart2Fragment$$ExternalSyntheticLambda2
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                m139x5ca5fe8a(view);
            }
        });
        this.binding.textView8.setOnClickListener(new View.OnClickListener() { // from class: com.example.feedback.Waiting.Form1WPart2Fragment$$ExternalSyntheticLambda3
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                m140x4e4fa4a9(view);
            }
        });
        this.binding.textView9.setOnClickListener(new View.OnClickListener() { // from class: com.example.feedback.Waiting.Form1WPart2Fragment$$ExternalSyntheticLambda4
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                m141x3ff94ac8(view);
            }
        });
        this.binding.nextButton.setOnClickListener(new View.OnClickListener() { // from class: com.example.feedback.Waiting.Form1WPart2Fragment$$ExternalSyntheticLambda5
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                m142x31a2f0e7(view);
            }
        });
    }

    /* JADX INFO: renamed from: lambda$setListeners$0$com-example-feedback-Waiting-Form1WPart2Fragment, reason: not valid java name */
    /* synthetic */ void m139x5ca5fe8a(View view) {
        saveAnswer("1. Очную");
    }

    /* JADX INFO: renamed from: lambda$setListeners$1$com-example-feedback-Waiting-Form1WPart2Fragment, reason: not valid java name */
    /* synthetic */ void m140x4e4fa4a9(View view) {
        saveAnswer("2. Дистанционную (онлайн)");
    }

    /* JADX INFO: renamed from: lambda$setListeners$2$com-example-feedback-Waiting-Form1WPart2Fragment, reason: not valid java name */
    /* synthetic */ void m141x3ff94ac8(View view) {
        saveAnswer("3. Смешанную (очная + онлайн)");
    }

    /* JADX INFO: renamed from: lambda$setListeners$3$com-example-feedback-Waiting-Form1WPart2Fragment, reason: not valid java name */
    /* synthetic */ void m142x31a2f0e7(View view) {
        navigateToNextFragment();
    }

    private void saveAnswer(final String str) {
        final String string = this.sharedPreferences.getString(Constanst.KEY_USER_ID, "");
        final String string2 = this.sharedPreferences.getString(Constanst.KEY_NAME, "");
        if (!string.isEmpty() && !string2.isEmpty()) {
            this.database.collection(Constanst.KEY_COLLECTION_WAITING_QUIZ_2).whereEqualTo(Constanst.KEY_QUIZER_ID, string).get().addOnSuccessListener(new OnSuccessListener() { // from class: com.example.feedback.Waiting.Form1WPart2Fragment$$ExternalSyntheticLambda0
                @Override // com.google.android.gms.tasks.OnSuccessListener
                public final void onSuccess(Object obj) {
                    m137xa2386be4(str, string, string2, (QuerySnapshot) obj);
                }
            }).addOnFailureListener(new OnFailureListener() { // from class: com.example.feedback.Waiting.Form1WPart2Fragment$$ExternalSyntheticLambda1
                @Override // com.google.android.gms.tasks.OnFailureListener
                public final void onFailure(Exception exc) {
                    m138x93e21203(exc);
                }
            });
        } else {
            showToast("User data not found");
        }
    }

    /* JADX INFO: renamed from: lambda$saveAnswer$8$com-example-feedback-Waiting-Form1WPart2Fragment, reason: not valid java name */
    /* synthetic */ void m137xa2386be4(String str, String str2, String str3, QuerySnapshot querySnapshot) {
        if (!querySnapshot.isEmpty()) {
            Iterator<DocumentSnapshot> it = querySnapshot.getDocuments().iterator();
            if (it.hasNext()) {
                this.database.collection(Constanst.KEY_COLLECTION_WAITING_QUIZ_2).document(it.next().getId()).update(Constanst.KEY_ANSWER, str, new Object[0]).addOnSuccessListener(new OnSuccessListener() { // from class: com.example.feedback.Waiting.Form1WPart2Fragment$$ExternalSyntheticLambda6
                    @Override // com.google.android.gms.tasks.OnSuccessListener
                    public final void onSuccess(Object obj) {
                        m133xdb91d368((Void) obj);
                    }
                }).addOnFailureListener(new OnFailureListener() { // from class: com.example.feedback.Waiting.Form1WPart2Fragment$$ExternalSyntheticLambda7
                    @Override // com.google.android.gms.tasks.OnFailureListener
                    public final void onFailure(Exception exc) {
                        m134xcd3b7987(exc);
                    }
                });
                return;
            }
        }
        HashMap map = new HashMap();
        map.put(Constanst.KEY_QUESTION, getString(R.string.questionCon));
        map.put(Constanst.KEY_ANSWER, str);
        map.put(Constanst.KEY_QUIZER_ID, str2);
        map.put(Constanst.KEY_QUIZER_NAME, str3);
        this.database.collection(Constanst.KEY_COLLECTION_WAITING_QUIZ_2).add(map).addOnSuccessListener(new OnSuccessListener() { // from class: com.example.feedback.Waiting.Form1WPart2Fragment$$ExternalSyntheticLambda8
            @Override // com.google.android.gms.tasks.OnSuccessListener
            public final void onSuccess(Object obj) {
                m135xbee51fa6((DocumentReference) obj);
            }
        }).addOnFailureListener(new OnFailureListener() { // from class: com.example.feedback.Waiting.Form1WPart2Fragment$$ExternalSyntheticLambda9
            @Override // com.google.android.gms.tasks.OnFailureListener
            public final void onFailure(Exception exc) {
                m136xb08ec5c5(exc);
            }
        });
    }

    /* JADX INFO: renamed from: lambda$saveAnswer$4$com-example-feedback-Waiting-Form1WPart2Fragment, reason: not valid java name */
    /* synthetic */ void m133xdb91d368(Void r1) {
        showToast("Answer updated successfully");
    }

    /* JADX INFO: renamed from: lambda$saveAnswer$5$com-example-feedback-Waiting-Form1WPart2Fragment, reason: not valid java name */
    /* synthetic */ void m134xcd3b7987(Exception exc) {
        showToast("Failed to update answer: " + exc.getMessage());
    }

    /* JADX INFO: renamed from: lambda$saveAnswer$6$com-example-feedback-Waiting-Form1WPart2Fragment, reason: not valid java name */
    /* synthetic */ void m135xbee51fa6(DocumentReference documentReference) {
        showToast("Answer saved successfully");
    }

    /* JADX INFO: renamed from: lambda$saveAnswer$7$com-example-feedback-Waiting-Form1WPart2Fragment, reason: not valid java name */
    /* synthetic */ void m136xb08ec5c5(Exception exc) {
        showToast("Failed to save answer: " + exc.getMessage());
    }

    /* JADX INFO: renamed from: lambda$saveAnswer$9$com-example-feedback-Waiting-Form1WPart2Fragment, reason: not valid java name */
    /* synthetic */ void m138x93e21203(Exception exc) {
        showToast("Failed to fetch user data: " + exc.getMessage());
    }

    private void navigateToNextFragment() {
        getActivity().getSupportFragmentManager().beginTransaction().replace(R.id.wrapper, new Form1WPart3Fragment()).commit();
    }

    private void showToast(String str) {
        Toast.makeText(getContext(), str, 0).show();
    }
}
