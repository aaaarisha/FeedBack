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
import com.example.feedback.FB.Form3FBFragment;
import com.example.feedback.FB.Form4FBFragment;
import com.example.feedback.FB.Form5FBFragment;
import com.example.feedback.FB.QuizFragment;
import com.example.feedback.FB.VictorinaFragment;
import com.example.feedback.R;
import com.example.feedback.modelClass.HomeModel;
import com.example.feedback.results.ResultFragment;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
public class SubAdapter extends RecyclerView.Adapter<SubAdapter.ViewHolder> {
    Context context;
    ArrayList<HomeModel> list;

    public SubAdapter(Context context, ArrayList<HomeModel> arrayList) {
        this.context = context;
        this.list = arrayList;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public ViewHolder onCreateViewHolder(ViewGroup viewGroup, int i) {
        return new ViewHolder(LayoutInflater.from(this.context).inflate(R.layout.sub_category_item, viewGroup, false));
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public void onBindViewHolder(ViewHolder viewHolder, @SuppressLint("RecyclerView") final int i) {
        HomeModel homeModel = this.list.get(i);
        viewHolder.title.setText(homeModel.getTitle());
        viewHolder.des.setText(homeModel.getDes());
        viewHolder.itemView.setOnClickListener(new View.OnClickListener() { // from class: com.example.feedback.AdapterClass.SubAdapter$$ExternalSyntheticLambda0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                SubAdapter.lambda$onBindViewHolder$0(i, view);
            }
        });
    }

    static /* synthetic */ void lambda$onBindViewHolder$0(int i, View view) {
        Fragment quizFragment;
        AppCompatActivity appCompatActivity = (AppCompatActivity) view.getContext();
        if (i == 0) {
            quizFragment = new QuizFragment();
        } else if (i == 1) {
            quizFragment = new VictorinaFragment();
        } else if (i == 2) {
            quizFragment = new Form3FBFragment();
        } else if (i == 3) {
            quizFragment = new Form4FBFragment();
        } else if (i == 4) {
            quizFragment = new Form5FBFragment();
        } else {
            quizFragment = new ResultFragment();
        }
        appCompatActivity.getSupportFragmentManager().beginTransaction().replace(R.id.wrapper, quizFragment).addToBackStack(null).commit();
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
