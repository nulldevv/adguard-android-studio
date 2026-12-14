package androidx.core.os;

/** ConfigurationCompat.java */
public final class ConfigurationCompat {
    private ConfigurationCompat() {}

    public static androidx.core.os.LocaleListCompat getLocales(android.content.res.Configuration configuration) {
        android.os.LocaleList localeList = androidx.core.os.ConfigurationCompat$Api24Impl.getLocales(configuration);
        return androidx.core.os.LocaleListCompat.wrap(localeList);
    }

    public static void setLocales(android.content.res.Configuration configuration, androidx.core.os.LocaleListCompat localeListCompat) {
        androidx.core.os.ConfigurationCompat$Api24Impl.setLocales(configuration, localeListCompat);
    }
}
