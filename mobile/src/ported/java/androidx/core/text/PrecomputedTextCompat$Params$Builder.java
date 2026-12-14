package androidx.core.text;

/** PrecomputedTextCompat.java */
public class PrecomputedTextCompat$Params$Builder {
    private int mBreakStrategy;
    private int mHyphenationFrequency;
    private final android.text.TextPaint mPaint;
    private android.text.TextDirectionHeuristic mTextDir;

    public PrecomputedTextCompat$Params$Builder(android.text.TextPaint textPaint) {
        this.mPaint = textPaint;
        this.mBreakStrategy = 1;
        this.mHyphenationFrequency = 1;
        android.text.TextDirectionHeuristic textDirectionHeuristic = android.text.TextDirectionHeuristics.FIRSTSTRONG_LTR;
        this.mTextDir = textDirectionHeuristic;
    }

    public androidx.core.text.PrecomputedTextCompat$Params build() {
        android.text.TextPaint textPaint = this.mPaint;
        android.text.TextDirectionHeuristic textDirectionHeuristic = this.mTextDir;
        int value = this.mBreakStrategy;
        int value2 = this.mHyphenationFrequency;
        return new androidx.core.text.PrecomputedTextCompat$Params(textPaint, textDirectionHeuristic, value, value2);
    }

    public androidx.core.text.PrecomputedTextCompat$Params$Builder setBreakStrategy(int value) {
        this.mBreakStrategy = value;
        return this;
    }

    public androidx.core.text.PrecomputedTextCompat$Params$Builder setHyphenationFrequency(int value) {
        this.mHyphenationFrequency = value;
        return this;
    }

    public androidx.core.text.PrecomputedTextCompat$Params$Builder setTextDirection(android.text.TextDirectionHeuristic textDirectionHeuristic) {
        this.mTextDir = textDirectionHeuristic;
        return this;
    }
}
