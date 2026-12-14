package lowered.ch.qos.logback.core.util;

/** ch.qos.logback.core.util.Duration */
public final class Duration {
    public static final long DAYS_COEFFICIENT = 86400000L;
    public static final int DOUBLE_GROUP = 1;
    public static final String DOUBLE_PART = "([0-9]*(.[0-9]+)?)";
    /** Ljava/util/regex/Pattern; */
    public static Object DURATION_PATTERN;
    public static final long HOURS_COEFFICIENT = 3600000L;
    public static final long MINUTES_COEFFICIENT = 60000L;
    public static final long SECONDS_COEFFICIENT = 1000L;
    public static final int UNIT_GROUP = 3;
    public static final String UNIT_PART = "(|milli(second)?|second(e)?|minute|hour|day)s?";
    public long millis;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null;
        int i1 = 0;
        o0 = "([0-9]*(.[0-9]+)?)\\s*(|milli(second)?|second(e)?|minute|hour|day)s?";
        i1 = 2;
        o0 = api.java.util.regex.Pattern.compile(o0, i1);
        api.ch.qos.logback.core.util.Duration.DURATION_PATTERN = o0;
        return;
    }

    /** <init>(J)V */
    public static void initialize(Object self, long arg1) throws Throwable {
        ((api.java.lang.Object) self).$init();
        ((api.ch.qos.logback.core.util.Duration) self).millis = arg1;
        return;
    }

    /** buildByDays(D)Lch/qos/logback/core/util/Duration; */
    public static Object buildByDays(double arg1) throws Throwable {
        long bits0 = Double.doubleToRawLongBits(arg1);
        Object o0 = null;
        long l1 = 0L;
        o0 = api.ch.qos.logback.core.util.Duration.$allocate();
        l1 = 4725570615333879808L;
        bits0 = Double.doubleToRawLongBits(Double.longBitsToDouble(bits0) * Double.longBitsToDouble(l1));
        bits0 = (long) Double.longBitsToDouble(bits0);
        ((api.ch.qos.logback.core.util.Duration) o0).$init(bits0);
        return o0;
    }

    /** buildByHours(D)Lch/qos/logback/core/util/Duration; */
    public static Object buildByHours(double arg1) throws Throwable {
        long bits0 = Double.doubleToRawLongBits(arg1);
        Object o0 = null;
        long l1 = 0L;
        o0 = api.ch.qos.logback.core.util.Duration.$allocate();
        l1 = 4704985352480227328L;
        bits0 = Double.doubleToRawLongBits(Double.longBitsToDouble(bits0) * Double.longBitsToDouble(l1));
        bits0 = (long) Double.longBitsToDouble(bits0);
        ((api.ch.qos.logback.core.util.Duration) o0).$init(bits0);
        return o0;
    }

    /** buildByMilliseconds(D)Lch/qos/logback/core/util/Duration; */
    public static Object buildByMilliseconds(double arg1) throws Throwable {
        long bits0 = Double.doubleToRawLongBits(arg1);
        Object o0 = null;
        o0 = api.ch.qos.logback.core.util.Duration.$allocate();
        bits0 = (long) Double.longBitsToDouble(bits0);
        ((api.ch.qos.logback.core.util.Duration) o0).$init(bits0);
        return o0;
    }

    /** buildByMinutes(D)Lch/qos/logback/core/util/Duration; */
    public static Object buildByMinutes(double arg1) throws Throwable {
        long bits0 = Double.doubleToRawLongBits(arg1);
        Object o0 = null;
        long l1 = 0L;
        o0 = api.ch.qos.logback.core.util.Duration.$allocate();
        l1 = 4678479150791524352L;
        bits0 = Double.doubleToRawLongBits(Double.longBitsToDouble(bits0) * Double.longBitsToDouble(l1));
        bits0 = (long) Double.longBitsToDouble(bits0);
        ((api.ch.qos.logback.core.util.Duration) o0).$init(bits0);
        return o0;
    }

    /** buildBySeconds(D)Lch/qos/logback/core/util/Duration; */
    public static Object buildBySeconds(double arg1) throws Throwable {
        long bits0 = Double.doubleToRawLongBits(arg1);
        Object o0 = null;
        long l1 = 0L;
        o0 = api.ch.qos.logback.core.util.Duration.$allocate();
        l1 = 4652007308841189376L;
        bits0 = Double.doubleToRawLongBits(Double.longBitsToDouble(bits0) * Double.longBitsToDouble(l1));
        bits0 = (long) Double.longBitsToDouble(bits0);
        ((api.ch.qos.logback.core.util.Duration) o0).$init(bits0);
        return o0;
    }

    /** buildUnbounded()Lch/qos/logback/core/util/Duration; */
    public static Object buildUnbounded() throws Throwable {
        Object o0 = null;
        long l1 = 0L;
        o0 = api.ch.qos.logback.core.util.Duration.$allocate();
        l1 = 9223372036854775807L;
        ((api.ch.qos.logback.core.util.Duration) o0).$init(l1);
        return o0;
    }

    /** valueOf(Ljava/lang/String;)Lch/qos/logback/core/util/Duration; */
    public static Object valueOf(Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i1 = 0, iA0 = 0;
        long l1 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.ch.qos.logback.core.util.Duration.DURATION_PATTERN;
                    o0 = ((api.java.util.regex.Pattern) o0).matcher(arg1);
                    i1 = ((api.java.util.regex.Matcher) o0).matches();
                    if (i1 == 0) { block = 17; continue; }
                case 1:
                    iA0 = 1;
                    arg1 = ((api.java.util.regex.Matcher) o0).group(iA0);
                    i1 = 3;
                    o0 = ((api.java.util.regex.Matcher) o0).group(i1);
                    arg1 = api.java.lang.Double.valueOf(arg1);
                    l1 = Double.doubleToRawLongBits(((api.java.lang.Double) arg1).doubleValue());
                    arg1 = "milli";
                    iA0 = ((api.java.lang.String) o0).equalsIgnoreCase(arg1);
                    if (iA0 != 0) { block = 16; continue; }
                case 2:
                    arg1 = "millisecond";
                    iA0 = ((api.java.lang.String) o0).equalsIgnoreCase(arg1);
                    if (iA0 != 0) { block = 16; continue; }
                case 3:
                    iA0 = ((api.java.lang.String) o0).length();
                    if (iA0 != 0) { block = 5; continue; }
                case 4:
                    block = 16; continue;
                case 5:
                    arg1 = "second";
                    iA0 = ((api.java.lang.String) o0).equalsIgnoreCase(arg1);
                    if (iA0 != 0) { block = 15; continue; }
                case 6:
                    arg1 = "seconde";
                    iA0 = ((api.java.lang.String) o0).equalsIgnoreCase(arg1);
                    if (iA0 == 0) { block = 8; continue; }
                case 7:
                    block = 15; continue;
                case 8:
                    arg1 = "minute";
                    iA0 = ((api.java.lang.String) o0).equalsIgnoreCase(arg1);
                    if (iA0 == 0) { block = 10; continue; }
                case 9:
                    arg1 = api.ch.qos.logback.core.util.Duration.buildByMinutes(Double.longBitsToDouble(l1));
                    return arg1;
                case 10:
                    arg1 = "hour";
                    iA0 = ((api.java.lang.String) o0).equalsIgnoreCase(arg1);
                    if (iA0 == 0) { block = 12; continue; }
                case 11:
                    arg1 = api.ch.qos.logback.core.util.Duration.buildByHours(Double.longBitsToDouble(l1));
                    return arg1;
                case 12:
                    arg1 = "day";
                    iA0 = ((api.java.lang.String) o0).equalsIgnoreCase(arg1);
                    if (iA0 == 0) { block = 14; continue; }
                case 13:
                    arg1 = api.ch.qos.logback.core.util.Duration.buildByDays(Double.longBitsToDouble(l1));
                    return arg1;
                case 14:
                    arg1 = api.java.lang.IllegalStateException.$allocate();
                    o1 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o1).$init();
                    o2 = "Unexpected ";
                    ((api.java.lang.StringBuilder) o1).append(o2);
                    ((api.java.lang.StringBuilder) o1).append(o0);
                    o0 = ((api.java.lang.StringBuilder) o1).$toString();
                    ((api.java.lang.IllegalStateException) arg1).$init(o0);
                    throw (Throwable) arg1;
                case 15:
                    arg1 = api.ch.qos.logback.core.util.Duration.buildBySeconds(Double.longBitsToDouble(l1));
                    return arg1;
                case 16:
                    arg1 = api.ch.qos.logback.core.util.Duration.buildByMilliseconds(Double.longBitsToDouble(l1));
                    return arg1;
                case 17:
                    o0 = api.java.lang.IllegalArgumentException.$allocate();
                    o1 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o1).$init();
                    o2 = "String value [";
                    ((api.java.lang.StringBuilder) o1).append(o2);
                    ((api.java.lang.StringBuilder) o1).append(arg1);
                    arg1 = "] is not in the expected format.";
                    ((api.java.lang.StringBuilder) o1).append(arg1);
                    arg1 = ((api.java.lang.StringBuilder) o1).$toString();
                    ((api.java.lang.IllegalArgumentException) o0).$init(arg1);
                    throw (Throwable) o0;
            }
        }
    }

    /** getMilliseconds()J */
    public static long getMilliseconds(Object self) throws Throwable {
        long l0 = 0L;
        l0 = ((api.ch.qos.logback.core.util.Duration) self).millis;
        return l0;
    }

    /** toString()Ljava/lang/String; */
    public static Object $toString(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i4 = 0, i6 = 0;
        long l0 = 0L, l1 = 0L, l2 = 0L, l4 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    l0 = ((api.ch.qos.logback.core.util.Duration) self).millis;
                    l2 = 1000L;
                    i4 = Long.compare(l0, l2);
                    if (i4 >= 0) { block = 3; continue; }
                case 1:
                    o0 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o0).$init();
                    l1 = ((api.ch.qos.logback.core.util.Duration) self).millis;
                    ((api.java.lang.StringBuilder) o0).append(l1);
                    o1 = " milliseconds";
                case 2:
                    ((api.java.lang.StringBuilder) o0).append(o1);
                    o0 = ((api.java.lang.StringBuilder) o0).$toString();
                    return o0;
                case 3:
                    l4 = 60000L;
                    i6 = Long.compare(l0, l4);
                    if (i6 >= 0) { block = 5; continue; }
                case 4:
                    o0 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o0).$init();
                    l4 = ((api.ch.qos.logback.core.util.Duration) self).millis;
                    l4 = l4 / l2;
                    ((api.java.lang.StringBuilder) o0).append(l4);
                    o1 = " seconds";
                    block = 2; continue;
                case 5:
                    l2 = 3600000L;
                    i0 = Long.compare(l0, l2);
                    if (i0 >= 0) { block = 7; continue; }
                case 6:
                    o0 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o0).$init();
                    l1 = ((api.ch.qos.logback.core.util.Duration) self).millis;
                    l1 = l1 / l4;
                    ((api.java.lang.StringBuilder) o0).append(l1);
                    o1 = " minutes";
                    block = 2; continue;
                case 7:
                    o0 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o0).$init();
                    l4 = ((api.ch.qos.logback.core.util.Duration) self).millis;
                    l4 = l4 / l2;
                    ((api.java.lang.StringBuilder) o0).append(l4);
                    o1 = " hours";
                    block = 2; continue;
            }
        }
    }
}
