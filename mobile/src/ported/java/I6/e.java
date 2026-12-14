package I6;

/** EmphasisSpan.java */
public class e extends android.text.style.MetricAffectingSpan {
    public e() {
        super();
    }

    public void updateDrawState(android.text.TextPaint textPaint) {
        ((android.graphics.Paint) textPaint).setTextSkewX(-0.25f);
    }

    public void updateMeasureState(android.text.TextPaint textPaint) {
        ((android.graphics.Paint) textPaint).setTextSkewX(-0.25f);
    }
}
