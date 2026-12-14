package androidx.core.text;

/** TextUtilsCompat.java */
public final class TextUtilsCompat {
    private TextUtilsCompat() {}

    public static int getLayoutDirectionFromLocale(java.util.Locale locale) {
        return android.text.TextUtils.getLayoutDirectionFromLocale(locale);
    }

    public static String htmlEncode(String text) {
        return android.text.TextUtils.htmlEncode(text);
    }
}
