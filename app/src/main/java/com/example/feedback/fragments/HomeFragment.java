package com.example.feedback.fragments;

import android.content.Intent;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.LinearLayoutManager;
import com.example.feedback.AdapterClass.HomeAdapter;
import com.example.feedback.activity.MainActivity2;
import com.example.feedback.databinding.FragmentHomeBinding;
import com.example.feedback.modelClass.HomeModel;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
public class HomeFragment extends Fragment {
    private HomeAdapter adapter;
    private FragmentHomeBinding binding;
    private ArrayList<HomeModel> list = new ArrayList<>();

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        this.binding = FragmentHomeBinding.inflate(layoutInflater, viewGroup, false);
        setListeners();
        loadData();
        return this.binding.getRoot();
    }

    private void loadData() {
        this.binding.rcv.setLayoutManager(new LinearLayoutManager(getContext()));
        this.list.clear();
        this.list.add(new HomeModel("Ваши ожидания", "FeedBack app"));
        this.list.add(new HomeModel("Обратная связь", "FeedBack app"));
        this.adapter = new HomeAdapter(getContext(), this.list);
        this.binding.rcv.setAdapter(this.adapter);
    }

    private void setListeners() {
        this.binding.imageSignOut.setOnClickListener(new View.OnClickListener() { // from class: com.example.feedback.fragments.HomeFragment$$ExternalSyntheticLambda0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                m195x4dd48894(view);
            }
        });
    }

    /* JADX INFO: renamed from: lambda$setListeners$0$com-example-feedback-fragments-HomeFragment, reason: not valid java name */
    /* synthetic */ void m195x4dd48894(View view) {
        signOut();
    }

    private void signOut() {
        Intent intent = new Intent(requireContext(), (Class<?>) MainActivity2.class);
        intent.addFlags(268468224);
        startActivity(intent);
    }
}
