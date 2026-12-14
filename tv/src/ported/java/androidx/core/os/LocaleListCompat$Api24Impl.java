package androidx.core.os;

/** LocaleListCompat.java */
class LocaleListCompat$Api24Impl {
    private LocaleListCompat$Api24Impl() {}

    public static android.os.LocaleList createLocaleList(java.util.Locale[] array) {
        return new android.os.LocaleList(array);
    }

    public static android.os.LocaleList getAdjustedDefault() {
        return android.os.LocaleList.getAdjustedDefault();
    }

    public static android.os.LocaleList getDefault() {
        return android.os.LocaleList.getDefault();
    }
}
