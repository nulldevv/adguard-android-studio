package lowered.com.fasterxml.jackson.databind.util;

/** StdDateFormat.java (com.fasterxml.jackson.databind.util.StdDateFormat) */
public final class StdDateFormat {
    /** [Ljava/lang/String; */
    public static String[] ALL_FORMATS;
    /** Ljava/util/Calendar; */
    public static Object CALENDAR;
    /** Ljava/text/DateFormat; */
    public static Object DATE_FORMAT_RFC1123;
    public static final String DATE_FORMAT_STR_ISO8601 = "yyyy-MM-dd'T'HH:mm:ss.SSSX";
    public static final String DATE_FORMAT_STR_PLAIN = "yyyy-MM-dd";
    public static final String DATE_FORMAT_STR_RFC1123 = "EEE, dd MMM yyyy HH:mm:ss zzz";
    /** Ljava/util/Locale; */
    public static Object DEFAULT_LOCALE;
    /** Ljava/util/TimeZone; */
    public static Object DEFAULT_TIMEZONE;
    /** Ljava/util/regex/Pattern; */
    public static Object PATTERN_ISO8601;
    /** Ljava/util/regex/Pattern; */
    public static Object PATTERN_PLAIN;
    public static final String PATTERN_PLAIN_STR = "\\d\\d\\d\\d[-]\\d\\d[-]\\d\\d";
    /** Lcom/fasterxml/jackson/databind/util/StdDateFormat; */
    public static Object instance;
    /** Ljava/util/Calendar; */
    public transient Object _calendar;
    /** Ljava/text/DateFormat; */
    public transient Object _formatRFC1123;
    /** Ljava/lang/Boolean; */
    public Object _lenient;
    /** Ljava/util/Locale; */
    public Object _locale;
    /** Ljava/util/TimeZone; */
    public transient Object _timezone;
    public boolean _tzSerializedWithColon;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "\\d\\d\\d\\d[-]\\d\\d[-]\\d\\d";
                    o0 = api.java.util.regex.Pattern.compile(o0);
                    api.com.fasterxml.jackson.databind.util.StdDateFormat.PATTERN_PLAIN = o0;
                case 1:
                    try {
                        o0 = "\\d\\d\\d\\d[-]\\d\\d[-]\\d\\d[T]\\d\\d[:]\\d\\d(?:[:]\\d\\d)?(\\.\\d+)?(Z|[+-]\\d\\d(?:[:]?\\d\\d)?)?";
                        o0 = api.java.util.regex.Pattern.compile(o0);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 2:
                    api.com.fasterxml.jackson.databind.util.StdDateFormat.PATTERN_ISO8601 = o0;
                    o0 = "yyyy-MM-dd\'T\'HH:mm:ss.SSS";
                    o1 = "yyyy-MM-dd";
                    o2 = "yyyy-MM-dd\'T\'HH:mm:ss.SSSX";
                    o3 = "EEE, dd MMM yyyy HH:mm:ss zzz";
                    o0 = new api.java.lang.String[] {(api.java.lang.String) o2, (api.java.lang.String) o0, (api.java.lang.String) o3, (api.java.lang.String) o1};
                    api.com.fasterxml.jackson.databind.util.StdDateFormat.ALL_FORMATS = o0;
                    o0 = "UTC";
                    o0 = api.java.util.TimeZone.getTimeZone(o0);
                    api.com.fasterxml.jackson.databind.util.StdDateFormat.DEFAULT_TIMEZONE = o0;
                    o1 = api.java.util.Locale.US;
                    api.com.fasterxml.jackson.databind.util.StdDateFormat.DEFAULT_LOCALE = o1;
                    o2 = api.java.text.SimpleDateFormat.$allocate();
                    ((api.java.text.SimpleDateFormat) o2).$init(o3, o1);
                    api.com.fasterxml.jackson.databind.util.StdDateFormat.DATE_FORMAT_RFC1123 = o2;
                    ((api.java.text.DateFormat) o2).setTimeZone(o0);
                    o2 = api.com.fasterxml.jackson.databind.util.StdDateFormat.$allocate();
                    ((api.com.fasterxml.jackson.databind.util.StdDateFormat) o2).$init();
                    api.com.fasterxml.jackson.databind.util.StdDateFormat.instance = o2;
                    o2 = api.java.util.GregorianCalendar.$allocate();
                    ((api.java.util.GregorianCalendar) o2).$init(o0, o1);
                    api.com.fasterxml.jackson.databind.util.StdDateFormat.CALENDAR = o2;
                    return;
                case 3:
                    o0 = caughtError;
                    o1 = api.java.lang.RuntimeException.$allocate();
                    ((api.java.lang.RuntimeException) o1).$init$2(o0);
                    throw (Throwable) o1;
            }
        }
    }

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        ((api.java.text.DateFormat) self).$init();
        i0 = 1;
        ((api.com.fasterxml.jackson.databind.util.StdDateFormat) self)._tzSerializedWithColon = i0;
        o0 = api.com.fasterxml.jackson.databind.util.StdDateFormat.DEFAULT_LOCALE;
        ((api.com.fasterxml.jackson.databind.util.StdDateFormat) self)._locale = o0;
        return;
    }

    /** <init>(Ljava/util/TimeZone;Ljava/util/Locale;)V */
    public static void initialize$2(Object self, Object arg1, Object arg2) throws Throwable {
        int i0 = 0;
        ((api.java.text.DateFormat) self).$init();
        i0 = 1;
        ((api.com.fasterxml.jackson.databind.util.StdDateFormat) self)._tzSerializedWithColon = i0;
        ((api.com.fasterxml.jackson.databind.util.StdDateFormat) self)._timezone = arg1;
        ((api.com.fasterxml.jackson.databind.util.StdDateFormat) self)._locale = arg2;
        return;
    }

    /** <init>(Ljava/util/TimeZone;Ljava/util/Locale;Ljava/lang/Boolean;)V */
    public static void initialize$3(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        i0 = 0;
        o0 = null;
        ((api.com.fasterxml.jackson.databind.util.StdDateFormat) self).$init(arg1, arg2, arg3, i0);
        return;
    }

    /** <init>(Ljava/util/TimeZone;Ljava/util/Locale;Ljava/lang/Boolean;Z)V */
    public static void initialize$4(Object self, Object arg1, Object arg2, Object arg3, int arg4) throws Throwable {
        ((api.java.text.DateFormat) self).$init();
        ((api.com.fasterxml.jackson.databind.util.StdDateFormat) self)._timezone = arg1;
        ((api.com.fasterxml.jackson.databind.util.StdDateFormat) self)._locale = arg2;
        ((api.com.fasterxml.jackson.databind.util.StdDateFormat) self)._lenient = arg3;
        ((api.com.fasterxml.jackson.databind.util.StdDateFormat) self)._tzSerializedWithColon = arg4;
        return;
    }

    /** _cloneFormat(Ljava/text/DateFormat;Ljava/lang/String;Ljava/util/TimeZone;Ljava/util/Locale;Ljava/lang/Boolean;)Ljava/text/DateFormat; */
    public static Object _cloneFormat(Object arg1, Object arg2, Object arg3, Object arg4, Object arg5) throws Throwable {
        Object o0 = null;
        int i0 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.com.fasterxml.jackson.databind.util.StdDateFormat.DEFAULT_LOCALE;
                    i0 = ((api.java.util.Locale) arg4).$equals(o0);
                    if (i0 != 0) { block = 4; continue; }
                case 1:
                    arg1 = api.java.text.SimpleDateFormat.$allocate();
                    ((api.java.text.SimpleDateFormat) arg1).$init(arg2, arg4);
                    if (arg3 != null) { block = 3; continue; }
                case 2:
                    arg3 = api.com.fasterxml.jackson.databind.util.StdDateFormat.DEFAULT_TIMEZONE;
                case 3:
                    ((api.java.text.DateFormat) arg1).setTimeZone(arg3);
                    block = 6; continue;
                case 4:
                    arg1 = ((api.java.text.DateFormat) arg1).$clone();
                    arg1 = bridge.Runtime.cast(arg1, api.java.text.DateFormat.class);
                    if (arg3 == null) { block = 6; continue; }
                case 5:
                    ((api.java.text.DateFormat) arg1).setTimeZone(arg3);
                case 6:
                    if (arg5 == null) { block = 8; continue; }
                case 7:
                    iA1 = ((api.java.lang.Boolean) arg5).booleanValue();
                    ((api.java.text.DateFormat) arg1).setLenient(iA1);
                case 8:
                    return arg1;
            }
        }
    }

    /** _equals(Ljava/lang/Object;Ljava/lang/Object;)Z */
    public static int _equals(Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        int i0 = 0, iA0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 1;
                    if (arg1 != arg2) { block = 2; continue; }
                case 1:
                    return i0;
                case 2:
                    if (arg1 == null) { block = 5; continue; }
                case 3:
                    iA0 = ((api.java.lang.Object) arg1).$equals(arg2);
                    if (iA0 == 0) { block = 5; continue; }
                case 4:
                    block = 6; continue;
                case 5:
                    i0 = 0;
                    o0 = null;
                case 6:
                    return i0;
            }
        }
    }

    /** _parse2D(Ljava/lang/String;I)I */
    public static int _parse2D(Object arg1, int arg2) throws Throwable {
        int i0 = 0, iA0 = 0;
        i0 = ((api.java.lang.String) arg1).charAt(arg2);
        i0 = i0 + -48;
        i0 = i0 * 10;
        arg2 = arg2 + 1;
        iA0 = ((api.java.lang.String) arg1).charAt(arg2);
        iA0 = iA0 + -48;
        i0 = i0 + iA0;
        return i0;
    }

    /** _parse4D(Ljava/lang/String;I)I */
    public static int _parse4D(Object arg1, int arg2) throws Throwable {
        int i0 = 0, i1 = 0, iA0 = 0;
        i0 = ((api.java.lang.String) arg1).charAt(arg2);
        i0 = i0 + -48;
        i0 = i0 * 1000;
        i1 = arg2 + 1;
        i1 = ((api.java.lang.String) arg1).charAt(i1);
        i1 = i1 + -48;
        i1 = i1 * 100;
        i0 = i0 + i1;
        i1 = arg2 + 2;
        i1 = ((api.java.lang.String) arg1).charAt(i1);
        i1 = i1 + -48;
        i1 = i1 * 10;
        i0 = i0 + i1;
        arg2 = arg2 + 3;
        iA0 = ((api.java.lang.String) arg1).charAt(arg2);
        iA0 = iA0 + -48;
        i0 = i0 + iA0;
        return i0;
    }

    /** _parseDateFromLong(Ljava/lang/String;Ljava/text/ParsePosition;)Ljava/util/Date; */
    public static Object _parseDateFromLong(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null;
        int iA2 = 0;
        long lA1 = 0L;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    try {
                        lA1 = api.com.fasterxml.jackson.core.io.NumberInput.parseLong(arg1);
                    } catch (caught.api.java.lang.NumberFormatException error) {
                        caughtError = error;
                        block = 2; continue;
                    }
                case 1:
                    o0 = api.java.util.Date.$allocate();
                    ((api.java.util.Date) o0).$init(lA1);
                    return o0;
                case 2:
                    o0 = api.java.text.ParseException.$allocate();
                    o1 = "Timestamp value %s out of 64-bit value range";
                    arg1 = new api.java.lang.Object[] {(api.java.lang.Object) arg1};
                    arg1 = api.java.lang.String.format(o1, arg1);
                    iA2 = ((api.java.text.ParsePosition) arg2).getErrorIndex();
                    ((api.java.text.ParseException) o0).$init(arg1, iA2);
                    throw (Throwable) o0;
            }
        }
    }

    /** getDefaultTimeZone()Ljava/util/TimeZone; */
    public static Object getDefaultTimeZone() throws Throwable {
        Object o0 = null;
        o0 = api.com.fasterxml.jackson.databind.util.StdDateFormat.DEFAULT_TIMEZONE;
        return o0;
    }

    /** getISO8601Format(Ljava/util/TimeZone;Ljava/util/Locale;)Ljava/text/DateFormat; */
    public static Object getISO8601Format(Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        arg1 = api.java.text.SimpleDateFormat.$allocate();
        o0 = "yyyy-MM-dd\'T\'HH:mm:ss.SSSX";
        ((api.java.text.SimpleDateFormat) arg1).$init(o0, arg2);
        arg2 = api.com.fasterxml.jackson.databind.util.StdDateFormat.DEFAULT_TIMEZONE;
        ((api.java.text.DateFormat) arg1).setTimeZone(arg2);
        return arg1;
    }

    /** getRFC1123Format(Ljava/util/TimeZone;Ljava/util/Locale;)Ljava/text/DateFormat; */
    public static Object getRFC1123Format(Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i2 = 0;
        o0 = api.com.fasterxml.jackson.databind.util.StdDateFormat.DATE_FORMAT_RFC1123;
        o1 = "EEE, dd MMM yyyy HH:mm:ss zzz";
        i2 = 0;
        o2 = null;
        arg1 = api.com.fasterxml.jackson.databind.util.StdDateFormat._cloneFormat(o0, o1, arg1, arg2, o2);
        return arg1;
    }

    /** pad2(Ljava/lang/StringBuffer;I)V */
    public static void pad2(Object arg1, int arg2) throws Throwable {
        int i0 = 0, i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = arg2 / 10;
                    i1 = 48;
                    if (i0 != 0) { block = 2; continue; }
                case 1:
                    ((api.java.lang.StringBuffer) arg1).append(i1);
                    block = 3; continue;
                case 2:
                    i2 = i0 + 48;
                    i2 = (char) i2;
                    ((api.java.lang.StringBuffer) arg1).append(i2);
                    i0 = i0 * 10;
                    arg2 = arg2 - i0;
                case 3:
                    arg2 = arg2 + i1;
                    arg2 = (char) arg2;
                    ((api.java.lang.StringBuffer) arg1).append(arg2);
                    return;
            }
        }
    }

    /** pad3(Ljava/lang/StringBuffer;I)V */
    public static void pad3(Object arg1, int arg2) throws Throwable {
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = arg2 / 100;
                    if (i0 != 0) { block = 2; continue; }
                case 1:
                    i0 = 48;
                    ((api.java.lang.StringBuffer) arg1).append(i0);
                    block = 3; continue;
                case 2:
                    i1 = i0 + 48;
                    i1 = (char) i1;
                    ((api.java.lang.StringBuffer) arg1).append(i1);
                    i0 = i0 * 100;
                    arg2 = arg2 - i0;
                case 3:
                    api.com.fasterxml.jackson.databind.util.StdDateFormat.pad2(arg1, arg2);
                    return;
            }
        }
    }

    /** pad4(Ljava/lang/StringBuffer;I)V */
    public static void pad4(Object arg1, int arg2) throws Throwable {
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = arg2 / 100;
                    if (i0 != 0) { block = 2; continue; }
                case 1:
                    i0 = 48;
                    ((api.java.lang.StringBuffer) arg1).append(i0);
                    ((api.java.lang.StringBuffer) arg1).append(i0);
                    block = 6; continue;
                case 2:
                    i1 = 99;
                    if (i0 <= i1) { block = 4; continue; }
                case 3:
                    ((api.java.lang.StringBuffer) arg1).append$2(i0);
                    block = 5; continue;
                case 4:
                    api.com.fasterxml.jackson.databind.util.StdDateFormat.pad2(arg1, i0);
                case 5:
                    i0 = i0 * 100;
                    arg2 = arg2 - i0;
                case 6:
                    api.com.fasterxml.jackson.databind.util.StdDateFormat.pad2(arg1, arg2);
                    return;
            }
        }
    }

    /** _clearFormats()V */
    public static void _clearFormats(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        i0 = 0;
        o0 = null;
        ((api.com.fasterxml.jackson.databind.util.StdDateFormat) self)._formatRFC1123 = o0;
        return;
    }

    /** _format(Ljava/util/TimeZone;Ljava/util/Locale;Ljava/util/Date;Ljava/lang/StringBuffer;)V */
    public static void _format(Object self, Object arg1, Object arg2, Object arg3, Object arg4) throws Throwable {
        Object o1 = null;
        int i0 = 0, i1 = 0, i2 = 0, iA1 = 0, iA2 = 0, iA3 = 0;
        long l3 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg2 = ((api.com.fasterxml.jackson.databind.util.StdDateFormat) self)._getCalendar(arg1);
                    ((api.java.util.Calendar) arg2).setTime(arg3);
                    iA3 = 1;
                    i0 = ((api.java.util.Calendar) arg2).get(iA3);
                    i1 = 0;
                    o1 = null;
                    i1 = ((api.java.util.Calendar) arg2).get(i1);
                    i2 = 43;
                    if (i1 != 0) { block = 2; continue; }
                case 1:
                    ((api.com.fasterxml.jackson.databind.util.StdDateFormat) self)._formatBCEYear(arg4, i0);
                    block = 5; continue;
                case 2:
                    i1 = 9999;
                    if (i0 <= i1) { block = 4; continue; }
                case 3:
                    ((api.java.lang.StringBuffer) arg4).append(i2);
                case 4:
                    api.com.fasterxml.jackson.databind.util.StdDateFormat.pad4(arg4, i0);
                case 5:
                    i0 = 45;
                    ((api.java.lang.StringBuffer) arg4).append(i0);
                    i1 = 2;
                    i1 = ((api.java.util.Calendar) arg2).get(i1);
                    i1 = i1 + iA3;
                    api.com.fasterxml.jackson.databind.util.StdDateFormat.pad2(arg4, i1);
                    ((api.java.lang.StringBuffer) arg4).append(i0);
                    iA3 = 5;
                    iA3 = ((api.java.util.Calendar) arg2).get(iA3);
                    api.com.fasterxml.jackson.databind.util.StdDateFormat.pad2(arg4, iA3);
                    iA3 = 84;
                    ((api.java.lang.StringBuffer) arg4).append(iA3);
                    iA3 = 11;
                    iA3 = ((api.java.util.Calendar) arg2).get(iA3);
                    api.com.fasterxml.jackson.databind.util.StdDateFormat.pad2(arg4, iA3);
                    iA3 = 58;
                    ((api.java.lang.StringBuffer) arg4).append(iA3);
                    i1 = 12;
                    i1 = ((api.java.util.Calendar) arg2).get(i1);
                    api.com.fasterxml.jackson.databind.util.StdDateFormat.pad2(arg4, i1);
                    ((api.java.lang.StringBuffer) arg4).append(iA3);
                    i1 = 13;
                    i1 = ((api.java.util.Calendar) arg2).get(i1);
                    api.com.fasterxml.jackson.databind.util.StdDateFormat.pad2(arg4, i1);
                    i1 = 46;
                    ((api.java.lang.StringBuffer) arg4).append(i1);
                    i1 = 14;
                    i1 = ((api.java.util.Calendar) arg2).get(i1);
                    api.com.fasterxml.jackson.databind.util.StdDateFormat.pad3(arg4, i1);
                    l3 = ((api.java.util.Calendar) arg2).getTimeInMillis();
                    iA1 = ((api.java.util.TimeZone) arg1).getOffset(l3);
                    if (iA1 == 0) { block = 11; continue; }
                case 6:
                    iA2 = 60000;
                    iA2 = iA1 / iA2;
                    i1 = iA2 / 60;
                    i1 = api.java.lang.Math.abs(i1);
                    iA2 = iA2 % 60;
                    iA2 = api.java.lang.Math.abs(iA2);
                    if (iA1 >= 0) { block = 8; continue; }
                case 7:
                    i2 = i0;
                case 8:
                    ((api.java.lang.StringBuffer) arg4).append(i2);
                    api.com.fasterxml.jackson.databind.util.StdDateFormat.pad2(arg4, i1);
                    iA1 = ((api.com.fasterxml.jackson.databind.util.StdDateFormat) self)._tzSerializedWithColon;
                    if (iA1 == 0) { block = 10; continue; }
                case 9:
                    ((api.java.lang.StringBuffer) arg4).append(iA3);
                case 10:
                    api.com.fasterxml.jackson.databind.util.StdDateFormat.pad2(arg4, iA2);
                    block = 14; continue;
                case 11:
                    iA1 = ((api.com.fasterxml.jackson.databind.util.StdDateFormat) self)._tzSerializedWithColon;
                    if (iA1 == 0) { block = 13; continue; }
                case 12:
                    arg1 = "+00:00";
                    ((api.java.lang.StringBuffer) arg4).append(arg1);
                    block = 14; continue;
                case 13:
                    arg1 = "+0000";
                    ((api.java.lang.StringBuffer) arg4).append(arg1);
                case 14:
                    return;
            }
        }
    }

    /** _formatBCEYear(Ljava/lang/StringBuffer;I)V */
    public static void _formatBCEYear(Object self, Object arg1, int arg2) throws Throwable {
        Object oA2 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 1;
                    if (arg2 != i0) { block = 2; continue; }
                case 1:
                    oA2 = "+0000";
                    ((api.java.lang.StringBuffer) arg1).append(oA2);
                    return;
                case 2:
                    arg2 = arg2 - i0;
                    i0 = 45;
                    ((api.java.lang.StringBuffer) arg1).append(i0);
                    api.com.fasterxml.jackson.databind.util.StdDateFormat.pad4(arg1, arg2);
                    return;
            }
        }
    }

    /** _getCalendar(Ljava/util/TimeZone;)Ljava/util/Calendar; */
    public static Object _getCalendar(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.fasterxml.jackson.databind.util.StdDateFormat) self)._calendar;
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    o0 = api.com.fasterxml.jackson.databind.util.StdDateFormat.CALENDAR;
                    o0 = ((api.java.util.Calendar) o0).$clone();
                    o0 = bridge.Runtime.cast(o0, api.java.util.Calendar.class);
                    ((api.com.fasterxml.jackson.databind.util.StdDateFormat) self)._calendar = o0;
                case 2:
                    o1 = ((api.java.util.Calendar) o0).getTimeZone();
                    i1 = ((api.java.lang.Object) o1).$equals(arg1);
                    if (i1 != 0) { block = 4; continue; }
                case 3:
                    ((api.java.util.Calendar) o0).setTimeZone(arg1);
                case 4:
                    iA1 = ((api.com.fasterxml.jackson.databind.util.StdDateFormat) self).isLenient();
                    ((api.java.util.Calendar) o0).setLenient(iA1);
                    return o0;
            }
        }
    }

    /** _parseAsISO8601(Ljava/lang/String;Ljava/text/ParsePosition;)Ljava/util/Date; */
    public static Object _parseAsISO8601(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o6 = null, o8 = null, o9 = null, o10 = null, o13 = null, o15 = null;
        int i1 = 0, i2 = 0, i4 = 0, i5 = 0, i6 = 0, i7 = 0, i8 = 0, i9 = 0, i10 = 0, i11 = 0, i12 = 0, i13 = 0, i14 = 0, i16 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = self;
                    o1 = arg1;
                    i2 = ((api.java.lang.String) arg1).length();
                    o3 = api.com.fasterxml.jackson.databind.util.StdDateFormat.DEFAULT_TIMEZONE;
                    o4 = ((api.com.fasterxml.jackson.databind.util.StdDateFormat) o0)._timezone;
                    if (o4 == null) { block = 3; continue; }
                case 1:
                    i4 = i2 + -1;
                    i4 = ((api.java.lang.String) o1).charAt(i4);
                    i5 = 90;
                    if (i5 == i4) { block = 3; continue; }
                case 2:
                    o3 = ((api.com.fasterxml.jackson.databind.util.StdDateFormat) o0)._timezone;
                case 3:
                    o3 = ((api.com.fasterxml.jackson.databind.util.StdDateFormat) o0)._getCalendar(o3);
                    ((api.java.util.Calendar) o3).clear();
                    i4 = 8;
                    i11 = 10;
                    i5 = 5;
                    i12 = 14;
                    i13 = 0;
                    o13 = null;
                    i14 = 1;
                    if (i2 > i11) { block = 7; continue; }
                case 4:
                    o2 = api.com.fasterxml.jackson.databind.util.StdDateFormat.PATTERN_PLAIN;
                    o2 = ((api.java.util.regex.Pattern) o2).matcher(o1);
                    i2 = ((api.java.util.regex.Matcher) o2).matches();
                    if (i2 == 0) { block = 6; continue; }
                case 5:
                    i2 = api.com.fasterxml.jackson.databind.util.StdDateFormat._parse4D(o1, i13);
                    i5 = api.com.fasterxml.jackson.databind.util.StdDateFormat._parse2D(o1, i5);
                    i6 = i5 + -1;
                    i7 = api.com.fasterxml.jackson.databind.util.StdDateFormat._parse2D(o1, i4);
                    i9 = 0;
                    o9 = null;
                    i10 = 0;
                    o10 = null;
                    i8 = 0;
                    o8 = null;
                    o4 = o3;
                    i5 = i2;
                    ((api.java.util.Calendar) o4).set(i5, i6, i7, i8, i9, i10);
                    ((api.java.util.Calendar) o3).set(i12, i13);
                    o1 = ((api.java.util.Calendar) o3).getTime();
                    return o1;
                case 6:
                    o2 = "yyyy-MM-dd";
                    block = 34; continue;
                case 7:
                    o6 = api.com.fasterxml.jackson.databind.util.StdDateFormat.PATTERN_ISO8601;
                    o15 = ((api.java.util.regex.Pattern) o6).matcher(o1);
                    i6 = ((api.java.util.regex.Matcher) o15).matches();
                    if (i6 == 0) { block = 33; continue; }
                case 8:
                    i10 = 2;
                    i6 = ((api.java.util.regex.Matcher) o15).start(i10);
                    i7 = ((api.java.util.regex.Matcher) o15).end(i10);
                    i8 = i7 - i6;
                    i9 = 16;
                    if (i8 <= i14) { block = 15; continue; }
                case 9:
                    i11 = i6 + 1;
                    i11 = api.com.fasterxml.jackson.databind.util.StdDateFormat._parse2D(o1, i11);
                    i11 = i11 * 3600;
                    if (i8 < i5) { block = 11; continue; }
                case 10:
                    i7 = i7 - i10;
                    i7 = api.com.fasterxml.jackson.databind.util.StdDateFormat._parse2D(o1, i7);
                    i7 = i7 * 60;
                    i11 = i11 + i7;
                case 11:
                    i6 = ((api.java.lang.String) o1).charAt(i6);
                    i7 = 45;
                    if (i6 != i7) { block = 13; continue; }
                case 12:
                    i11 = i11 * -1000;
                    block = 14; continue;
                case 13:
                    i11 = i11 * 1000;
                case 14:
                    i6 = 15;
                    ((api.java.util.Calendar) o3).set(i6, i11);
                    ((api.java.util.Calendar) o3).set(i9, i13);
                case 15:
                    i6 = api.com.fasterxml.jackson.databind.util.StdDateFormat._parse4D(o1, i13);
                    i5 = api.com.fasterxml.jackson.databind.util.StdDateFormat._parse2D(o1, i5);
                    i7 = i5 + -1;
                    i8 = api.com.fasterxml.jackson.databind.util.StdDateFormat._parse2D(o1, i4);
                    i4 = 11;
                    i11 = api.com.fasterxml.jackson.databind.util.StdDateFormat._parse2D(o1, i4);
                    i16 = api.com.fasterxml.jackson.databind.util.StdDateFormat._parse2D(o1, i12);
                    if (i2 <= i9) { block = 18; continue; }
                case 16:
                    i2 = ((api.java.lang.String) o1).charAt(i9);
                    i4 = 58;
                    if (i2 != i4) { block = 18; continue; }
                case 17:
                    i2 = 17;
                    i2 = api.com.fasterxml.jackson.databind.util.StdDateFormat._parse2D(o1, i2);
                    block = 19; continue;
                case 18:
                    i2 = i13;
                case 19:
                    o4 = o3;
                    i5 = i6;
                    i6 = i7;
                    i7 = i8;
                    i8 = i11;
                    i9 = i16;
                    i11 = i10;
                    i10 = i2;
                    ((api.java.util.Calendar) o4).set(i5, i6, i7, i8, i9, i10);
                    i2 = ((api.java.util.regex.Matcher) o15).start(i14);
                    i4 = i2 + 1;
                    i5 = ((api.java.util.regex.Matcher) o15).end(i14);
                    if (i4 < i5) { block = 21; continue; }
                case 20:
                    ((api.java.util.Calendar) o3).set(i12, i13);
                    block = 32; continue;
                case 21:
                    i5 = i5 - i4;
                    if (i5 == 0) { block = 31; continue; }
                case 22:
                    if (i5 == i14) { block = 30; continue; }
                case 23:
                    if (i5 == i11) { block = 29; continue; }
                case 24:
                    i6 = 3;
                    if (i5 == i6) { block = 28; continue; }
                case 25:
                    i6 = 9;
                    if (i5 > i6) { block = 27; continue; }
                case 26:
                    block = 28; continue;
                case 27:
                    o2 = api.java.text.ParseException.$allocate();
                    o3 = ((api.java.util.regex.Matcher) o15).group(i14);
                    o3 = ((api.java.lang.String) o3).substring(i14);
                    o1 = new api.java.lang.Object[] {(api.java.lang.Object) o1, (api.java.lang.Object) o3};
                    o3 = "Cannot parse date \"%s\": invalid fractional seconds \'%s\'; can use at most 9 digits";
                    o1 = api.java.lang.String.format(o3, o1);
                    ((api.java.text.ParseException) o2).$init(o1, i4);
                    throw (Throwable) o2;
                case 28:
                    i5 = i2 + 3;
                    i5 = ((api.java.lang.String) o1).charAt(i5);
                    i13 = i5 + -48;
                case 29:
                    i2 = i2 + i11;
                    i2 = ((api.java.lang.String) o1).charAt(i2);
                    i2 = i2 + -48;
                    i5 = 10;
                    i2 = i2 * i5;
                    i13 = i13 + i2;
                case 30:
                    i1 = ((api.java.lang.String) o1).charAt(i4);
                    i1 = i1 + -48;
                    i1 = i1 * 100;
                    i13 = i13 + i1;
                case 31:
                    ((api.java.util.Calendar) o3).set(i12, i13);
                case 32:
                    o1 = ((api.java.util.Calendar) o3).getTime();
                    return o1;
                case 33:
                    o2 = "yyyy-MM-dd\'T\'HH:mm:ss.SSSX";
                case 34:
                    o3 = api.java.text.ParseException.$allocate();
                    o4 = ((api.com.fasterxml.jackson.databind.util.StdDateFormat) o0)._lenient;
                    o1 = new api.java.lang.Object[] {(api.java.lang.Object) o1, (api.java.lang.Object) o2, (api.java.lang.Object) o4};
                    o2 = "Cannot parse date \"%s\": while it seems to fit format \'%s\', parsing fails (leniency? %s)";
                    o1 = api.java.lang.String.format(o2, o1);
                    ((api.java.text.ParseException) o3).$init(o1, i13);
                    throw (Throwable) o3;
            }
        }
    }

    /** _parseDate(Ljava/lang/String;Ljava/text/ParsePosition;)Ljava/util/Date; */
    public static Object _parseDate(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.com.fasterxml.jackson.databind.util.StdDateFormat) self).looksLikeISO8601(arg1);
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    arg1 = ((api.com.fasterxml.jackson.databind.util.StdDateFormat) self).parseAsISO8601(arg1, arg2);
                    return arg1;
                case 2:
                    i0 = ((api.java.lang.String) arg1).length();
                case 3:
                    i0 = i0 + -1;
                    i1 = 45;
                    if (i0 < 0) { block = 8; continue; }
                case 4:
                    i2 = ((api.java.lang.String) arg1).charAt(i0);
                    i3 = 48;
                    if (i2 < i3) { block = 6; continue; }
                case 5:
                    i3 = 57;
                    if (i2 <= i3) { block = 3; continue; }
                case 6:
                    if (i0 > 0) { block = 8; continue; }
                case 7:
                    if (i2 == i1) { block = 3; continue; }
                case 8:
                    if (i0 >= 0) { block = 12; continue; }
                case 9:
                    i0 = 0;
                    o0 = null;
                    i2 = ((api.java.lang.String) arg1).charAt(i0);
                    if (i2 == i1) { block = 11; continue; }
                case 10:
                    i0 = api.com.fasterxml.jackson.core.io.NumberInput.inLongRange(arg1, i0);
                    if (i0 == 0) { block = 12; continue; }
                case 11:
                    arg1 = ((api.com.fasterxml.jackson.databind.util.StdDateFormat) self)._parseDateFromLong(arg1, arg2);
                    return arg1;
                case 12:
                    arg1 = ((api.com.fasterxml.jackson.databind.util.StdDateFormat) self).parseAsRFC1123(arg1, arg2);
                    return arg1;
            }
        }
    }

    /** clone()Lcom/fasterxml/jackson/databind/util/StdDateFormat; */
    public static Object $clone(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i4 = 0;
        o0 = api.com.fasterxml.jackson.databind.util.StdDateFormat.$allocate();
        o1 = ((api.com.fasterxml.jackson.databind.util.StdDateFormat) self)._timezone;
        o2 = ((api.com.fasterxml.jackson.databind.util.StdDateFormat) self)._locale;
        o3 = ((api.com.fasterxml.jackson.databind.util.StdDateFormat) self)._lenient;
        i4 = ((api.com.fasterxml.jackson.databind.util.StdDateFormat) self)._tzSerializedWithColon;
        ((api.com.fasterxml.jackson.databind.util.StdDateFormat) o0).$init(o1, o2, o3, i4);
        return o0;
    }

    /** clone()Ljava/lang/Object; */
    public static Object $clone$2(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.fasterxml.jackson.databind.util.StdDateFormat) self).$clone();
        return o0;
    }

    /** equals(Ljava/lang/Object;)Z */
    public static int $equals(Object self, Object arg1) throws Throwable {
        int iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg1 != self) { block = 2; continue; }
                case 1:
                    iA1 = 1;
                    block = 3; continue;
                case 2:
                    iA1 = 0;
                    arg1 = null;
                case 3:
                    return iA1;
            }
        }
    }

    /** format(Ljava/util/Date;Ljava/lang/StringBuffer;Ljava/text/FieldPosition;)Ljava/lang/StringBuffer; */
    public static Object format(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg3 = ((api.com.fasterxml.jackson.databind.util.StdDateFormat) self)._timezone;
                    if (arg3 != null) { block = 2; continue; }
                case 1:
                    arg3 = api.com.fasterxml.jackson.databind.util.StdDateFormat.DEFAULT_TIMEZONE;
                case 2:
                    o0 = ((api.com.fasterxml.jackson.databind.util.StdDateFormat) self)._locale;
                    ((api.com.fasterxml.jackson.databind.util.StdDateFormat) self)._format(arg3, o0, arg1, arg2);
                    return arg2;
            }
        }
    }

    /** getTimeZone()Ljava/util/TimeZone; */
    public static Object getTimeZone(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.fasterxml.jackson.databind.util.StdDateFormat) self)._timezone;
        return o0;
    }

    /** hashCode()I */
    public static int $hashCode(Object self) throws Throwable {
        int i0 = 0;
        i0 = api.java.lang.System.identityHashCode(self);
        return i0;
    }

    /** isColonIncludedInTimeZone()Z */
    public static int isColonIncludedInTimeZone(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.com.fasterxml.jackson.databind.util.StdDateFormat) self)._tzSerializedWithColon;
        return i0;
    }

    /** isLenient()Z */
    public static int isLenient(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.fasterxml.jackson.databind.util.StdDateFormat) self)._lenient;
                    if (o0 == null) { block = 4; continue; }
                case 1:
                    i0 = ((api.java.lang.Boolean) o0).booleanValue();
                    if (i0 == 0) { block = 3; continue; }
                case 2:
                    block = 4; continue;
                case 3:
                    i0 = 0;
                    o0 = null;
                    block = 5; continue;
                case 4:
                    i0 = 1;
                case 5:
                    return i0;
            }
        }
    }

    /** looksLikeISO8601(Ljava/lang/String;)Z */
    public static int looksLikeISO8601(Object self, Object arg1) throws Throwable {
        Object o2 = null;
        int i0 = 0, i1 = 0, i2 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.java.lang.String) arg1).length();
                    i1 = 7;
                    i2 = 0;
                    o2 = null;
                    if (i0 < i1) { block = 6; continue; }
                case 1:
                    i0 = ((api.java.lang.String) arg1).charAt(i2);
                    i0 = api.java.lang.Character.isDigit(i0);
                    if (i0 == 0) { block = 6; continue; }
                case 2:
                    i0 = 3;
                    i0 = ((api.java.lang.String) arg1).charAt(i0);
                    i0 = api.java.lang.Character.isDigit(i0);
                    if (i0 == 0) { block = 6; continue; }
                case 3:
                    i0 = 4;
                    i0 = ((api.java.lang.String) arg1).charAt(i0);
                    i1 = 45;
                    if (i0 != i1) { block = 6; continue; }
                case 4:
                    i0 = 5;
                    iA1 = ((api.java.lang.String) arg1).charAt(i0);
                    iA1 = api.java.lang.Character.isDigit(iA1);
                    if (iA1 == 0) { block = 6; continue; }
                case 5:
                    iA1 = 1;
                    return iA1;
                case 6:
                    return i2;
            }
        }
    }

    /** parse(Ljava/lang/String;)Ljava/util/Date; */
    public static Object parse(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o5 = null, o6 = null;
        int i0 = 0, i1 = 0, i4 = 0, i5 = 0, i7 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg1 = ((api.java.lang.String) arg1).trim();
                    o0 = api.java.text.ParsePosition.$allocate();
                    i1 = 0;
                    o1 = null;
                    ((api.java.text.ParsePosition) o0).$init(i1);
                    o2 = ((api.com.fasterxml.jackson.databind.util.StdDateFormat) self)._parseDate(arg1, o0);
                    if (o2 == null) { block = 2; continue; }
                case 1:
                    return o2;
                case 2:
                    o2 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o2).$init();
                    o3 = api.com.fasterxml.jackson.databind.util.StdDateFormat.ALL_FORMATS;
                    i4 = java.lang.reflect.Array.getLength(o3);
                case 3:
                    i5 = 34;
                    if (i1 >= i4) { block = 8; continue; }
                case 4:
                    o6 = ((Object[]) o3)[i1];
                    i7 = ((api.java.lang.StringBuilder) o2).length();
                    if (i7 <= 0) { block = 6; continue; }
                case 5:
                    o5 = "\", \"";
                    ((api.java.lang.StringBuilder) o2).append(o5);
                    block = 7; continue;
                case 6:
                    ((api.java.lang.StringBuilder) o2).append$3(i5);
                case 7:
                    ((api.java.lang.StringBuilder) o2).append(o6);
                    i1 = i1 + 1;
                    block = 3; continue;
                case 8:
                    ((api.java.lang.StringBuilder) o2).append$3(i5);
                    o1 = api.java.text.ParseException.$allocate();
                    o2 = ((api.java.lang.StringBuilder) o2).$toString();
                    arg1 = new api.java.lang.Object[] {(api.java.lang.Object) arg1, (api.java.lang.Object) o2};
                    o2 = "Cannot parse date \"%s\": not compatible with any of standard forms (%s)";
                    arg1 = api.java.lang.String.format(o2, arg1);
                    i0 = ((api.java.text.ParsePosition) o0).getErrorIndex();
                    ((api.java.text.ParseException) o1).$init(arg1, i0);
                    throw (Throwable) o1;
            }
        }
    }

    /** parse(Ljava/lang/String;Ljava/text/ParsePosition;)Ljava/util/Date; */
    public static Object parse$2(Object self, Object arg1, Object arg2) throws Throwable {
        int iA1 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    try {
                        arg1 = ((api.com.fasterxml.jackson.databind.util.StdDateFormat) self)._parseDate(arg1, arg2);
                    } catch (caught.api.java.text.ParseException error) {
                        caughtError = error;
                        block = 2; continue;
                    }
                case 1:
                    return arg1;
                case 2:
                    iA1 = 0;
                    arg1 = null;
                    return arg1;
            }
        }
    }

    /** parseAsISO8601(Ljava/lang/String;Ljava/text/ParsePosition;)Ljava/util/Date; */
    public static Object parseAsISO8601(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null;
        int iA2 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    try {
                        arg1 = ((api.com.fasterxml.jackson.databind.util.StdDateFormat) self)._parseAsISO8601(arg1, arg2);
                    } catch (caught.api.java.lang.IllegalArgumentException error) {
                        caughtError = error;
                        block = 2; continue;
                    }
                case 1:
                    return arg1;
                case 2:
                    o0 = caughtError;
                    o1 = api.java.text.ParseException.$allocate();
                    o0 = ((api.java.lang.Throwable) o0).getMessage();
                    arg1 = new api.java.lang.Object[] {(api.java.lang.Object) arg1, (api.java.lang.Object) o0};
                    o0 = "Cannot parse date \"%s\", problem: %s";
                    arg1 = api.java.lang.String.format(o0, arg1);
                    iA2 = ((api.java.text.ParsePosition) arg2).getErrorIndex();
                    ((api.java.text.ParseException) o1).$init(arg1, iA2);
                    throw (Throwable) o1;
            }
        }
    }

    /** parseAsRFC1123(Ljava/lang/String;Ljava/text/ParsePosition;)Ljava/util/Date; */
    public static Object parseAsRFC1123(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.fasterxml.jackson.databind.util.StdDateFormat) self)._formatRFC1123;
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    o0 = api.com.fasterxml.jackson.databind.util.StdDateFormat.DATE_FORMAT_RFC1123;
                    o1 = ((api.com.fasterxml.jackson.databind.util.StdDateFormat) self)._timezone;
                    o2 = ((api.com.fasterxml.jackson.databind.util.StdDateFormat) self)._locale;
                    o3 = ((api.com.fasterxml.jackson.databind.util.StdDateFormat) self)._lenient;
                    o4 = "EEE, dd MMM yyyy HH:mm:ss zzz";
                    o0 = api.com.fasterxml.jackson.databind.util.StdDateFormat._cloneFormat(o0, o4, o1, o2, o3);
                    ((api.com.fasterxml.jackson.databind.util.StdDateFormat) self)._formatRFC1123 = o0;
                case 2:
                    o0 = ((api.com.fasterxml.jackson.databind.util.StdDateFormat) self)._formatRFC1123;
                    arg1 = ((api.java.text.DateFormat) o0).parse(arg1, arg2);
                    return arg1;
            }
        }
    }

    /** setLenient(Z)V */
    public static void setLenient(Object self, int arg1) throws Throwable {
        Object o0 = null, oA1 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    oA1 = api.java.lang.Boolean.valueOf(arg1);
                    o0 = ((api.com.fasterxml.jackson.databind.util.StdDateFormat) self)._lenient;
                    i0 = api.com.fasterxml.jackson.databind.util.StdDateFormat._equals(oA1, o0);
                    if (i0 != 0) { block = 2; continue; }
                case 1:
                    ((api.com.fasterxml.jackson.databind.util.StdDateFormat) self)._lenient = oA1;
                    ((api.com.fasterxml.jackson.databind.util.StdDateFormat) self)._clearFormats();
                case 2:
                    return;
            }
        }
    }

    /** setTimeZone(Ljava/util/TimeZone;)V */
    public static void setTimeZone(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.fasterxml.jackson.databind.util.StdDateFormat) self)._timezone;
                    i0 = ((api.java.lang.Object) arg1).$equals(o0);
                    if (i0 != 0) { block = 2; continue; }
                case 1:
                    ((api.com.fasterxml.jackson.databind.util.StdDateFormat) self)._clearFormats();
                    ((api.com.fasterxml.jackson.databind.util.StdDateFormat) self)._timezone = arg1;
                case 2:
                    return;
            }
        }
    }

    /** toPattern()Ljava/lang/String; */
    public static Object toPattern(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.java.lang.StringBuilder.$allocate();
                    i1 = 100;
                    ((api.java.lang.StringBuilder) o0).$init(i1);
                    o1 = "[one of: \'";
                    ((api.java.lang.StringBuilder) o0).append(o1);
                    o1 = "yyyy-MM-dd\'T\'HH:mm:ss.SSSX";
                    ((api.java.lang.StringBuilder) o0).append(o1);
                    o1 = "\', \'";
                    ((api.java.lang.StringBuilder) o0).append(o1);
                    o1 = "EEE, dd MMM yyyy HH:mm:ss zzz";
                    ((api.java.lang.StringBuilder) o0).append(o1);
                    o1 = "\' (";
                    ((api.java.lang.StringBuilder) o0).append(o1);
                    o1 = api.java.lang.Boolean.FALSE;
                    o2 = ((api.com.fasterxml.jackson.databind.util.StdDateFormat) self)._lenient;
                    i1 = ((api.java.lang.Boolean) o1).$equals(o2);
                    if (i1 == 0) { block = 2; continue; }
                case 1:
                    o1 = "strict";
                    block = 3; continue;
                case 2:
                    o1 = "lenient";
                case 3:
                    ((api.java.lang.StringBuilder) o0).append(o1);
                    o1 = ")]";
                    ((api.java.lang.StringBuilder) o0).append(o1);
                    o0 = ((api.java.lang.StringBuilder) o0).$toString();
                    return o0;
            }
        }
    }

    /** toString()Ljava/lang/String; */
    public static Object $toString(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        o0 = ((api.java.lang.Object) self).$getClass();
        o0 = ((api.java.lang.Class) o0).getName();
        o1 = ((api.com.fasterxml.jackson.databind.util.StdDateFormat) self)._timezone;
        o2 = ((api.com.fasterxml.jackson.databind.util.StdDateFormat) self)._locale;
        o3 = ((api.com.fasterxml.jackson.databind.util.StdDateFormat) self)._lenient;
        o0 = new api.java.lang.Object[] {(api.java.lang.Object) o0, (api.java.lang.Object) o1, (api.java.lang.Object) o2, (api.java.lang.Object) o3};
        o1 = "DateFormat %s: (timezone: %s, locale: %s, lenient: %s)";
        o0 = api.java.lang.String.format(o1, o0);
        return o0;
    }

    /** withColonInTimeZone(Z)Lcom/fasterxml/jackson/databind/util/StdDateFormat; */
    public static Object withColonInTimeZone(Object self, int arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.com.fasterxml.jackson.databind.util.StdDateFormat) self)._tzSerializedWithColon;
                    if (i0 != arg1) { block = 2; continue; }
                case 1:
                    return self;
                case 2:
                    o0 = api.com.fasterxml.jackson.databind.util.StdDateFormat.$allocate();
                    o1 = ((api.com.fasterxml.jackson.databind.util.StdDateFormat) self)._timezone;
                    o2 = ((api.com.fasterxml.jackson.databind.util.StdDateFormat) self)._locale;
                    o3 = ((api.com.fasterxml.jackson.databind.util.StdDateFormat) self)._lenient;
                    ((api.com.fasterxml.jackson.databind.util.StdDateFormat) o0).$init(o1, o2, o3, arg1);
                    return o0;
            }
        }
    }

    /** withLenient(Ljava/lang/Boolean;)Lcom/fasterxml/jackson/databind/util/StdDateFormat; */
    public static Object withLenient(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, i3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.fasterxml.jackson.databind.util.StdDateFormat) self)._lenient;
                    i0 = api.com.fasterxml.jackson.databind.util.StdDateFormat._equals(arg1, o0);
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    return self;
                case 2:
                    o0 = api.com.fasterxml.jackson.databind.util.StdDateFormat.$allocate();
                    o1 = ((api.com.fasterxml.jackson.databind.util.StdDateFormat) self)._timezone;
                    o2 = ((api.com.fasterxml.jackson.databind.util.StdDateFormat) self)._locale;
                    i3 = ((api.com.fasterxml.jackson.databind.util.StdDateFormat) self)._tzSerializedWithColon;
                    ((api.com.fasterxml.jackson.databind.util.StdDateFormat) o0).$init(o1, o2, arg1, i3);
                    return o0;
            }
        }
    }

    /** withLocale(Ljava/util/Locale;)Lcom/fasterxml/jackson/databind/util/StdDateFormat; */
    public static Object withLocale(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, i3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.fasterxml.jackson.databind.util.StdDateFormat) self)._locale;
                    i0 = ((api.java.util.Locale) arg1).$equals(o0);
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    return self;
                case 2:
                    o0 = api.com.fasterxml.jackson.databind.util.StdDateFormat.$allocate();
                    o1 = ((api.com.fasterxml.jackson.databind.util.StdDateFormat) self)._timezone;
                    o2 = ((api.com.fasterxml.jackson.databind.util.StdDateFormat) self)._lenient;
                    i3 = ((api.com.fasterxml.jackson.databind.util.StdDateFormat) self)._tzSerializedWithColon;
                    ((api.com.fasterxml.jackson.databind.util.StdDateFormat) o0).$init(o1, arg1, o2, i3);
                    return o0;
            }
        }
    }

    /** withTimeZone(Ljava/util/TimeZone;)Lcom/fasterxml/jackson/databind/util/StdDateFormat; */
    public static Object withTimeZone(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, i3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg1 != null) { block = 2; continue; }
                case 1:
                    arg1 = api.com.fasterxml.jackson.databind.util.StdDateFormat.DEFAULT_TIMEZONE;
                case 2:
                    o0 = ((api.com.fasterxml.jackson.databind.util.StdDateFormat) self)._timezone;
                    if (arg1 == o0) { block = 6; continue; }
                case 3:
                    i0 = ((api.java.lang.Object) arg1).$equals(o0);
                    if (i0 == 0) { block = 5; continue; }
                case 4:
                    block = 6; continue;
                case 5:
                    o0 = api.com.fasterxml.jackson.databind.util.StdDateFormat.$allocate();
                    o1 = ((api.com.fasterxml.jackson.databind.util.StdDateFormat) self)._locale;
                    o2 = ((api.com.fasterxml.jackson.databind.util.StdDateFormat) self)._lenient;
                    i3 = ((api.com.fasterxml.jackson.databind.util.StdDateFormat) self)._tzSerializedWithColon;
                    ((api.com.fasterxml.jackson.databind.util.StdDateFormat) o0).$init(arg1, o1, o2, i3);
                    return o0;
                case 6:
                    return self;
            }
        }
    }
}
