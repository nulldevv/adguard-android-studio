package androidx.core.text.util;

/** LocalePreferences.java */
class LocalePreferences$Api33Impl {
    private LocalePreferences$Api33Impl() {}

    public static String getHourCycle(java.util.Locale locale) {
        android.icu.text.DateTimePatternGenerator dateTimePatternGenerator = android.icu.text.DateTimePatternGenerator.getInstance(locale);
        android.icu.text.DateFormat.HourCycle hourCycle = dateTimePatternGenerator.getDefaultHourCycle();
        return androidx.core.text.util.LocalePreferences$Api33Impl.getHourCycleType(hourCycle);
    }

    private static String getHourCycleType(android.icu.text.DateFormat.HourCycle hourCycle) {
        int[] array = androidx.core.text.util.LocalePreferences$1.$SwitchMap$android$icu$text$DateFormat$HourCycle;
        int value = hourCycle.ordinal();
        int value2 = array[value];
        if (value2 == 1) {
            return "h11";
        }
        if (value2 == 2) {
            return "h12";
        }
        if (value2 == 3) {
            return "h23";
        }
        if (value2 == 4) {
            return "h24";
        }
        return "";
    }

    public static String getResolvedTemperatureUnit(java.util.Locale locale) {
        android.icu.number.UnlocalizedNumberFormatter unlocalizedNumberFormatter = android.icu.number.NumberFormatter.with();
        android.icu.number.NumberFormatterSettings numberFormatterSettings = unlocalizedNumberFormatter.usage("weather");
        android.icu.number.UnlocalizedNumberFormatter unlocalizedNumberFormatter2 = (android.icu.number.UnlocalizedNumberFormatter) numberFormatterSettings;
        android.icu.util.MeasureUnit measureUnit = android.icu.util.MeasureUnit.CELSIUS;
        android.icu.number.NumberFormatterSettings numberFormatterSettings2 = unlocalizedNumberFormatter2.unit(measureUnit);
        android.icu.number.UnlocalizedNumberFormatter unlocalizedNumberFormatter3 = (android.icu.number.UnlocalizedNumberFormatter) numberFormatterSettings2;
        android.icu.number.LocalizedNumberFormatter localizedNumberFormatter = unlocalizedNumberFormatter3.locale(locale);
        android.icu.number.FormattedNumber formattedNumber = localizedNumberFormatter.format(1L);
        android.icu.util.MeasureUnit measureUnit2 = formattedNumber.getOutputUnit();
        String text = measureUnit2.getIdentifier();
        boolean flag = text.startsWith("fahrenhe");
        if (!flag) {
            return text;
        }
        return "fahrenhe";
    }
}
