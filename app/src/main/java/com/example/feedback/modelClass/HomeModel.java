package com.example.feedback.modelClass;

/* JADX INFO: loaded from: classes.dex */
public class HomeModel {
    String des;
    String title;

    public HomeModel() {
    }

    public HomeModel(String str, String str2) {
        this.title = str;
        this.des = str2;
    }

    public String getTitle() {
        return this.title;
    }

    public void setTitle(String str) {
        this.title = str;
    }

    public String getDes() {
        return this.des;
    }

    public void setDes(String str) {
        this.des = str;
    }
}
