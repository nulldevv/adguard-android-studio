package androidx.emoji2.text;

/** UnprecomputeTextOnModificationSpannable.java */
class UnprecomputeTextOnModificationSpannable$PrecomputedTextDetector {
    public UnprecomputeTextOnModificationSpannable$PrecomputedTextDetector() {}

    public boolean isPrecomputedText(CharSequence charSequence) {
        return charSequence instanceof androidx.core.text.PrecomputedTextCompat;
    }
}
