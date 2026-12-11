package com.example.feedback.FB;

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
public class QuizFragment extends Fragment {
    private final Integer[] numbers = {1, 2, 3, 4, 5, 6, 7, 8, 9, 10};
    private SharedPreferences sharedPreferences;

    private boolean answersSuccessfullySavedInDatabase() {
        return true;
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        View viewInflate = layoutInflater.inflate(R.layout.fragment_quiz, viewGroup, false);
        this.sharedPreferences = requireActivity().getSharedPreferences("UserData", 0);
        Spinner[] spinnerArr = {(Spinner) viewInflate.findViewById(R.id.spinner1), (Spinner) viewInflate.findViewById(R.id.spinner2), (Spinner) viewInflate.findViewById(R.id.spinner3), (Spinner) viewInflate.findViewById(R.id.spinner4), (Spinner) viewInflate.findViewById(R.id.spinner5), (Spinner) viewInflate.findViewById(R.id.spinner6)};
        TextView[] textViewArr = {(TextView) viewInflate.findViewById(R.id.q1), (TextView) viewInflate.findViewById(R.id.q2), (TextView) viewInflate.findViewById(R.id.q3), (TextView) viewInflate.findViewById(R.id.q4), (TextView) viewInflate.findViewById(R.id.q5), (TextView) viewInflate.findViewById(R.id.q6)};
        ArrayAdapter arrayAdapter = new ArrayAdapter(requireContext(), android.R.layout.simple_spinner_item, this.numbers);
        arrayAdapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
        for (int i = 0; i < 6; i++) {
            Spinner spinner = spinnerArr[i];
            final TextView textView = textViewArr[i];
            spinner.setAdapter((SpinnerAdapter) arrayAdapter);
            spinner.setOnItemSelectedListener(new AdapterView.OnItemSelectedListener() { // from class: com.example.feedback.FB.QuizFragment.1
                @Override // android.widget.AdapterView.OnItemSelectedListener
                public void onNothingSelected(AdapterView<?> adapterView) {
                }

                @Override // android.widget.AdapterView.OnItemSelectedListener
                public void onItemSelected(AdapterView<?> adapterView, View view, int i2, long j) {
                    QuizFragment.this.saveUserAnswer(textView.getText().toString(), adapterView.getItemAtPosition(i2).toString());
                }
            });
        }
        viewInflate.findViewById(R.id.nextButton).setOnClickListener(new View.OnClickListener() { // from class: com.example.feedback.FB.QuizFragment$$ExternalSyntheticLambda6
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                m108lambda$onCreateView$0$comexamplefeedbackFBQuizFragment(view);
            }
        });
        return viewInflate;
    }

    /* JADX INFO: renamed from: lambda$onCreateView$0$com-example-feedback-FB-QuizFragment, reason: not valid java name */
    /* synthetic */ void m108lambda$onCreateView$0$comexamplefeedbackFBQuizFragment(View view) {
        if (answersSuccessfullySavedInDatabase()) {
            getActivity().getSupportFragmentManager().beginTransaction().replace(R.id.wrapper, new ChangeFragment()).commit();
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
            firebaseFirestore.collection(Constanst.KEY_COLLECTION_QUIZ_1).whereEqualTo(Constanst.KEY_QUIZER_ID, string).whereEqualTo(Constanst.KEY_QUESTION, str).get().addOnSuccessListener(new OnSuccessListener() { // from class: com.example.feedback.FB.QuizFragment$$ExternalSyntheticLambda0
                @Override // com.google.android.gms.tasks.OnSuccessListener
                public final void onSuccess(Object obj) {
                    m113lambda$saveUserAnswer$5$comexamplefeedbackFBQuizFragment(firebaseFirestore, str2, string, string2, str, (QuerySnapshot) obj);
                }
            }).addOnFailureListener(new OnFailureListener() { // from class: com.example.feedback.FB.QuizFragment$$ExternalSyntheticLambda1
                @Override // com.google.android.gms.tasks.OnFailureListener
                public final void onFailure(Exception exc) {
                    m114lambda$saveUserAnswer$6$comexamplefeedbackFBQuizFragment(exc);
                }
            });
        } else {
            showToast("User information not found");
        }
    }

    /* JADX INFO: renamed from: lambda$saveUserAnswer$5$com-example-feedback-FB-QuizFragment, reason: not valid java name */
    /* synthetic */ void m113lambda$saveUserAnswer$5$comexamplefeedbackFBQuizFragment(FirebaseFirestore firebaseFirestore, String str, String str2, String str3, String str4, QuerySnapshot querySnapshot) {
        if (!querySnapshot.isEmpty()) {
            Iterator<DocumentSnapshot> it = querySnapshot.getDocuments().iterator();
            if (it.hasNext()) {
                firebaseFirestore.collection(Constanst.KEY_COLLECTION_QUIZ_1).document(it.next().getId()).update(Constanst.KEY_ANSWER, str, new Object[0]).addOnSuccessListener(new OnSuccessListener() { // from class: com.example.feedback.FB.QuizFragment$$ExternalSyntheticLambda2
                    @Override // com.google.android.gms.tasks.OnSuccessListener
                    public final void onSuccess(Object obj) {
                        m109lambda$saveUserAnswer$1$comexamplefeedbackFBQuizFragment((Void) obj);
                    }
                }).addOnFailureListener(new OnFailureListener() { // from class: com.example.feedback.FB.QuizFragment$$ExternalSyntheticLambda3
                    @Override // com.google.android.gms.tasks.OnFailureListener
                    public final void onFailure(Exception exc) {
                        m110lambda$saveUserAnswer$2$comexamplefeedbackFBQuizFragment(exc);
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
        firebaseFirestore.collection(Constanst.KEY_COLLECTION_QUIZ_1).add(map).addOnSuccessListener(new OnSuccessListener() { // from class: com.example.feedback.FB.QuizFragment$$ExternalSyntheticLambda4
            @Override // com.google.android.gms.tasks.OnSuccessListener
            public final void onSuccess(Object obj) {
                m111lambda$saveUserAnswer$3$comexamplefeedbackFBQuizFragment((DocumentReference) obj);
            }
        }).addOnFailureListener(new OnFailureListener() { // from class: com.example.feedback.FB.QuizFragment$$ExternalSyntheticLambda5
            @Override // com.google.android.gms.tasks.OnFailureListener
            public final void onFailure(Exception exc) {
                m112lambda$saveUserAnswer$4$comexamplefeedbackFBQuizFragment(exc);
            }
        });
    }

    /* JADX INFO: renamed from: lambda$saveUserAnswer$1$com-example-feedback-FB-QuizFragment, reason: not valid java name */
    /* synthetic */ void m109lambda$saveUserAnswer$1$comexamplefeedbackFBQuizFragment(Void r1) {
        showToast("Answer updated successfully");
    }

    /* JADX INFO: renamed from: lambda$saveUserAnswer$2$com-example-feedback-FB-QuizFragment, reason: not valid java name */
    /* synthetic */ void m110lambda$saveUserAnswer$2$comexamplefeedbackFBQuizFragment(Exception exc) {
        showToast("Failed to update answer: " + exc.getMessage());
    }

    /* JADX INFO: renamed from: lambda$saveUserAnswer$3$com-example-feedback-FB-QuizFragment, reason: not valid java name */
    /* synthetic */ void m111lambda$saveUserAnswer$3$comexamplefeedbackFBQuizFragment(DocumentReference documentReference) {
        showToast("Answer saved successfully");
    }

    /* JADX INFO: renamed from: lambda$saveUserAnswer$4$com-example-feedback-FB-QuizFragment, reason: not valid java name */
    /* synthetic */ void m112lambda$saveUserAnswer$4$comexamplefeedbackFBQuizFragment(Exception exc) {
        showToast("Failed to save answer: " + exc.getMessage());
    }

    /* JADX INFO: renamed from: lambda$saveUserAnswer$6$com-example-feedback-FB-QuizFragment, reason: not valid java name */
    /* synthetic */ void m114lambda$saveUserAnswer$6$comexamplefeedbackFBQuizFragment(Exception exc) {
        showToast("Failed to search for existing documents: " + exc.getMessage());
    }

    private void showToast(String str) {
        Toast.makeText(getContext(), str, 0).show();
    }
}
