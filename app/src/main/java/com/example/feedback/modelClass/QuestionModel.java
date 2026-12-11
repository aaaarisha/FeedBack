package com.example.feedback.modelClass;

/* JADX INFO: loaded from: classes.dex */
public class QuestionModel {
    private String answer;
    private String[] letters;
    private String question;

    public QuestionModel(String str, String[] strArr, String str2) {
        this.question = str;
        this.letters = strArr;
        this.answer = str2;
    }

    public String getQuestion() {
        return this.question;
    }

    public String[] getLetters() {
        return this.letters;
    }

    public String getAnswer() {
        return this.answer;
    }
}
