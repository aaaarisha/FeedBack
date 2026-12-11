package com.example.feedback.AdapterClass;

import android.annotation.SuppressLint;
import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.RecyclerView;
import com.example.feedback.R;
import com.example.feedback.fragments.SubFragment;
import com.example.feedback.fragments.SubFragment2;
import com.example.feedback.modelClass.HomeModel;
import com.example.feedback.results.ResultFragment;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
public class HomeAdapter extends RecyclerView.Adapter<HomeAdapter.ViewHolder> {
    Context context;
    ArrayList<HomeModel> list;

    public HomeAdapter(Context context, ArrayList<HomeModel> arrayList) {
        this.context = context;
        this.list = arrayList;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public ViewHolder onCreateViewHolder(ViewGroup viewGroup, int i) {
        return new ViewHolder(LayoutInflater.from(this.context).inflate(R.layout.home_item, viewGroup, false));
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public void onBindViewHolder(ViewHolder viewHolder, @SuppressLint("RecyclerView") final int i) {
        final HomeModel homeModel = this.list.get(i);
        viewHolder.title.setText(homeModel.getTitle());
        viewHolder.des.setText(homeModel.getDes());
        viewHolder.itemView.setOnClickListener(new View.OnClickListener() { // from class: com.example.feedback.AdapterClass.HomeAdapter$$ExternalSyntheticLambda0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                HomeAdapter.lambda$onBindViewHolder$0(i, homeModel, view);
            }
        });
    }

    static /* synthetic */ void lambda$onBindViewHolder$0(int i, HomeModel homeModel, View view) {
        Fragment subFragment2;
        AppCompatActivity appCompatActivity = (AppCompatActivity) view.getContext();
        if (i == 0) {
            subFragment2 = new SubFragment2(homeModel.getTitle());
        } else if (i == 1) {
            subFragment2 = new SubFragment(homeModel.getTitle());
        } else {
            subFragment2 = new ResultFragment();
        }
        appCompatActivity.getSupportFragmentManager().beginTransaction().replace(R.id.wrapper, subFragment2).addToBackStack(null).commit();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemCount() {
        return this.list.size();
    }

    public static class ViewHolder extends RecyclerView.ViewHolder {
        TextView des;
        TextView title;

        public ViewHolder(View view) {
            super(view);
            this.title = (TextView) view.findViewById(R.id.title);
            this.des = (TextView) view.findViewById(R.id.des);
        }
    }
}
