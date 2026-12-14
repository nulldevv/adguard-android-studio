package androidx.core.app;

/** LocaleManagerCompat.java */
public final class LocaleManagerCompat {
    private LocaleManagerCompat() {}

    public static androidx.core.os.LocaleListCompat getApplicationLocales(android.content.Context context) {
        int value = android.os.Build.VERSION.SDK_INT;
        if (value < 33) {
            String text = androidx.core.app.AppLocalesStorageHelper.readLocales(context);
            return androidx.core.os.LocaleListCompat.forLanguageTags(text);
        }
        Object object = androidx.core.app.LocaleManagerCompat.getLocaleManagerForApplication(context);
        if (object == null) {
            return androidx.core.os.LocaleListCompat.getEmptyLocaleList();
        }
        android.os.LocaleList localeList = androidx.core.app.LocaleManagerCompat$Api33Impl.localeManagerGetApplicationLocales(object);
        return androidx.core.os.LocaleListCompat.wrap(localeList);
    }

    public static androidx.core.os.LocaleListCompat getConfigurationLocales(android.content.res.Configuration configuration) {
        return androidx.core.app.LocaleManagerCompat$Api24Impl.getLocales(configuration);
    }

    private static Object getLocaleManagerForApplication(android.content.Context context) {
        return context.getSystemService("locale");
    }

    public static androidx.core.os.LocaleListCompat getSystemLocales(android.content.Context context) {
        androidx.core.os.LocaleListCompat localeListCompat = androidx.core.os.LocaleListCompat.getEmptyLocaleList();
        int value = android.os.Build.VERSION.SDK_INT;
        if (value < 33) {
            android.content.res.Resources resources = android.content.res.Resources.getSystem();
            android.content.res.Configuration configuration = resources.getConfiguration();
            return androidx.core.app.LocaleManagerCompat.getConfigurationLocales(configuration);
        }
        Object object = androidx.core.app.LocaleManagerCompat.getLocaleManagerForApplication(context);
        if (object == null) {
            return localeListCompat;
        }
        android.os.LocaleList localeList = androidx.core.app.LocaleManagerCompat$Api33Impl.localeManagerGetSystemLocales(object);
        androidx.core.os.LocaleListCompat localeListCompat2 = androidx.core.os.LocaleListCompat.wrap(localeList);
        return localeListCompat2;
    }
}
