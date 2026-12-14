package androidx.appcompat.app;

/** AppCompatDelegate.java */
class AppCompatDelegate$Api33Impl {
    private AppCompatDelegate$Api33Impl() {}

    public static android.os.LocaleList localeManagerGetApplicationLocales(Object object) {
        android.app.LocaleManager localeManager = (android.app.LocaleManager) object;
        return localeManager.getApplicationLocales();
    }

    public static void localeManagerSetApplicationLocales(Object object, android.os.LocaleList localeList) {
        android.app.LocaleManager localeManager = (android.app.LocaleManager) object;
        localeManager.setApplicationLocales(localeList);
    }
}
