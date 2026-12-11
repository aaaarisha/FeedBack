package com.example.feedback.classes;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.text.TextPaint;
import android.util.AttributeSet;
import android.view.View;
import androidx.core.view.ViewCompat;

/* JADX INFO: loaded from: classes.dex */
public class WheelTextView extends View {
    private static final int NUM_SEGMENTS = 12;
    private String[] segmentTexts;
    private Paint textPaint;

    public WheelTextView(Context context) {
        super(context);
        this.segmentTexts = new String[12];
        init();
    }

    public WheelTextView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.segmentTexts = new String[12];
        init();
    }

    public WheelTextView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.segmentTexts = new String[12];
        init();
    }

    private void init() {
        TextPaint textPaint = new TextPaint(1);
        this.textPaint = textPaint;
        textPaint.setColor(ViewCompat.MEASURED_STATE_MASK);
        this.textPaint.setTextSize(66.0f);
        int i = 0;
        while (i < 12) {
            int i2 = i + 1;
            this.segmentTexts[i] = String.valueOf(i2);
            i = i2;
        }
    }

    @Override // android.view.View
    protected void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        int width = getWidth() / 2;
        int height = getHeight() / 2;
        int iMin = Math.min(width, height);
        Paint paint = new Paint();
        paint.setColor(ViewCompat.MEASURED_STATE_MASK);
        paint.setTextSize(this.textPaint.getTextSize());
        paint.setTextAlign(Paint.Align.CENTER);
        for (int i = 0; i < 12; i++) {
            double d = iMin * 0.8f;
            double d2 = (i * 30.0f) + 15.0f;
            canvas.drawText(this.segmentTexts[i], (float) (((double) width) + (Math.cos(Math.toRadians(d2)) * d)), (float) (((double) height) + (d * Math.sin(Math.toRadians(d2)))), paint);
        }
    }
}
