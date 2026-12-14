package androidx.emoji2.text;

/** UnprecomputeTextOnModificationSpannable.java */
class UnprecomputeTextOnModificationSpannable implements android.text.Spannable {
    private android.text.Spannable mDelegate;
    private boolean mSafeToWrite;

    public UnprecomputeTextOnModificationSpannable(android.text.Spannable spannable) {
        this.mSafeToWrite = false;
        this.mDelegate = spannable;
    }

    public UnprecomputeTextOnModificationSpannable(android.text.Spanned spanned) {
        this.mSafeToWrite = false;
        android.text.SpannableString spannableString = new android.text.SpannableString((CharSequence) spanned);
        this.mDelegate = spannableString;
    }

    public UnprecomputeTextOnModificationSpannable(CharSequence charSequence) {
        this.mSafeToWrite = false;
        android.text.SpannableString spannableString = new android.text.SpannableString(charSequence);
        this.mDelegate = spannableString;
    }

    private void ensureSafeWrites() {
        android.text.Spannable spannable = this.mDelegate;
        boolean flag = this.mSafeToWrite;
        if (flag) {
            this.mSafeToWrite = true;
            return;
        }
        androidx.emoji2.text.UnprecomputeTextOnModificationSpannable$PrecomputedTextDetector precomputedTextDetector = androidx.emoji2.text.UnprecomputeTextOnModificationSpannable.precomputedTextDetector();
        boolean flag2 = precomputedTextDetector.isPrecomputedText((CharSequence) spannable);
        if (!flag2) {
            this.mSafeToWrite = true;
            return;
        }
        android.text.SpannableString spannableString = new android.text.SpannableString((CharSequence) spannable);
        this.mDelegate = spannableString;
        this.mSafeToWrite = true;
    }

    public static androidx.emoji2.text.UnprecomputeTextOnModificationSpannable$PrecomputedTextDetector precomputedTextDetector() {
        androidx.emoji2.text.UnprecomputeTextOnModificationSpannable$PrecomputedTextDetector_28 precomputedTextDetector_28 = new androidx.emoji2.text.UnprecomputeTextOnModificationSpannable$PrecomputedTextDetector_28();
        return precomputedTextDetector_28;
    }

    public char charAt(int value) {
        android.text.Spannable spannable = this.mDelegate;
        return ((CharSequence) spannable).charAt(value);
    }

    public java.util.stream.IntStream chars() {
        android.text.Spannable spannable = this.mDelegate;
        return androidx.emoji2.text.UnprecomputeTextOnModificationSpannable$CharSequenceHelper_API24.chars((CharSequence) spannable);
    }

    public java.util.stream.IntStream codePoints() {
        android.text.Spannable spannable = this.mDelegate;
        return androidx.emoji2.text.UnprecomputeTextOnModificationSpannable$CharSequenceHelper_API24.codePoints((CharSequence) spannable);
    }

    public int getSpanEnd(Object object) {
        android.text.Spannable spannable = this.mDelegate;
        return ((android.text.Spanned) spannable).getSpanEnd(object);
    }

    public int getSpanFlags(Object object) {
        android.text.Spannable spannable = this.mDelegate;
        return ((android.text.Spanned) spannable).getSpanFlags(object);
    }

    public int getSpanStart(Object object) {
        android.text.Spannable spannable = this.mDelegate;
        return ((android.text.Spanned) spannable).getSpanStart(object);
    }

    public Object[] getSpans(int value, int value2, Class type) {
        android.text.Spannable spannable = this.mDelegate;
        return ((android.text.Spanned) spannable).getSpans(value, value2, type);
    }

    public android.text.Spannable getUnwrappedSpannable() {
        return this.mDelegate;
    }

    public int length() {
        android.text.Spannable spannable = this.mDelegate;
        return ((CharSequence) spannable).length();
    }

    public int nextSpanTransition(int value, int value2, Class type) {
        android.text.Spannable spannable = this.mDelegate;
        return ((android.text.Spanned) spannable).nextSpanTransition(value, value2, type);
    }

    public void removeSpan(Object object) {
        this.ensureSafeWrites();
        android.text.Spannable spannable = this.mDelegate;
        spannable.removeSpan(object);
    }

    public void setSpan(Object object, int value, int value2, int value3) {
        this.ensureSafeWrites();
        android.text.Spannable spannable = this.mDelegate;
        spannable.setSpan(object, value, value2, value3);
    }

    public CharSequence subSequence(int value, int value2) {
        android.text.Spannable spannable = this.mDelegate;
        return ((CharSequence) spannable).subSequence(value, value2);
    }

    public String toString() {
        android.text.Spannable spannable = this.mDelegate;
        return spannable.toString();
    }
}
