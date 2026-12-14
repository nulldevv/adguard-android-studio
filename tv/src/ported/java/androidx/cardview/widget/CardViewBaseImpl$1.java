package androidx.cardview.widget;

/** CardViewBaseImpl.java */
class CardViewBaseImpl$1 implements androidx.cardview.widget.RoundRectDrawableWithShadow$RoundRectHelper {
    final androidx.cardview.widget.CardViewBaseImpl this$0;

    public CardViewBaseImpl$1(androidx.cardview.widget.CardViewBaseImpl cardViewBaseImpl) {
        this.this$0 = cardViewBaseImpl;
    }

    public void drawRoundRect(android.graphics.Canvas canvas, android.graphics.RectF rectF, float value, android.graphics.Paint paint) {
        float value2 = (2.0f * value);
        float value3 = rectF.width();
        float value4 = (value3 - value2);
        float value5 = (value4 - 1.0f);
        float value6 = rectF.height();
        float value7 = (value6 - value2);
        float value8 = (value7 - 1.0f);
        int value9 = (value == 1.0f ? 0 : value > 1.0f ? 1 : -1);
        if (value9 < 0) {
            float value10 = rectF.left;
            float value11 = rectF.top;
            float value12 = (value11 + value);
            float value13 = rectF.right;
            float value14 = rectF.bottom;
            float value15 = (value14 - value);
            canvas.drawRect(value10, value12, value13, value15, paint);
            return;
        }
        float value16 = (value + 0.5f);
        androidx.cardview.widget.CardViewBaseImpl cardViewBaseImpl = this.this$0;
        android.graphics.RectF rectF2 = cardViewBaseImpl.mCornerRect;
        float value17 = -value16;
        rectF2.set(value17, value17, value16, value16);
        int value18 = canvas.save();
        float value19 = rectF.left;
        float value20 = (value19 + value16);
        float value21 = rectF.top;
        float value22 = (value21 + value16);
        canvas.translate(value20, value22);
        androidx.cardview.widget.CardViewBaseImpl cardViewBaseImpl2 = this.this$0;
        android.graphics.RectF rectF3 = cardViewBaseImpl2.mCornerRect;
        canvas.drawArc(rectF3, 180.0f, 90.0f, true, paint);
        canvas.translate(value5, 0.0f);
        canvas.rotate(90.0f);
        androidx.cardview.widget.CardViewBaseImpl cardViewBaseImpl3 = this.this$0;
        android.graphics.RectF rectF4 = cardViewBaseImpl3.mCornerRect;
        canvas.drawArc(rectF4, 180.0f, 90.0f, true, paint);
        canvas.translate(value8, 0.0f);
        canvas.rotate(90.0f);
        androidx.cardview.widget.CardViewBaseImpl cardViewBaseImpl4 = this.this$0;
        android.graphics.RectF rectF5 = cardViewBaseImpl4.mCornerRect;
        canvas.drawArc(rectF5, 180.0f, 90.0f, true, paint);
        canvas.translate(value5, 0.0f);
        canvas.rotate(90.0f);
        androidx.cardview.widget.CardViewBaseImpl cardViewBaseImpl5 = this.this$0;
        android.graphics.RectF rectF6 = cardViewBaseImpl5.mCornerRect;
        canvas.drawArc(rectF6, 180.0f, 90.0f, true, paint);
        canvas.restoreToCount(value18);
        float value23 = rectF.left;
        float value24 = (value23 + value16);
        float value25 = (value24 - 1.0f);
        float value26 = rectF.top;
        float value27 = rectF.right;
        float value28 = (value27 - value16);
        float value29 = (value28 + 1.0f);
        float value30 = (value26 + value16);
        canvas.drawRect(value25, value26, value29, value30, paint);
        float value31 = rectF.left;
        float value32 = (value31 + value16);
        float value33 = (value32 - 1.0f);
        float value34 = rectF.bottom;
        float value35 = (value34 - value16);
        float value36 = rectF.right;
        float value37 = (value36 - value16);
        float value38 = (value37 + 1.0f);
        canvas.drawRect(value33, value35, value38, value34, paint);
        float value39 = rectF.left;
        float value40 = rectF.top;
        float value41 = (value40 + value);
        float value42 = rectF.right;
        float value43 = rectF.bottom;
        float value44 = (value43 - value);
        canvas.drawRect(value39, value41, value42, value44, paint);
    }
}
