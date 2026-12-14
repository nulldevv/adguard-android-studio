package I6;

/** CodeSpan.java */
public class d extends android.text.style.MetricAffectingSpan {
    public final G6.c e;

    public d(G6.c item) {
        super();
        this.e = item;
    }

    public final void a(android.text.TextPaint textPaint) {
        G6.c item = this.e;
        item.c((android.graphics.Paint) textPaint);
    }

    public void updateDrawState(android.text.TextPaint textPaint) {
        this.a(textPaint);
        G6.c item = this.e;
        int value = item.m((android.graphics.Paint) textPaint);
        textPaint.bgColor = value;
    }

    public void updateMeasureState(android.text.TextPaint textPaint) {
        this.a(textPaint);
    }
}
