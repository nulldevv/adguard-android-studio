package androidx.appcompat.app;

/** AppCompatDelegateImpl.java */
class AppCompatDelegateImpl$Api24Impl {
    private AppCompatDelegateImpl$Api24Impl() {}

    public static void generateConfigDelta_locale(android.content.res.Configuration configuration, android.content.res.Configuration configuration2, android.content.res.Configuration configuration3) {
        android.os.LocaleList localeList = configuration.getLocales();
        android.os.LocaleList localeList2 = configuration2.getLocales();
        boolean flag = localeList.equals((Object) localeList2);
        if (flag) {
            return;
        }
        configuration3.setLocales(localeList2);
        java.util.Locale locale = configuration2.locale;
        configuration3.locale = locale;
    }

    public static androidx.core.os.LocaleListCompat getLocales(android.content.res.Configuration configuration) {
        android.os.LocaleList localeList = configuration.getLocales();
        String text = localeList.toLanguageTags();
        return androidx.core.os.LocaleListCompat.forLanguageTags(text);
    }

    public static void setDefaultLocales(androidx.core.os.LocaleListCompat localeListCompat) {
        String text = localeListCompat.toLanguageTags();
        android.os.LocaleList localeList = android.os.LocaleList.forLanguageTags(text);
        android.os.LocaleList.setDefault(localeList);
    }

    public static void setLocales(android.content.res.Configuration configuration, androidx.core.os.LocaleListCompat localeListCompat) {
        String text = localeListCompat.toLanguageTags();
        android.os.LocaleList localeList = android.os.LocaleList.forLanguageTags(text);
        configuration.setLocales(localeList);
    }
}
