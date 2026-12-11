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
import com.example.feedback.Waiting.Form1WaitingFragment;
import com.example.feedback.Waiting.Form2WaitingFragment;
import com.example.feedback.Waiting.Form3WaitingFragment;
import com.example.feedback.Waiting.Form4WaitingFragment;
import com.example.feedback.Waiting.Form5WaitingFragment;
import com.example.feedback.modelClass.HomeModel;
import com.example.feedback.results.ResultFragment;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
public class Sub2Adapter extends RecyclerView.Adapter<Sub2Adapter.ViewHolder> {
    Context context;
    ArrayList<HomeModel> list;

    public Sub2Adapter(Context context, ArrayList<HomeModel> arrayList) {
        this.context = context;
        this.list = arrayList;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public ViewHolder onCreateViewHolder(ViewGroup viewGroup, int i) {
        return new ViewHolder(LayoutInflater.from(this.context).inflate(R.layout.home_item, viewGroup, false));
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public void onBindViewHolder(ViewHolder viewHolder, @SuppressLint("RecyclerView") final int i) {
        HomeModel homeModel = this.list.get(i);
        viewHolder.title.setText(homeModel.getTitle());
        viewHolder.des.setText(homeModel.getDes());
        viewHolder.itemView.setOnClickListener(new View.OnClickListener() { // from class: com.example.feedback.AdapterClass.Sub2Adapter$$ExternalSyntheticLambda0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                Sub2Adapter.lambda$onBindViewHolder$0(i, view);
            }
        });
    }

    static /* synthetic */ void lambda$onBindViewHolder$0(int i, View view) {
        Fragment form1WaitingFragment;
        AppCompatActivity appCompatActivity = (AppCompatActivity) view.getContext();
        if (i == 0) {
            form1WaitingFragment = new Form1WaitingFragment();
        } else if (i == 1) {
            form1WaitingFragment = new Form2WaitingFragment();
        } else if (i == 2) {
            form1WaitingFragment = new Form3WaitingFragment();
        } else if (i == 3) {
            form1WaitingFragment = new Form4WaitingFragment();
        } else if (i == 4) {
            form1WaitingFragment = new Form5WaitingFragment();
        } else {
            form1WaitingFragment = new ResultFragment();
        }
        appCompatActivity.getSupportFragmentManager().beginTransaction().replace(R.id.wrapper, form1WaitingFragment).addToBackStack(null).commit();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemCount() {
        return this.list.size();
    }

    public class ViewHolder extends RecyclerView.ViewHolder {
        TextView des;
        TextView title;

        public ViewHolder(View view) {
            super(view);
            this.title = (TextView) view.findViewById(R.id.title);
            this.des = (TextView) view.findViewById(R.id.des);
        }
    }
}
