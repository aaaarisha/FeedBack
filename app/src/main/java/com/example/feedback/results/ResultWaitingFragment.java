package com.example.feedback.results;

import android.content.Intent;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.Fragment;

import com.example.feedback.R;
import com.example.feedback.activity.MainActivity2;
import com.example.feedback.databinding.FragmentResultWaitingBinding;

/* JADX INFO: loaded from: classes.dex */
public class ResultWaitingFragment extends Fragment {
    FragmentResultWaitingBinding binding;

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        this.binding = FragmentResultWaitingBinding.inflate(getLayoutInflater());
        setListeners();
        return this.binding.getRoot();
    }

    private void setListeners() {
        this.binding.imageSignOut.setOnClickListener(new View.OnClickListener() { // from class: com.example.feedback.results.ResultWaitingFragment$$ExternalSyntheticLambda0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                m206xd2583c0e(view);
            }
        });
    }

    /* JADX INFO: renamed from: lambda$setListeners$0$com-example-feedback-results-ResultWaitingFragment, reason: not valid java name */
    /* synthetic */ void m206xd2583c0e(View view) {
        signOut();
    }

    private void signOut() {
        requireActivity().getSupportFragmentManager()
                .beginTransaction()
                .replace(R.id.wrapper, new com.example.feedback.fragments.HomeFragment())
                .commit();
    }
}
