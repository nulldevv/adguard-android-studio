package androidx.core.app;

/** LocaleManagerCompat.java */
class LocaleManagerCompat$Api24Impl {
    private LocaleManagerCompat$Api24Impl() {}

    public static androidx.core.os.LocaleListCompat getLocales(android.content.res.Configuration configuration) {
        android.os.LocaleList localeList = configuration.getLocales();
        String text = localeList.toLanguageTags();
        return androidx.core.os.LocaleListCompat.forLanguageTags(text);
    }
}
