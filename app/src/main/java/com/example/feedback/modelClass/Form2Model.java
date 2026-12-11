package com.example.feedback.modelClass;

/* JADX INFO: loaded from: classes.dex */
public class Form2Model {
    String correctAns;
    String op1;
    String op2;
    String op3;
    String op4;
    String question;

    public Form2Model() {
    }

    public Form2Model(String str, String str2, String str3, String str4, String str5, String str6) {
        this.question = str;
        this.op1 = str2;
        this.op2 = str3;
        this.op3 = str4;
        this.op4 = str5;
        this.correctAns = str6;
    }

    public String getQuestion() {
        return this.question;
    }

    public void setQuestion(String str) {
        this.question = str;
    }

    public String getOp1() {
        return this.op1;
    }

    public void setOp1(String str) {
        this.op1 = str;
    }

    public String getOp2() {
        return this.op2;
    }

    public void setOp2(String str) {
        this.op2 = str;
    }

    public String getOp3() {
        return this.op3;
    }

    public void setOp3(String str) {
        this.op3 = str;
    }

    public String getOp4() {
        return this.op4;
    }

    public void setOp4(String str) {
        this.op4 = str;
    }

    public String getCorrectAns() {
        return this.correctAns;
    }

    public void setCorrectAns(String str) {
        this.correctAns = str;
    }
}
