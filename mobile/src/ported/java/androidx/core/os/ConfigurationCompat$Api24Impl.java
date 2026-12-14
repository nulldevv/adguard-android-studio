package androidx.core.os;

/** ConfigurationCompat.java */
class ConfigurationCompat$Api24Impl {
    private ConfigurationCompat$Api24Impl() {}

    public static android.os.LocaleList getLocales(android.content.res.Configuration configuration) {
        return configuration.getLocales();
    }

    public static void setLocales(android.content.res.Configuration configuration, androidx.core.os.LocaleListCompat localeListCompat) {
        Object object = localeListCompat.unwrap();
        android.os.LocaleList localeList = (android.os.LocaleList) object;
        configuration.setLocales(localeList);
    }
}
