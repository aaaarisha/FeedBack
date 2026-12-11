package com.example.feedback.activity;

import android.content.Intent;
import android.os.Bundle;
import android.os.Handler;
import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import com.example.feedback.R;

/* JADX INFO: loaded from: classes.dex */
public class MainActivity extends AppCompatActivity {
    public static int SPLASH_TIMER = 3000;

    @Override // androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);
        new Handler().postDelayed(new Runnable() { // from class: com.example.feedback.activity.MainActivity$$ExternalSyntheticLambda0
            @Override // java.lang.Runnable
            public final void run() {
                m189lambda$onCreate$0$comexamplefeedbackactivityMainActivity();
            }
        }, SPLASH_TIMER);
    }

    /* JADX INFO: renamed from: lambda$onCreate$0$com-example-feedback-activity-MainActivity, reason: not valid java name */
    /* synthetic */ void m189lambda$onCreate$0$comexamplefeedbackactivityMainActivity() {
        startActivity(new Intent(this, (Class<?>) MainActivity2.class));
        finish();
    }
}
