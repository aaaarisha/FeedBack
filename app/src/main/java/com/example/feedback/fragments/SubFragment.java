package com.example.feedback.fragments;

import android.content.Intent;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.LinearLayoutManager;
import com.example.feedback.AdapterClass.SubAdapter;
import com.example.feedback.activity.MainActivity2;
import com.example.feedback.databinding.FragmentSubBinding;
import com.example.feedback.modelClass.HomeModel;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
public class SubFragment extends Fragment {
    private SubAdapter adapter;
    private FragmentSubBinding binding;
    private ArrayList<HomeModel> list = new ArrayList<>();
    String title;

    public SubFragment() {
    }

    public SubFragment(String str) {
        this.title = str;
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        this.binding = FragmentSubBinding.inflate(layoutInflater, viewGroup, false);
        setListeners();
        loadData();
        return this.binding.getRoot();
    }

    private void loadData() {
        this.binding.rcv.setLayoutManager(new LinearLayoutManager(getContext()));
        this.list.clear();
        if (this.title.equals("Ваши ожидания")) {
            this.list.add(new HomeModel("Форма 1", "Ваши ожидания"));
            this.list.add(new HomeModel("Форма 2", "Ваши ожидания"));
            this.list.add(new HomeModel("Форма 3", "Ваши ожидания"));
            this.list.add(new HomeModel("Форма 4", "Ваши ожидания"));
            this.list.add(new HomeModel("Форма 5", "Ваши ожидания"));
        } else if (this.title.equals("Обратная связь")) {
            this.list.add(new HomeModel("Форма 1", "Обратная связь"));
            this.list.add(new HomeModel("Форма 2", "Обратная связь"));
            this.list.add(new HomeModel("Форма 3", "Обратная связь"));
            this.list.add(new HomeModel("Форма 4", "Обратная связь"));
            this.list.add(new HomeModel("Форма 5", "Обратная связь"));
        }
        this.adapter = new SubAdapter(getContext(), this.list);
        this.binding.rcv.setAdapter(this.adapter);
    }

    private void setListeners() {
        this.binding.imageSignOut.setOnClickListener(new View.OnClickListener() { // from class: com.example.feedback.fragments.SubFragment$$ExternalSyntheticLambda0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                m196lambda$setListeners$0$comexamplefeedbackfragmentsSubFragment(view);
            }
        });
    }

    /* JADX INFO: renamed from: lambda$setListeners$0$com-example-feedback-fragments-SubFragment, reason: not valid java name */
    /* synthetic */ void m196lambda$setListeners$0$comexamplefeedbackfragmentsSubFragment(View view) {
        signOut();
    }

    private void signOut() {
        Intent intent = new Intent(requireContext(), (Class<?>) MainActivity2.class);
        intent.addFlags(268468224);
        startActivity(intent);
    }
}
