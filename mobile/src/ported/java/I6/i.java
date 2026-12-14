package I6;

/** StrongEmphasisSpan.java */
public class i extends android.text.style.MetricAffectingSpan {
    public i() {
        super();
    }

    public void updateDrawState(android.text.TextPaint textPaint) {
        ((android.graphics.Paint) textPaint).setFakeBoldText(true);
    }

    public void updateMeasureState(android.text.TextPaint textPaint) {
        ((android.graphics.Paint) textPaint).setFakeBoldText(true);
    }
}
