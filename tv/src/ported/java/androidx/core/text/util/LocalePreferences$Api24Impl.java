package androidx.core.text.util;

/** LocalePreferences.java */
class LocalePreferences$Api24Impl {
    private LocalePreferences$Api24Impl() {}

    public static String getCalendarType(java.util.Locale locale) {
        android.icu.util.Calendar calendar = android.icu.util.Calendar.getInstance(locale);
        return calendar.getType();
    }

    public static java.util.Locale getDefaultLocale() {
        java.util.Locale.Category category = java.util.Locale.Category.FORMAT;
        return java.util.Locale.getDefault(category);
    }
}
