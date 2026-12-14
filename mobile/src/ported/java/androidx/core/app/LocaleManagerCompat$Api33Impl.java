package androidx.core.app;

/** LocaleManagerCompat.java */
class LocaleManagerCompat$Api33Impl {
    private LocaleManagerCompat$Api33Impl() {}

    public static android.os.LocaleList localeManagerGetApplicationLocales(Object object) {
        android.app.LocaleManager localeManager = (android.app.LocaleManager) object;
        return localeManager.getApplicationLocales();
    }

    public static android.os.LocaleList localeManagerGetSystemLocales(Object object) {
        android.app.LocaleManager localeManager = (android.app.LocaleManager) object;
        return localeManager.getSystemLocales();
    }
}
