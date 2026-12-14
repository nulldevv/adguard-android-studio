package I6;

/** CodeBlockSpan.java */
public class c extends android.text.style.MetricAffectingSpan implements android.text.style.LeadingMarginSpan {
    public final G6.c e;
    public final android.graphics.Rect i;
    public final android.graphics.Paint j;

    public c(G6.c item) {
        super();
        android.graphics.Rect rect = I6.g.b();
        this.i = rect;
        android.graphics.Paint paint = I6.g.a();
        this.j = paint;
        this.e = item;
    }

    public final void a(android.text.TextPaint textPaint) {
        G6.c item = this.e;
        item.b((android.graphics.Paint) textPaint);
    }

    public void drawLeadingMargin(android.graphics.Canvas canvas, android.graphics.Paint paint, int value, int value2, int value3, int value4, int value5, CharSequence charSequence, int value6, int value7, boolean flag, android.text.Layout layout) {
        android.graphics.Paint paint2 = this.j;
        android.graphics.Paint.Style style = android.graphics.Paint.Style.FILL;
        paint2.setStyle(style);
        android.graphics.Paint paint3 = this.j;
        G6.c item = this.e;
        int value8 = item.n(paint);
        paint3.setColor(value8);
        if (value2 <= 0) {
            int value9 = canvas.getWidth();
            int value10 = (value - value9);
            android.graphics.Rect rect = this.i;
            rect.set(value10, value3, value, value5);
            android.graphics.Rect rect2 = this.i;
            android.graphics.Paint paint4 = this.j;
            canvas.drawRect(rect2, paint4);
            return;
        }
        int value11 = canvas.getWidth();
        android.graphics.Rect rect3 = this.i;
        rect3.set(value, value3, value11, value5);
        android.graphics.Rect rect4 = this.i;
        android.graphics.Paint paint5 = this.j;
        canvas.drawRect(rect4, paint5);
    }

    public int getLeadingMargin(boolean flag) {
        G6.c item = this.e;
        return item.o();
    }

    public void updateDrawState(android.text.TextPaint textPaint) {
        this.a(textPaint);
    }

    public void updateMeasureState(android.text.TextPaint textPaint) {
        this.a(textPaint);
    }
}
