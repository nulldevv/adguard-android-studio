package Q5;

/** HeadingSpan.java */
public class f extends android.text.style.MetricAffectingSpan implements android.text.style.LeadingMarginSpan {
    public final O5.c e;
    public final android.graphics.Rect i;
    public final android.graphics.Paint j;
    public final int k;

    public f(O5.c item, int value) {
        super();
        android.graphics.Rect rect = Q5.g.b();
        this.i = rect;
        android.graphics.Paint paint = Q5.g.a();
        this.j = paint;
        this.e = item;
        this.k = value;
    }

    public final void a(android.text.TextPaint textPaint) {
        O5.c item = this.e;
        int value = this.k;
        item.e((android.graphics.Paint) textPaint, value);
    }

    public void drawLeadingMargin(android.graphics.Canvas canvas, android.graphics.Paint paint, int value, int value2, int value3, int value4, int value5, CharSequence charSequence, int value6, int value7, boolean flag, android.text.Layout layout) {
        int value8 = this.k;
        if (value8 == 1) {
            boolean flag2 = U5.c.a(value7, charSequence, (Object) this);
            if (!flag2) {
                return;
            }
            android.graphics.Paint paint2 = this.j;
            paint2.set(paint);
            O5.c item = this.e;
            android.graphics.Paint paint3 = this.j;
            item.d(paint3);
            android.graphics.Paint paint4 = this.j;
            float value9 = paint4.getStrokeWidth();
            int value10 = (value9 == 0.0f ? 0 : value9 > 0.0f ? 1 : -1);
            if (value10 <= 0) {
                return;
            }
            float value11 = (float) value5;
            float value12 = (value11 - value9);
            float value13 = (value12 + 0.5f);
            int value14 = (int) value13;
            if (value2 <= 0) {
                int value15 = canvas.getWidth();
                int value16 = (value - value15);
                android.graphics.Rect rect = this.i;
                rect.set(value16, value14, value, value5);
                android.graphics.Rect rect2 = this.i;
                android.graphics.Paint paint5 = this.j;
                canvas.drawRect(rect2, paint5);
                return;
            }
            int value17 = canvas.getWidth();
            android.graphics.Rect rect3 = this.i;
            rect3.set(value, value14, value17, value5);
            android.graphics.Rect rect4 = this.i;
            android.graphics.Paint paint6 = this.j;
            canvas.drawRect(rect4, paint6);
            return;
        }
        if (value8 != 2) {
            return;
        }
        boolean flag3 = U5.c.a(value7, charSequence, (Object) this);
        if (!flag3) {
            return;
        }
        android.graphics.Paint paint7 = this.j;
        paint7.set(paint);
        O5.c item2 = this.e;
        android.graphics.Paint paint8 = this.j;
        item2.d(paint8);
        android.graphics.Paint paint9 = this.j;
        float value18 = paint9.getStrokeWidth();
        int value19 = (value18 == 0.0f ? 0 : value18 > 0.0f ? 1 : -1);
        if (value19 <= 0) {
            return;
        }
        float value20 = (float) value5;
        float value21 = (value20 - value18);
        float value22 = (value21 + 0.5f);
        int value23 = (int) value22;
        if (value2 <= 0) {
            int value24 = canvas.getWidth();
            int value25 = (value - value24);
            android.graphics.Rect rect5 = this.i;
            rect5.set(value25, value23, value, value5);
            android.graphics.Rect rect6 = this.i;
            android.graphics.Paint paint10 = this.j;
            canvas.drawRect(rect6, paint10);
            return;
        }
        int value26 = canvas.getWidth();
        android.graphics.Rect rect7 = this.i;
        rect7.set(value, value23, value26, value5);
        android.graphics.Rect rect8 = this.i;
        android.graphics.Paint paint11 = this.j;
        canvas.drawRect(rect8, paint11);
    }

    public int getLeadingMargin(boolean flag) {
        return 0;
    }

    public void updateDrawState(android.text.TextPaint textPaint) {
        this.a(textPaint);
    }

    public void updateMeasureState(android.text.TextPaint textPaint) {
        this.a(textPaint);
    }
}
