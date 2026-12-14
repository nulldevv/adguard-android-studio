package lowered.com.google.android.material.datepicker;

/** com.google.android.material.datepicker.UtcDates */
public final class UtcDates {
    public static final String UTC = "UTC";
    /** Ljava/util/concurrent/atomic/AtomicReference; */
    public static Object timeSourceRef;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null;
        o0 = api.java.util.concurrent.atomic.AtomicReference.$allocate();
        ((api.java.util.concurrent.atomic.AtomicReference) o0).$init();
        api.com.google.android.material.datepicker.UtcDates.timeSourceRef = o0;
        return;
    }

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        ((api.java.lang.Object) self).$init();
        return;
    }

    /** canonicalYearMonthDay(J)J */
    public static long canonicalYearMonthDay(long arg1) throws Throwable {
        Object o0 = null, oA0 = null;
        o0 = api.com.google.android.material.datepicker.UtcDates.getUtcCalendar();
        ((api.java.util.Calendar) o0).setTimeInMillis(arg1);
        oA0 = api.com.google.android.material.datepicker.UtcDates.getDayCopy(o0);
        arg1 = ((api.java.util.Calendar) oA0).getTimeInMillis();
        return arg1;
    }

    /** findCharactersInDateFormatPattern(Ljava/lang/String;Ljava/lang/String;II)I */
    public static int findCharactersInDateFormatPattern(Object arg1, Object arg2, int arg3, int arg4) throws Throwable {
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg4 < 0) { block = 9; continue; }
                case 1:
                    i0 = ((api.java.lang.String) arg1).length();
                    if (arg4 >= i0) { block = 9; continue; }
                case 2:
                    i0 = ((api.java.lang.String) arg1).charAt(arg4);
                    i0 = ((api.java.lang.String) arg2).indexOf(i0);
                    i1 = -1;
                    if (i0 != i1) { block = 9; continue; }
                case 3:
                    i0 = ((api.java.lang.String) arg1).charAt(arg4);
                    i1 = 39;
                    if (i0 != i1) { block = 8; continue; }
                case 4:
                    arg4 = arg4 + arg3;
                    if (arg4 < 0) { block = 8; continue; }
                case 5:
                    i0 = ((api.java.lang.String) arg1).length();
                    if (arg4 >= i0) { block = 8; continue; }
                case 6:
                    i0 = ((api.java.lang.String) arg1).charAt(arg4);
                    if (i0 == i1) { block = 8; continue; }
                case 7:
                    block = 4; continue;
                case 8:
                    arg4 = arg4 + arg3;
                    block = 0; continue;
                case 9:
                    return arg4;
            }
        }
    }

    /** getAbbrMonthDayFormat(Ljava/util/Locale;)Landroid/icu/text/DateFormat; */
    public static Object getAbbrMonthDayFormat(Object arg1) throws Throwable {
        Object o0 = null;
        o0 = "MMMd";
        arg1 = api.com.google.android.material.datepicker.UtcDates.getAndroidFormat(o0, arg1);
        return arg1;
    }

    /** getAbbrMonthWeekdayDayFormat(Ljava/util/Locale;)Landroid/icu/text/DateFormat; */
    public static Object getAbbrMonthWeekdayDayFormat(Object arg1) throws Throwable {
        Object o0 = null;
        o0 = "MMMEd";
        arg1 = api.com.google.android.material.datepicker.UtcDates.getAndroidFormat(o0, arg1);
        return arg1;
    }

    /** getAndroidFormat(Ljava/lang/String;Ljava/util/Locale;)Landroid/icu/text/DateFormat; */
    public static Object getAndroidFormat(Object arg1, Object arg2) throws Throwable {
        arg1 = api.android.icu.text.DateFormat.getInstanceForSkeleton(arg1, arg2);
        arg2 = api.com.google.android.material.datepicker.UtcDates.getUtcAndroidTimeZone();
        ((api.android.icu.text.DateFormat) arg1).setTimeZone(arg2);
        arg2 = api.android.icu.text.DisplayContext.CAPITALIZATION_FOR_STANDALONE;
        ((api.android.icu.text.DateFormat) arg1).setContext(arg2);
        return arg1;
    }

    /** getDayCopy(Ljava/util/Calendar;)Ljava/util/Calendar; */
    public static Object getDayCopy(Object arg1) throws Throwable {
        Object o0 = null;
        int i1 = 0, i2 = 0, i3 = 0, iA0 = 0;
        arg1 = api.com.google.android.material.datepicker.UtcDates.getUtcCalendarOf(arg1);
        o0 = api.com.google.android.material.datepicker.UtcDates.getUtcCalendar();
        i1 = 1;
        i1 = ((api.java.util.Calendar) arg1).get(i1);
        i2 = 2;
        i2 = ((api.java.util.Calendar) arg1).get(i2);
        i3 = 5;
        iA0 = ((api.java.util.Calendar) arg1).get(i3);
        ((api.java.util.Calendar) o0).set(i1, i2, iA0);
        return o0;
    }

    /** getDefaultTextInputFormat()Ljava/text/SimpleDateFormat; */
    public static Object getDefaultTextInputFormat() throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0;
        i0 = 3;
        o1 = api.java.util.Locale.getDefault();
        o0 = api.java.text.DateFormat.getDateInstance(i0, o1);
        o0 = bridge.Runtime.cast(o0, api.java.text.SimpleDateFormat.class);
        o0 = ((api.java.text.SimpleDateFormat) o0).toPattern();
        o1 = "\\s+";
        o2 = "";
        o0 = ((api.java.lang.String) o0).replaceAll(o1, o2);
        o1 = api.java.text.SimpleDateFormat.$allocate();
        o2 = api.java.util.Locale.getDefault();
        ((api.java.text.SimpleDateFormat) o1).$init(o0, o2);
        o0 = api.com.google.android.material.datepicker.UtcDates.getTimeZone();
        ((api.java.text.DateFormat) o1).setTimeZone(o0);
        i0 = 0;
        o0 = null;
        ((api.java.text.DateFormat) o1).setLenient(i0);
        return o1;
    }

    /** getDefaultTextInputHint(Landroid/content/res/Resources;Ljava/text/SimpleDateFormat;)Ljava/lang/String; */
    public static Object getDefaultTextInputHint(Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg2 = ((api.java.text.SimpleDateFormat) arg2).toPattern();
                    i0 = api.com.google.android.material.R$string.mtrl_picker_text_input_year_abbr;
                    o0 = ((api.android.content.res.Resources) arg1).getString(i0);
                    i1 = api.com.google.android.material.R$string.mtrl_picker_text_input_month_abbr;
                    o1 = ((api.android.content.res.Resources) arg1).getString(i1);
                    i2 = api.com.google.android.material.R$string.mtrl_picker_text_input_day_abbr;
                    arg1 = ((api.android.content.res.Resources) arg1).getString(i2);
                    o2 = "[^y]";
                    o3 = "";
                    o2 = ((api.java.lang.String) arg2).replaceAll(o2, o3);
                    i2 = ((api.java.lang.String) o2).length();
                    i3 = 1;
                    o4 = "y";
                    if (i2 != i3) { block = 2; continue; }
                case 1:
                    o2 = "yyyy";
                    arg2 = ((api.java.lang.String) arg2).replace(o4, o2);
                case 2:
                    o2 = "d";
                    arg1 = ((api.java.lang.String) arg2).replace(o2, arg1);
                    arg2 = "M";
                    arg1 = ((api.java.lang.String) arg1).replace(arg2, o1);
                    arg1 = ((api.java.lang.String) arg1).replace(o4, o0);
                    return arg1;
            }
        }
    }

    /** getFormat(ILjava/util/Locale;)Ljava/text/DateFormat; */
    public static Object getFormat(int arg1, Object arg2) throws Throwable {
        Object oA0 = null;
        oA0 = api.java.text.DateFormat.getDateInstance(arg1, arg2);
        arg2 = api.com.google.android.material.datepicker.UtcDates.getTimeZone();
        ((api.java.text.DateFormat) oA0).setTimeZone(arg2);
        return oA0;
    }

    /** getFullFormat()Ljava/text/DateFormat; */
    public static Object getFullFormat() throws Throwable {
        Object o0 = null;
        o0 = api.java.util.Locale.getDefault();
        o0 = api.com.google.android.material.datepicker.UtcDates.getFullFormat(o0);
        return o0;
    }

    /** getFullFormat(Ljava/util/Locale;)Ljava/text/DateFormat; */
    public static Object getFullFormat$2(Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        i0 = 0;
        o0 = null;
        arg1 = api.com.google.android.material.datepicker.UtcDates.getFormat(i0, arg1);
        return arg1;
    }

    /** getMediumFormat()Ljava/text/DateFormat; */
    public static Object getMediumFormat() throws Throwable {
        Object o0 = null;
        o0 = api.java.util.Locale.getDefault();
        o0 = api.com.google.android.material.datepicker.UtcDates.getMediumFormat(o0);
        return o0;
    }

    /** getMediumFormat(Ljava/util/Locale;)Ljava/text/DateFormat; */
    public static Object getMediumFormat$2(Object arg1) throws Throwable {
        int i0 = 0;
        i0 = 2;
        arg1 = api.com.google.android.material.datepicker.UtcDates.getFormat(i0, arg1);
        return arg1;
    }

    /** getMediumNoYear()Ljava/text/DateFormat; */
    public static Object getMediumNoYear() throws Throwable {
        Object o0 = null;
        o0 = api.java.util.Locale.getDefault();
        o0 = api.com.google.android.material.datepicker.UtcDates.getMediumNoYear(o0);
        return o0;
    }

    /** getMediumNoYear(Ljava/util/Locale;)Ljava/text/DateFormat; */
    public static Object getMediumNoYear$2(Object arg1) throws Throwable {
        Object o0 = null;
        arg1 = api.com.google.android.material.datepicker.UtcDates.getMediumFormat(arg1);
        arg1 = bridge.Runtime.cast(arg1, api.java.text.SimpleDateFormat.class);
        o0 = ((api.java.text.SimpleDateFormat) arg1).toPattern();
        o0 = api.com.google.android.material.datepicker.UtcDates.removeYearFromDateFormatPattern(o0);
        ((api.java.text.SimpleDateFormat) arg1).applyPattern(o0);
        return arg1;
    }

    /** getSimpleFormat(Ljava/lang/String;)Ljava/text/SimpleDateFormat; */
    public static Object getSimpleFormat(Object arg1) throws Throwable {
        Object o0 = null;
        o0 = api.java.util.Locale.getDefault();
        arg1 = api.com.google.android.material.datepicker.UtcDates.getSimpleFormat(arg1, o0);
        return arg1;
    }

    /** getSimpleFormat(Ljava/lang/String;Ljava/util/Locale;)Ljava/text/SimpleDateFormat; */
    public static Object getSimpleFormat$2(Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        o0 = api.java.text.SimpleDateFormat.$allocate();
        ((api.java.text.SimpleDateFormat) o0).$init(arg1, arg2);
        arg1 = api.com.google.android.material.datepicker.UtcDates.getTimeZone();
        ((api.java.text.DateFormat) o0).setTimeZone(arg1);
        return o0;
    }

    /** getTimeSource()Lcom/google/android/material/datepicker/TimeSource; */
    public static Object getTimeSource() throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.com.google.android.material.datepicker.UtcDates.timeSourceRef;
                    o0 = ((api.java.util.concurrent.atomic.AtomicReference) o0).get();
                    o0 = bridge.Runtime.cast(o0, api.com.google.android.material.datepicker.TimeSource.class);
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    o0 = api.com.google.android.material.datepicker.TimeSource.system();
                case 2:
                    return o0;
            }
        }
    }

    /** getTimeZone()Ljava/util/TimeZone; */
    public static Object getTimeZone() throws Throwable {
        Object o0 = null;
        o0 = "UTC";
        o0 = api.java.util.TimeZone.getTimeZone(o0);
        return o0;
    }

    /** getTodayCalendar()Ljava/util/Calendar; */
    public static Object getTodayCalendar() throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i1 = 0, i2 = 0;
        o0 = api.com.google.android.material.datepicker.UtcDates.getTimeSource();
        o0 = ((api.com.google.android.material.datepicker.TimeSource) o0).now();
        i1 = 11;
        i2 = 0;
        o2 = null;
        ((api.java.util.Calendar) o0).set(i1, i2);
        i1 = 12;
        ((api.java.util.Calendar) o0).set(i1, i2);
        i1 = 13;
        ((api.java.util.Calendar) o0).set(i1, i2);
        i1 = 14;
        ((api.java.util.Calendar) o0).set(i1, i2);
        o1 = api.com.google.android.material.datepicker.UtcDates.getTimeZone();
        ((api.java.util.Calendar) o0).setTimeZone(o1);
        return o0;
    }

    /** getUtcAndroidTimeZone()Landroid/icu/util/TimeZone; */
    public static Object getUtcAndroidTimeZone() throws Throwable {
        Object o0 = null;
        o0 = "UTC";
        o0 = api.android.icu.util.TimeZone.getTimeZone(o0);
        return o0;
    }

    /** getUtcCalendar()Ljava/util/Calendar; */
    public static Object getUtcCalendar() throws Throwable {
        Object o0 = null;
        int i0 = 0;
        i0 = 0;
        o0 = null;
        o0 = api.com.google.android.material.datepicker.UtcDates.getUtcCalendarOf(o0);
        return o0;
    }

    /** getUtcCalendarOf(Ljava/util/Calendar;)Ljava/util/Calendar; */
    public static Object getUtcCalendarOf(Object arg1) throws Throwable {
        Object o0 = null;
        long l1 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.com.google.android.material.datepicker.UtcDates.getTimeZone();
                    o0 = api.java.util.Calendar.getInstance$2(o0);
                    if (arg1 != null) { block = 2; continue; }
                case 1:
                    ((api.java.util.Calendar) o0).clear();
                    block = 3; continue;
                case 2:
                    l1 = ((api.java.util.Calendar) arg1).getTimeInMillis();
                    ((api.java.util.Calendar) o0).setTimeInMillis(l1);
                case 3:
                    return o0;
            }
        }
    }

    /** getYearAbbrMonthDayFormat(Ljava/util/Locale;)Landroid/icu/text/DateFormat; */
    public static Object getYearAbbrMonthDayFormat(Object arg1) throws Throwable {
        Object o0 = null;
        o0 = "yMMMd";
        arg1 = api.com.google.android.material.datepicker.UtcDates.getAndroidFormat(o0, arg1);
        return arg1;
    }

    /** getYearAbbrMonthWeekdayDayFormat(Ljava/util/Locale;)Landroid/icu/text/DateFormat; */
    public static Object getYearAbbrMonthWeekdayDayFormat(Object arg1) throws Throwable {
        Object o0 = null;
        o0 = "yMMMEd";
        arg1 = api.com.google.android.material.datepicker.UtcDates.getAndroidFormat(o0, arg1);
        return arg1;
    }

    /** getYearMonthFormat(Ljava/util/Locale;)Landroid/icu/text/DateFormat; */
    public static Object getYearMonthFormat(Object arg1) throws Throwable {
        Object o0 = null;
        o0 = "yMMMM";
        arg1 = api.com.google.android.material.datepicker.UtcDates.getAndroidFormat(o0, arg1);
        return arg1;
    }

    /** removeYearFromDateFormatPattern(Ljava/lang/String;)Ljava/lang/String; */
    public static Object removeYearFromDateFormatPattern(Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o4 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 0;
                    o0 = null;
                    o1 = "yY";
                    i2 = 1;
                    i0 = api.com.google.android.material.datepicker.UtcDates.findCharactersInDateFormatPattern(arg1, o1, i2, i0);
                    i1 = ((api.java.lang.String) arg1).length();
                    if (i0 < i1) { block = 2; continue; }
                case 1:
                    return arg1;
                case 2:
                    o1 = "EMd";
                    i3 = api.com.google.android.material.datepicker.UtcDates.findCharactersInDateFormatPattern(arg1, o1, i2, i0);
                    i4 = ((api.java.lang.String) arg1).length();
                    if (i3 >= i4) { block = 4; continue; }
                case 3:
                    o4 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o4).$init();
                    ((api.java.lang.StringBuilder) o4).append(o1);
                    o1 = ",";
                    ((api.java.lang.StringBuilder) o4).append(o1);
                    o1 = ((api.java.lang.StringBuilder) o4).$toString();
                case 4:
                    i4 = -1;
                    i0 = api.com.google.android.material.datepicker.UtcDates.findCharactersInDateFormatPattern(arg1, o1, i4, i0);
                    i0 = i0 + i2;
                    o0 = ((api.java.lang.String) arg1).substring(i0, i3);
                    o1 = " ";
                    arg1 = ((api.java.lang.String) arg1).replace(o0, o1);
                    arg1 = ((api.java.lang.String) arg1).trim();
                    return arg1;
            }
        }
    }

    /** setTimeSource(Lcom/google/android/material/datepicker/TimeSource;)V */
    public static void setTimeSource(Object arg1) throws Throwable {
        Object o0 = null;
        o0 = api.com.google.android.material.datepicker.UtcDates.timeSourceRef;
        ((api.java.util.concurrent.atomic.AtomicReference) o0).set(arg1);
        return;
    }
}
