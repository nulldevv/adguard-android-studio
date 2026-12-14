package I6;

/** BlockQuoteSpan.java */
public class a implements android.text.style.LeadingMarginSpan {
    public final G6.c e;
    public final android.graphics.Rect i;
    public final android.graphics.Paint j;

    public a(G6.c item) {
        android.graphics.Rect rect = I6.g.b();
        this.i = rect;
        android.graphics.Paint paint = I6.g.a();
        this.j = paint;
        this.e = item;
    }

    public void drawLeadingMargin(android.graphics.Canvas canvas, android.graphics.Paint paint, int value, int value2, int value3, int value4, int value5, CharSequence charSequence, int value6, int value7, boolean flag, android.text.Layout layout) {
        G6.c item = this.e;
        int value8 = item.k();
        android.graphics.Paint paint2 = this.j;
        paint2.set(paint);
        G6.c item2 = this.e;
        android.graphics.Paint paint3 = this.j;
        item2.a(paint3);
        int value9 = (value2 * value8);
        int value10 = (value + value9);
        int value11 = (value9 + value10);
        int value12 = Math.min(value10, value11);
        int value13 = Math.max(value10, value11);
        android.graphics.Rect rect = this.i;
        rect.set(value12, value3, value13, value5);
        android.graphics.Rect rect2 = this.i;
        android.graphics.Paint paint4 = this.j;
        canvas.drawRect(rect2, paint4);
    }

    public int getLeadingMargin(boolean flag) {
        G6.c item = this.e;
        return item.j();
    }
}
