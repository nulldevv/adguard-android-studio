package androidx.emoji2.text;

/** UnprecomputeTextOnModificationSpannable.java */
class UnprecomputeTextOnModificationSpannable$PrecomputedTextDetector_28 extends androidx.emoji2.text.UnprecomputeTextOnModificationSpannable$PrecomputedTextDetector {
    public UnprecomputeTextOnModificationSpannable$PrecomputedTextDetector_28() {
        super();
    }

    public boolean isPrecomputedText(CharSequence charSequence) {
        boolean flag = charSequence instanceof android.text.PrecomputedText;
        if (flag) {
            return true;
        }
        boolean flag2 = charSequence instanceof androidx.core.text.PrecomputedTextCompat;
        if (!flag2) {
            return false;
        }
        return true;
    }
}
