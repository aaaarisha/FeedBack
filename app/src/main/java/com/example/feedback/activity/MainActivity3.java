package com.example.feedback.activity;

import android.os.Bundle;
import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import com.example.feedback.R;
import com.example.feedback.fragments.HomeFragment;

/* JADX INFO: loaded from: classes.dex */
public class MainActivity3 extends AppCompatActivity {
    @Override // androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(R.layout.activity_main3);
        getSupportFragmentManager().beginTransaction().replace(R.id.wrapper, new HomeFragment()).commit();
    }
}
