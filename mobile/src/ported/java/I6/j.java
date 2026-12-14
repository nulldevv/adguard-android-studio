package I6;

/** ThematicBreakSpan.java */
public class j implements android.text.style.LeadingMarginSpan {
    public final G6.c e;
    public final android.graphics.Rect i;
    public final android.graphics.Paint j;

    public j(G6.c item) {
        android.graphics.Rect rect = I6.g.b();
        this.i = rect;
        android.graphics.Paint paint = I6.g.a();
        this.j = paint;
        this.e = item;
    }

    public void drawLeadingMargin(android.graphics.Canvas canvas, android.graphics.Paint paint, int value, int value2, int value3, int value4, int value5, CharSequence charSequence, int value6, int value7, boolean flag, android.text.Layout layout) {
        int value8 = (value5 - value3);
        int value9 = (value8 / 2);
        int value10 = (value3 + value9);
        android.graphics.Paint paint2 = this.j;
        paint2.set(paint);
        G6.c item = this.e;
        android.graphics.Paint paint3 = this.j;
        item.h(paint3);
        android.graphics.Paint paint4 = this.j;
        float value11 = paint4.getStrokeWidth();
        float value12 = (value11 + 0.5f);
        int value13 = (int) value12;
        float value14 = (float) value13;
        float value15 = (value14 / 2.0f);
        float value16 = (value15 + 0.5f);
        int value17 = (int) value16;
        if (value2 <= 0) {
            int value18 = canvas.getWidth();
            int value19 = (value - value18);
            android.graphics.Rect rect = this.i;
            int value20 = (value10 - value17);
            int value21 = (value10 + value17);
            rect.set(value19, value20, value, value21);
            android.graphics.Rect rect2 = this.i;
            android.graphics.Paint paint5 = this.j;
            canvas.drawRect(rect2, paint5);
            return;
        }
        int value22 = canvas.getWidth();
        android.graphics.Rect rect3 = this.i;
        int value23 = (value10 - value17);
        int value24 = (value10 + value17);
        rect3.set(value, value23, value22, value24);
        android.graphics.Rect rect4 = this.i;
        android.graphics.Paint paint6 = this.j;
        canvas.drawRect(rect4, paint6);
    }

    public int getLeadingMargin(boolean flag) {
        return 0;
    }
}
