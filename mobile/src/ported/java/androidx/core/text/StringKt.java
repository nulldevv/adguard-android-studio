package androidx.core.text;

/** String.kt */
public final class StringKt {
    private StringKt() {}

    public static final String htmlEncode(String text) {
        return android.text.TextUtils.htmlEncode(text);
    }
}
