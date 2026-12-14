package androidx.core.text;

/** Locale.kt */
public final class LocaleKt {
    private LocaleKt() {}

    public static final int getLayoutDirection(java.util.Locale locale) {
        return android.text.TextUtils.getLayoutDirectionFromLocale(locale);
    }
}
