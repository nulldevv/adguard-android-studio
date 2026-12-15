package com.google.android.material.datepicker;

import android.content.res.Resources;
import android.icu.text.DateFormat;
import android.icu.text.DisplayContext;
import com.google.android.material.R.string;
import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Locale;
import java.util.TimeZone;
import java.util.concurrent.atomic.AtomicReference;

class UtcDates {
    static final String UTC = "UTC";
    static AtomicReference timeSourceRef = new AtomicReference();

    private UtcDates() {
    }

    public static long canonicalYearMonthDay(long number) {
        Calendar calendar = getUtcCalendar();
        calendar.setTimeInMillis(number);
        return getDayCopy(calendar).getTimeInMillis();
    }

    private static int findCharactersInDateFormatPattern(String text, String text2, int number, int number2) {
        while (number2 >= 0 && number2 < text.length() && text2.indexOf(text.charAt(number2)) == -1) {
            int number3 = number2;
            if (text.charAt(number2) == '\'') {
                do {
                    number2 += number;
                    number3 = number2;
                    if (number2 < 0) {
                        break;
                    }

                    number3 = number2;
                    if (number2 >= text.length()) {
                        break;
                    }

                    number3 = number2;
                } while (text.charAt(number2) != '\'');
            }

            number2 = number3 + number;
        }

        return number2;
    }

    public static DateFormat getAbbrMonthDayFormat(Locale locale) {
        return getAndroidFormat("MMMd", locale);
    }

    public static DateFormat getAbbrMonthWeekdayDayFormat(Locale locale) {
        return getAndroidFormat("MMMEd", locale);
    }

    private static DateFormat getAndroidFormat(String text, Locale locale) {
        DateFormat instanceForSkeleton = DateFormat.getInstanceForSkeleton(text, locale);
        instanceForSkeleton.setTimeZone(getUtcAndroidTimeZone());
        instanceForSkeleton.setContext(DisplayContext.CAPITALIZATION_FOR_STANDALONE);
        return instanceForSkeleton;
    }

    public static Calendar getDayCopy(Calendar calendar) {
        Calendar calendar2 = getUtcCalendarOf(calendar);
        calendar = getUtcCalendar();
        calendar.set(calendar2.get(1), calendar2.get(2), calendar2.get(5));
        return calendar;
    }

    public static SimpleDateFormat getDefaultTextInputFormat() {
        SimpleDateFormat simpleDateFormat = new SimpleDateFormat(
            ((SimpleDateFormat)java.text.DateFormat.getDateInstance(3, Locale.getDefault())).toPattern().replaceAll("\\s+", ""), Locale.getDefault()
        );
        simpleDateFormat.setTimeZone(getTimeZone());
        simpleDateFormat.setLenient(false);
        return simpleDateFormat;
    }

    public static String getDefaultTextInputHint(Resources resources, SimpleDateFormat simpleDateFormat) {
        String text = simpleDateFormat.toPattern();
        String string2 = resources.getString(string.mtrl_picker_text_input_year_abbr);
        String string3 = resources.getString(string.mtrl_picker_text_input_month_abbr);
        String string4 = resources.getString(string.mtrl_picker_text_input_day_abbr);
        String text2 = text;
        if (text.replaceAll("[^y]", "").length() == 1) {
            text2 = text.replace("y", "yyyy");
        }

        return text2.replace("d", string4).replace("M", string3).replace("y", string2);
    }

    private static java.text.DateFormat getFormat(int number, Locale locale) {
        java.text.DateFormat dateInstance = java.text.DateFormat.getDateInstance(number, locale);
        dateInstance.setTimeZone(getTimeZone());
        return dateInstance;
    }

    public static java.text.DateFormat getFullFormat() {
        return getFullFormat(Locale.getDefault());
    }

    public static java.text.DateFormat getFullFormat(Locale locale) {
        return getFormat(0, locale);
    }

    public static java.text.DateFormat getMediumFormat() {
        return getMediumFormat(Locale.getDefault());
    }

    public static java.text.DateFormat getMediumFormat(Locale locale) {
        return getFormat(2, locale);
    }

    public static java.text.DateFormat getMediumNoYear() {
        return getMediumNoYear(Locale.getDefault());
    }

    public static java.text.DateFormat getMediumNoYear(Locale locale) {
        SimpleDateFormat simpleDateFormat = (SimpleDateFormat)getMediumFormat(locale);
        simpleDateFormat.applyPattern(removeYearFromDateFormatPattern(simpleDateFormat.toPattern()));
        return simpleDateFormat;
    }

    public static SimpleDateFormat getSimpleFormat(String text) {
        return getSimpleFormat(text, Locale.getDefault());
    }

    private static SimpleDateFormat getSimpleFormat(String text, Locale locale) {
        SimpleDateFormat simpleDateFormat = new SimpleDateFormat(text, locale);
        simpleDateFormat.setTimeZone(getTimeZone());
        return simpleDateFormat;
    }

    public static TimeSource getTimeSource() {
        TimeSource timeSource = (TimeSource)timeSourceRef.get();
        TimeSource timeSource2 = timeSource;
        if (timeSource == null) {
            timeSource2 = TimeSource.system();
        }

        return timeSource2;
    }

    private static TimeZone getTimeZone() {
        return TimeZone.getTimeZone("UTC");
    }

    public static Calendar getTodayCalendar() {
        Calendar calendar = getTimeSource().now();
        calendar.set(11, 0);
        calendar.set(12, 0);
        calendar.set(13, 0);
        calendar.set(14, 0);
        calendar.setTimeZone(getTimeZone());
        return calendar;
    }

    private static android.icu.util.TimeZone getUtcAndroidTimeZone() {
        return android.icu.util.TimeZone.getTimeZone("UTC");
    }

    public static Calendar getUtcCalendar() {
        return getUtcCalendarOf(null);
    }

    public static Calendar getUtcCalendarOf(Calendar calendar) {
        Calendar instance = Calendar.getInstance(getTimeZone());
        if (calendar == null) {
            instance.clear();
        } else {
            instance.setTimeInMillis(calendar.getTimeInMillis());
        }

        return instance;
    }

    public static DateFormat getYearAbbrMonthDayFormat(Locale locale) {
        return getAndroidFormat("yMMMd", locale);
    }

    public static DateFormat getYearAbbrMonthWeekdayDayFormat(Locale locale) {
        return getAndroidFormat("yMMMEd", locale);
    }

    public static DateFormat getYearMonthFormat(Locale locale) {
        return getAndroidFormat("yMMMM", locale);
    }

    private static String removeYearFromDateFormatPattern(String text) {
        int number = findCharactersInDateFormatPattern(text, "yY", 1, 0);
        if (number >= text.length()) {
            return text;
        } else {
            String text2 = "EMd";
            int number2 = findCharactersInDateFormatPattern(text, "EMd", 1, number);
            if (number2 < text.length()) {
                StringBuilder builder = new StringBuilder();
                builder.append("EMd");
                builder.append(",");
                text2 = builder.toString();
            }

            return text.replace(text.substring(findCharactersInDateFormatPattern(text, text2, -1, number) + 1, number2), " ").trim();
        }
    }

    public static void setTimeSource(TimeSource timeSource) {
        timeSourceRef.set(timeSource);
    }
}
