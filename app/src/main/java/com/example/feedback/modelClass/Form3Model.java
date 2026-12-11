package com.example.feedback.modelClass;

/* JADX INFO: loaded from: classes.dex */
public class Form3Model {
    String No;
    String Yes;
    String question;

    public Form3Model() {
    }

    public Form3Model(String str, String str2, String str3) {
        this.question = str;
        this.Yes = str2;
        this.No = str3;
    }

    public String getQuestion() {
        return this.question;
    }

    public void setQuestion(String str) {
        this.question = str;
    }

    public String getYes() {
        return this.Yes;
    }

    public void setYes(String str) {
        this.Yes = str;
    }

    public String getNo() {
        return this.No;
    }

    public void setNo(String str) {
        this.No = str;
    }
}
