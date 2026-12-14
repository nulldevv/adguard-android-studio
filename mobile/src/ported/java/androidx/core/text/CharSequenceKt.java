package androidx.core.text;

/** CharSequence.kt */
public final class CharSequenceKt {
    private CharSequenceKt() {}

    public static final boolean isDigitsOnly(CharSequence charSequence) {
        return android.text.TextUtils.isDigitsOnly(charSequence);
    }

    public static final int trimmedLength(CharSequence charSequence) {
        return android.text.TextUtils.getTrimmedLength(charSequence);
    }
}
