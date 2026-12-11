package com.example.feedback.Waiting;

import android.content.SharedPreferences;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.Spinner;
import android.widget.SpinnerAdapter;
import android.widget.TextView;
import android.widget.Toast;
import androidx.fragment.app.Fragment;
import com.example.feedback.R;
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
public class Form1WaitingFragment extends Fragment {
    private final Integer[] numbers = {1, 2, 3, 4, 5, 6, 7, 8, 9, 10};
    private SharedPreferences sharedPreferences;

    private boolean answersSuccessfullySavedInDatabase() {
        return true;
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        View viewInflate = layoutInflater.inflate(R.layout.fragment_form1_waiting, viewGroup, false);
        this.sharedPreferences = requireActivity().getSharedPreferences("UserData", 0);
        Spinner[] spinnerArr = {(Spinner) viewInflate.findViewById(R.id.spinner1), (Spinner) viewInflate.findViewById(R.id.spinner2), (Spinner) viewInflate.findViewById(R.id.spinner3), (Spinner) viewInflate.findViewById(R.id.spinner4), (Spinner) viewInflate.findViewById(R.id.spinner5), (Spinner) viewInflate.findViewById(R.id.spinner6)};
        TextView[] textViewArr = {(TextView) viewInflate.findViewById(R.id.q1), (TextView) viewInflate.findViewById(R.id.q2), (TextView) viewInflate.findViewById(R.id.q3), (TextView) viewInflate.findViewById(R.id.q4), (TextView) viewInflate.findViewById(R.id.q5), (TextView) viewInflate.findViewById(R.id.q6)};
        ArrayAdapter arrayAdapter = new ArrayAdapter(requireContext(), android.R.layout.simple_spinner_item, this.numbers);
        arrayAdapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
        for (int i = 0; i < 6; i++) {
            Spinner spinner = spinnerArr[i];
            final TextView textView = textViewArr[i];
            spinner.setAdapter((SpinnerAdapter) arrayAdapter);
            spinner.setOnItemSelectedListener(new AdapterView.OnItemSelectedListener() { // from class: com.example.feedback.Waiting.Form1WaitingFragment.1
                @Override // android.widget.AdapterView.OnItemSelectedListener
                public void onNothingSelected(AdapterView<?> adapterView) {
                }

                @Override // android.widget.AdapterView.OnItemSelectedListener
                public void onItemSelected(AdapterView<?> adapterView, View view, int i2, long j) {
                    Form1WaitingFragment.this.saveUserAnswer(textView.getText().toString(), adapterView.getItemAtPosition(i2).toString());
                }
            });
        }
        viewInflate.findViewById(R.id.nextButton).setOnClickListener(new View.OnClickListener() { // from class: com.example.feedback.Waiting.Form1WaitingFragment$$ExternalSyntheticLambda6
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                m150x5a7e53ce(view);
            }
        });
        return viewInflate;
    }

    /* JADX INFO: renamed from: lambda$onCreateView$0$com-example-feedback-Waiting-Form1WaitingFragment, reason: not valid java name */
    /* synthetic */ void m150x5a7e53ce(View view) {
        if (answersSuccessfullySavedInDatabase()) {
            getActivity().getSupportFragmentManager().beginTransaction().replace(R.id.wrapper, new Form1WPart2Fragment()).commit();
        } else {
            showToast("Failed to save answers in the database");
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void saveUserAnswer(final String str, final String str2) {
        final String string = this.sharedPreferences.getString(Constanst.KEY_USER_ID, "");
        final String string2 = this.sharedPreferences.getString(Constanst.KEY_NAME, "");
        if (!string.isEmpty() && !string2.isEmpty()) {
            final FirebaseFirestore firebaseFirestore = FirebaseFirestore.getInstance();
            firebaseFirestore.collection(Constanst.KEY_COLLECTION_WAITING_QUIZ_1).whereEqualTo(Constanst.KEY_QUIZER_ID, string).whereEqualTo(Constanst.KEY_QUESTION, str).get().addOnSuccessListener(new OnSuccessListener() { // from class: com.example.feedback.Waiting.Form1WaitingFragment$$ExternalSyntheticLambda4
                @Override // com.google.android.gms.tasks.OnSuccessListener
                public final void onSuccess(Object obj) {
                    m155x1f00fe19(firebaseFirestore, str2, string, string2, str, (QuerySnapshot) obj);
                }
            }).addOnFailureListener(new OnFailureListener() { // from class: com.example.feedback.Waiting.Form1WaitingFragment$$ExternalSyntheticLambda5
                @Override // com.google.android.gms.tasks.OnFailureListener
                public final void onFailure(Exception exc) {
                    m156x628c1bda(exc);
                }
            });
        } else {
            showToast("User information not found");
        }
    }

    /* JADX INFO: renamed from: lambda$saveUserAnswer$5$com-example-feedback-Waiting-Form1WaitingFragment, reason: not valid java name */
    /* synthetic */ void m155x1f00fe19(FirebaseFirestore firebaseFirestore, String str, String str2, String str3, String str4, QuerySnapshot querySnapshot) {
        if (!querySnapshot.isEmpty()) {
            Iterator<DocumentSnapshot> it = querySnapshot.getDocuments().iterator();
            if (it.hasNext()) {
                firebaseFirestore.collection(Constanst.KEY_COLLECTION_WAITING_QUIZ_1).document(it.next().getId()).update(Constanst.KEY_ANSWER, str, new Object[0]).addOnSuccessListener(new OnSuccessListener() { // from class: com.example.feedback.Waiting.Form1WaitingFragment$$ExternalSyntheticLambda0
                    @Override // com.google.android.gms.tasks.OnSuccessListener
                    public final void onSuccess(Object obj) {
                        m151x10d48715((Void) obj);
                    }
                }).addOnFailureListener(new OnFailureListener() { // from class: com.example.feedback.Waiting.Form1WaitingFragment$$ExternalSyntheticLambda1
                    @Override // com.google.android.gms.tasks.OnFailureListener
                    public final void onFailure(Exception exc) {
                        m152x545fa4d6(exc);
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
        firebaseFirestore.collection(Constanst.KEY_COLLECTION_WAITING_QUIZ_1).add(map).addOnSuccessListener(new OnSuccessListener() { // from class: com.example.feedback.Waiting.Form1WaitingFragment$$ExternalSyntheticLambda2
            @Override // com.google.android.gms.tasks.OnSuccessListener
            public final void onSuccess(Object obj) {
                m153x97eac297((DocumentReference) obj);
            }
        }).addOnFailureListener(new OnFailureListener() { // from class: com.example.feedback.Waiting.Form1WaitingFragment$$ExternalSyntheticLambda3
            @Override // com.google.android.gms.tasks.OnFailureListener
            public final void onFailure(Exception exc) {
                m154xdb75e058(exc);
            }
        });
    }

    /* JADX INFO: renamed from: lambda$saveUserAnswer$1$com-example-feedback-Waiting-Form1WaitingFragment, reason: not valid java name */
    /* synthetic */ void m151x10d48715(Void r1) {
        showToast("Answer updated successfully");
    }

    /* JADX INFO: renamed from: lambda$saveUserAnswer$2$com-example-feedback-Waiting-Form1WaitingFragment, reason: not valid java name */
    /* synthetic */ void m152x545fa4d6(Exception exc) {
        showToast("Failed to update answer: " + exc.getMessage());
    }

    /* JADX INFO: renamed from: lambda$saveUserAnswer$3$com-example-feedback-Waiting-Form1WaitingFragment, reason: not valid java name */
    /* synthetic */ void m153x97eac297(DocumentReference documentReference) {
        showToast("Answer saved successfully");
    }

    /* JADX INFO: renamed from: lambda$saveUserAnswer$4$com-example-feedback-Waiting-Form1WaitingFragment, reason: not valid java name */
    /* synthetic */ void m154xdb75e058(Exception exc) {
        showToast("Failed to save answer: " + exc.getMessage());
    }

    /* JADX INFO: renamed from: lambda$saveUserAnswer$6$com-example-feedback-Waiting-Form1WaitingFragment, reason: not valid java name */
    /* synthetic */ void m156x628c1bda(Exception exc) {
        showToast("Failed to search for existing documents: " + exc.getMessage());
    }

    private void showToast(String str) {
        Toast.makeText(getContext(), str, 0).show();
    }
}
