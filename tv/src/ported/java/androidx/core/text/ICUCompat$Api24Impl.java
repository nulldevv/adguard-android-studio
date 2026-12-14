package androidx.core.text;

/** ICUCompat.java */
class ICUCompat$Api24Impl {
    private ICUCompat$Api24Impl() {}

    public static android.icu.util.ULocale addLikelySubtags(Object object) {
        android.icu.util.ULocale uLocale = (android.icu.util.ULocale) object;
        return android.icu.util.ULocale.addLikelySubtags(uLocale);
    }

    public static android.icu.util.ULocale forLocale(java.util.Locale locale) {
        return android.icu.util.ULocale.forLocale(locale);
    }

    public static String getScript(Object object) {
        android.icu.util.ULocale uLocale = (android.icu.util.ULocale) object;
        return uLocale.getScript();
    }
}
