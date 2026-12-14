package androidx.core.text;

/** PrecomputedTextCompat.java */
class PrecomputedTextCompat$PrecomputedTextFutureTask$PrecomputedTextCallback implements java.util.concurrent.Callable {
    private androidx.core.text.PrecomputedTextCompat$Params mParams;
    private CharSequence mText;

    public PrecomputedTextCompat$PrecomputedTextFutureTask$PrecomputedTextCallback(androidx.core.text.PrecomputedTextCompat$Params params, CharSequence charSequence) {
        this.mParams = params;
        this.mText = charSequence;
    }

    public androidx.core.text.PrecomputedTextCompat callTyped() {
        CharSequence charSequence = this.mText;
        androidx.core.text.PrecomputedTextCompat$Params params = this.mParams;
        return androidx.core.text.PrecomputedTextCompat.create(charSequence, params);
    }

    public Object call() {
        androidx.core.text.PrecomputedTextCompat precomputedTextCompat = this.callTyped();
        return precomputedTextCompat;
    }
}
