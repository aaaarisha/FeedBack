package com.example.feedback.utilities;

import android.content.Context;
import android.content.SharedPreferences;

/* JADX INFO: loaded from: classes.dex */
public class PreferenceManager {
    private final SharedPreferences sharedPreferences;

    public PreferenceManager(Context context) {
        this.sharedPreferences = context.getSharedPreferences(Constanst.KEY_PREFERENCE_NAME, 0);
    }

    public void putBoolean(String str, Boolean bool) {
        SharedPreferences.Editor editorEdit = this.sharedPreferences.edit();
        editorEdit.putBoolean(str, bool.booleanValue());
        editorEdit.apply();
    }

    public Boolean getBoolean(String str) {
        return Boolean.valueOf(this.sharedPreferences.getBoolean(str, false));
    }

    public void putString(String str, String str2) {
        SharedPreferences.Editor editorEdit = this.sharedPreferences.edit();
        editorEdit.putString(str, str2);
        editorEdit.apply();
    }

    public String getString(String str) {
        return this.sharedPreferences.getString(str, null);
    }
}
