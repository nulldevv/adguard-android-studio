package androidx.core.text.util;

/** LocalePreferences.java */
public final class LocalePreferences {
    private static final String TAG = "LocalePreferences";
    private static final String[] WEATHER_FAHRENHEIT_COUNTRIES;

    static {
        String[] array = new String[] {"BS", "BZ", "KY", "PR", "PW", "US"};
        WEATHER_FAHRENHEIT_COUNTRIES = array;
    }

    private LocalePreferences() {}

    private static String getBaseFirstDayOfWeek(java.util.Locale locale) {
        java.util.Calendar calendar = java.util.Calendar.getInstance(locale);
        int value = calendar.getFirstDayOfWeek();
        return androidx.core.text.util.LocalePreferences.getStringOfFirstDayOfWeek(value);
    }

    private static String getBaseHourCycle(java.util.Locale locale) {
        String text = android.text.format.DateFormat.getBestDateTimePattern(locale, "jm");
        boolean flag = text.contains((CharSequence) "H");
        if (!flag) {
            return "h12";
        }
        return "h23";
    }

    public static String getCalendarType() {
        return androidx.core.text.util.LocalePreferences.getCalendarType(true);
    }

    public static String getCalendarType(java.util.Locale locale) {
        return androidx.core.text.util.LocalePreferences.getCalendarType(locale, true);
    }

    public static String getCalendarType(java.util.Locale locale, boolean flag) {
        String text = androidx.core.text.util.LocalePreferences.getUnicodeLocaleType("ca", "", locale, flag);
        if (text == null) {
            return androidx.core.text.util.LocalePreferences$Api24Impl.getCalendarType(locale);
        }
        return text;
    }

    public static String getCalendarType(boolean flag) {
        java.util.Locale locale = androidx.core.text.util.LocalePreferences$Api24Impl.getDefaultLocale();
        return androidx.core.text.util.LocalePreferences.getCalendarType(locale, flag);
    }

    private static java.util.Locale getDefaultLocale() {
        return java.util.Locale.getDefault();
    }

    public static String getFirstDayOfWeek() {
        return androidx.core.text.util.LocalePreferences.getFirstDayOfWeek(true);
    }

    public static String getFirstDayOfWeek(java.util.Locale locale) {
        return androidx.core.text.util.LocalePreferences.getFirstDayOfWeek(locale, true);
    }

    public static String getFirstDayOfWeek(java.util.Locale locale, boolean flag) {
        String text = androidx.core.text.util.LocalePreferences.getUnicodeLocaleType("fw", "", locale, flag);
        if (text == null) {
            return androidx.core.text.util.LocalePreferences.getBaseFirstDayOfWeek(locale);
        }
        return text;
    }

    public static String getFirstDayOfWeek(boolean flag) {
        java.util.Locale locale = androidx.core.text.util.LocalePreferences$Api24Impl.getDefaultLocale();
        return androidx.core.text.util.LocalePreferences.getFirstDayOfWeek(locale, flag);
    }

    public static String getHourCycle() {
        return androidx.core.text.util.LocalePreferences.getHourCycle(true);
    }

    public static String getHourCycle(java.util.Locale locale) {
        return androidx.core.text.util.LocalePreferences.getHourCycle(locale, true);
    }

    public static String getHourCycle(java.util.Locale locale, boolean flag) {
        String text = androidx.core.text.util.LocalePreferences.getUnicodeLocaleType("hc", "", locale, flag);
        if (text == null) {
            int value = android.os.Build.VERSION.SDK_INT;
            if (value < 33) {
                return androidx.core.text.util.LocalePreferences.getBaseHourCycle(locale);
            }
            return androidx.core.text.util.LocalePreferences$Api33Impl.getHourCycle(locale);
        }
        return text;
    }

    public static String getHourCycle(boolean flag) {
        java.util.Locale locale = androidx.core.text.util.LocalePreferences$Api24Impl.getDefaultLocale();
        return androidx.core.text.util.LocalePreferences.getHourCycle(locale, flag);
    }

    private static String getStringOfFirstDayOfWeek(int value) {
        String[] array = new String[] {"sun", "mon", "tue", "wed", "thu", "fri", "sat"};
        if (value < 1) {
            return "";
        }
        if (value > 7) {
            return "";
        }
        int value2 = (value - 1);
        String text = array[value2];
        return text;
    }

    private static String getTemperatureHardCoded(java.util.Locale locale) {
        String[] array = androidx.core.text.util.LocalePreferences.WEATHER_FAHRENHEIT_COUNTRIES;
        String text = locale.getCountry();
        int value = java.util.Arrays.binarySearch((Object[]) array, (Object) text);
        if (value < 0) {
            return "celsius";
        }
        return "fahrenhe";
    }

    public static String getTemperatureUnit() {
        return androidx.core.text.util.LocalePreferences.getTemperatureUnit(true);
    }

    public static String getTemperatureUnit(java.util.Locale locale) {
        return androidx.core.text.util.LocalePreferences.getTemperatureUnit(locale, true);
    }

    public static String getTemperatureUnit(java.util.Locale locale, boolean flag) {
        String text = androidx.core.text.util.LocalePreferences.getUnicodeLocaleType("mu", "", locale, flag);
        if (text == null) {
            int value = android.os.Build.VERSION.SDK_INT;
            if (value < 33) {
                return androidx.core.text.util.LocalePreferences.getTemperatureHardCoded(locale);
            }
            return androidx.core.text.util.LocalePreferences$Api33Impl.getResolvedTemperatureUnit(locale);
        }
        return text;
    }

    public static String getTemperatureUnit(boolean flag) {
        java.util.Locale locale = androidx.core.text.util.LocalePreferences$Api24Impl.getDefaultLocale();
        return androidx.core.text.util.LocalePreferences.getTemperatureUnit(locale, flag);
    }

    private static String getUnicodeLocaleType(String text, String text2, java.util.Locale locale, boolean flag) {
        String text3 = locale.getUnicodeLocaleType(text);
        if (text3 == null) {
            if (flag) {
                return null;
            }
            return text2;
        }
        return text3;
    }
}
