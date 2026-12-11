package com.example.feedback.activity;

import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.view.View;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
import com.example.feedback.databinding.ActivityMain2Binding;
import com.example.feedback.utilities.Constanst;
import com.google.android.gms.tasks.OnCompleteListener;
import com.google.android.gms.tasks.OnFailureListener;
import com.google.android.gms.tasks.OnSuccessListener;
import com.google.android.gms.tasks.Task;
import com.google.firebase.firestore.DocumentReference;
import com.google.firebase.firestore.DocumentSnapshot;
import com.google.firebase.firestore.FirebaseFirestore;
import com.google.firebase.firestore.QuerySnapshot;
import java.util.HashMap;

/* JADX INFO: loaded from: classes.dex */
public class MainActivity2 extends AppCompatActivity {
    ActivityMain2Binding binding;
    private SharedPreferences sharedPreferences;

    @Override // androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        ActivityMain2Binding activityMain2BindingInflate = ActivityMain2Binding.inflate(getLayoutInflater());
        this.binding = activityMain2BindingInflate;
        setContentView(activityMain2BindingInflate.getRoot());
        setListener();
    }

    private void setListener() {
        this.binding.nextButton.setOnClickListener(new View.OnClickListener() { // from class: com.example.feedback.activity.MainActivity2$$ExternalSyntheticLambda2
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                m193lambda$setListener$0$comexamplefeedbackactivityMainActivity2(view);
            }
        });
    }

    /* JADX INFO: renamed from: lambda$setListener$0$com-example-feedback-activity-MainActivity2, reason: not valid java name */
    /* synthetic */ void m193lambda$setListener$0$comexamplefeedbackactivityMainActivity2(View view) {
        if (isValidSignDetails()) {
            next();
        }
    }

    private void showToast(String str) {
        Toast.makeText(getApplicationContext(), str, 0).show();
    }

    private boolean isValidSignDetails() {
        if (!this.binding.inputName.getText().toString().trim().isEmpty()) {
            return true;
        }
        showToast("Enter username");
        return false;
    }

    private void next() {
        final FirebaseFirestore firebaseFirestore = FirebaseFirestore.getInstance();
        firebaseFirestore.collection(Constanst.KEY_COLLECTION_USERS).whereEqualTo(Constanst.KEY_NAME, this.binding.inputName.getText().toString()).get().addOnCompleteListener(new OnCompleteListener() { // from class: com.example.feedback.activity.MainActivity2$$ExternalSyntheticLambda3
            @Override // com.google.android.gms.tasks.OnCompleteListener
            public final void onComplete(Task task) {
                m192lambda$next$3$comexamplefeedbackactivityMainActivity2(firebaseFirestore, task);
            }
        });
    }

    /* JADX INFO: renamed from: lambda$next$3$com-example-feedback-activity-MainActivity2, reason: not valid java name */
    /* synthetic */ void m192lambda$next$3$comexamplefeedbackactivityMainActivity2(FirebaseFirestore firebaseFirestore, Task task) {
        if (task.isSuccessful() && task.getResult() != null && ((QuerySnapshot) task.getResult()).getDocuments().size() > 0) {
            DocumentSnapshot documentSnapshot = ((QuerySnapshot) task.getResult()).getDocuments().get(0);
            saveUserDataLocally(documentSnapshot.getId(), documentSnapshot.getString(Constanst.KEY_NAME));
            signIn();
        } else {
            HashMap map = new HashMap();
            map.put(Constanst.KEY_NAME, this.binding.inputName.getText().toString());
            firebaseFirestore.collection(Constanst.KEY_COLLECTION_USERS).add(map).addOnSuccessListener(new OnSuccessListener() { // from class: com.example.feedback.activity.MainActivity2$$ExternalSyntheticLambda0
                @Override // com.google.android.gms.tasks.OnSuccessListener
                public final void onSuccess(Object obj) {
                    m190lambda$next$1$comexamplefeedbackactivityMainActivity2((DocumentReference) obj);
                }
            }).addOnFailureListener(new OnFailureListener() { // from class: com.example.feedback.activity.MainActivity2$$ExternalSyntheticLambda1
                @Override // com.google.android.gms.tasks.OnFailureListener
                public final void onFailure(Exception exc) {
                    m191lambda$next$2$comexamplefeedbackactivityMainActivity2(exc);
                }
            });
        }
    }

    /* JADX INFO: renamed from: lambda$next$1$com-example-feedback-activity-MainActivity2, reason: not valid java name */
    /* synthetic */ void m190lambda$next$1$comexamplefeedbackactivityMainActivity2(DocumentReference documentReference) {
        saveUserDataLocally(documentReference.getId(), this.binding.inputName.getText().toString());
        signIn();
    }

    /* JADX INFO: renamed from: lambda$next$2$com-example-feedback-activity-MainActivity2, reason: not valid java name */
    /* synthetic */ void m191lambda$next$2$comexamplefeedbackactivityMainActivity2(Exception exc) {
        showToast(exc.getMessage());
    }

    private void saveUserDataLocally(String str, String str2) {
        SharedPreferences.Editor editorEdit = getSharedPreferences("UserData", 0).edit();
        editorEdit.putString(Constanst.KEY_USER_ID, str);
        editorEdit.putString(Constanst.KEY_NAME, str2);
        editorEdit.apply();
    }

    private void signIn() {
        FirebaseFirestore.getInstance().collection(Constanst.KEY_COLLECTION_USERS).whereEqualTo(Constanst.KEY_NAME, this.binding.inputName.getText().toString()).get().addOnCompleteListener(new OnCompleteListener() { // from class: com.example.feedback.activity.MainActivity2$$ExternalSyntheticLambda4
            @Override // com.google.android.gms.tasks.OnCompleteListener
            public final void onComplete(Task task) {
                m194lambda$signIn$4$comexamplefeedbackactivityMainActivity2(task);
            }
        });
    }

    /* JADX INFO: renamed from: lambda$signIn$4$com-example-feedback-activity-MainActivity2, reason: not valid java name */
    /* synthetic */ void m194lambda$signIn$4$comexamplefeedbackactivityMainActivity2(Task task) {
        if (task.isSuccessful() && task.getResult() != null && ((QuerySnapshot) task.getResult()).getDocuments().size() > 0) {
            DocumentSnapshot documentSnapshot = ((QuerySnapshot) task.getResult()).getDocuments().get(0);
            saveUserDataLocally(documentSnapshot.getId(), documentSnapshot.getString(Constanst.KEY_NAME));
            Intent intent = new Intent(getApplicationContext(), (Class<?>) MainActivity3.class);
            intent.addFlags(268468224);
            startActivity(intent);
            return;
        }
        showToast("Unable to login");
    }
}
