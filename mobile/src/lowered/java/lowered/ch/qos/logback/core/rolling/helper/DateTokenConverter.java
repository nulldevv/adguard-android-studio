package lowered.ch.qos.logback.core.rolling.helper;

/** ch.qos.logback.core.rolling.helper.DateTokenConverter */
public final class DateTokenConverter {
    public static final String AUXILIARY_TOKEN = "AUX";
    public static final String CONVERTER_KEY = "d";
    public static final String DEFAULT_DATE_PATTERN = "yyyy-MM-dd";
    /** Lch/qos/logback/core/util/CachingDateFormatter; */
    public Object cdf;
    public String datePattern;
    public boolean primary;
    /** Ljava/util/TimeZone; */
    public Object timeZone;

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        int i0 = 0;
        ((api.ch.qos.logback.core.pattern.DynamicConverter) self).$init();
        i0 = 1;
        ((api.ch.qos.logback.core.rolling.helper.DateTokenConverter) self).primary = i0;
        return;
    }

    /** convert(Ljava/lang/Object;)Ljava/lang/String; */
    public static Object convert(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg1 == null) { block = 4; continue; }
                case 1:
                    i0 = (arg1 instanceof api.java.util.Date ? 1 : 0);
                    if (i0 == 0) { block = 3; continue; }
                case 2:
                    arg1 = bridge.Runtime.cast(arg1, api.java.util.Date.class);
                    arg1 = ((api.ch.qos.logback.core.rolling.helper.DateTokenConverter) self).convert(arg1);
                    return arg1;
                case 3:
                    o0 = api.java.lang.IllegalArgumentException.$allocate();
                    o1 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o1).$init();
                    o2 = "Cannot convert ";
                    ((api.java.lang.StringBuilder) o1).append(o2);
                    ((api.java.lang.StringBuilder) o1).append$2(arg1);
                    o2 = " of type";
                    ((api.java.lang.StringBuilder) o1).append(o2);
                    arg1 = ((api.java.lang.Object) arg1).$getClass();
                    arg1 = ((api.java.lang.Class) arg1).getName();
                    ((api.java.lang.StringBuilder) o1).append(arg1);
                    arg1 = ((api.java.lang.StringBuilder) o1).$toString();
                    ((api.java.lang.IllegalArgumentException) o0).$init(arg1);
                    throw (Throwable) o0;
                case 4:
                    arg1 = api.java.lang.IllegalArgumentException.$allocate();
                    o0 = "Null argument forbidden";
                    ((api.java.lang.IllegalArgumentException) arg1).$init(o0);
                    throw (Throwable) arg1;
            }
        }
    }

    /** convert(Ljava/util/Date;)Ljava/lang/String; */
    public static Object convert$2(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        long l1 = 0L;
        o0 = ((api.ch.qos.logback.core.rolling.helper.DateTokenConverter) self).cdf;
        l1 = ((api.java.util.Date) arg1).getTime();
        arg1 = ((api.ch.qos.logback.core.util.CachingDateFormatter) o0).format(l1);
        return arg1;
    }

    /** getDatePattern()Ljava/lang/String; */
    public static Object getDatePattern(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.ch.qos.logback.core.rolling.helper.DateTokenConverter) self).datePattern;
        return o0;
    }

    /** getTimeZone()Ljava/util/TimeZone; */
    public static Object getTimeZone(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.ch.qos.logback.core.rolling.helper.DateTokenConverter) self).timeZone;
        return o0;
    }

    /** isApplicable(Ljava/lang/Object;)Z */
    public static int isApplicable(Object self, Object arg1) throws Throwable {
        int iA1 = 0;
        iA1 = (arg1 instanceof api.java.util.Date ? 1 : 0);
        return iA1;
    }

    /** isPrimary()Z */
    public static int isPrimary(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.ch.qos.logback.core.rolling.helper.DateTokenConverter) self).primary;
        return i0;
    }

    /** start()V */
    public static void start(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i1 = 0, i2 = 0, i3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.ch.qos.logback.core.pattern.DynamicConverter) self).getFirstOption();
                    ((api.ch.qos.logback.core.rolling.helper.DateTokenConverter) self).datePattern = o0;
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    o0 = "yyyy-MM-dd";
                    ((api.ch.qos.logback.core.rolling.helper.DateTokenConverter) self).datePattern = o0;
                case 2:
                    o0 = ((api.ch.qos.logback.core.pattern.DynamicConverter) self).getOptionList();
                    if (o0 == null) { block = 9; continue; }
                case 3:
                    i1 = 1;
                case 4:
                    i2 = ((api.java.util.List) o0).size();
                    if (i1 >= i2) { block = 9; continue; }
                case 5:
                    o2 = ((api.java.util.List) o0).get(i1);
                    o2 = bridge.Runtime.cast(o2, api.java.lang.String.class);
                    o3 = "AUX";
                    i3 = ((api.java.lang.String) o3).equalsIgnoreCase(o2);
                    if (i3 == 0) { block = 7; continue; }
                case 6:
                    i2 = 0;
                    o2 = null;
                    ((api.ch.qos.logback.core.rolling.helper.DateTokenConverter) self).primary = i2;
                    block = 8; continue;
                case 7:
                    o2 = api.java.util.TimeZone.getTimeZone(o2);
                    ((api.ch.qos.logback.core.rolling.helper.DateTokenConverter) self).timeZone = o2;
                case 8:
                    i1 = i1 + 1;
                    block = 4; continue;
                case 9:
                    o0 = api.ch.qos.logback.core.util.CachingDateFormatter.$allocate();
                    o1 = ((api.ch.qos.logback.core.rolling.helper.DateTokenConverter) self).datePattern;
                    ((api.ch.qos.logback.core.util.CachingDateFormatter) o0).$init(o1);
                    ((api.ch.qos.logback.core.rolling.helper.DateTokenConverter) self).cdf = o0;
                    o1 = ((api.ch.qos.logback.core.rolling.helper.DateTokenConverter) self).timeZone;
                    if (o1 == null) { block = 11; continue; }
                case 10:
                    ((api.ch.qos.logback.core.util.CachingDateFormatter) o0).setTimeZone(o1);
                case 11:
                    return;
            }
        }
    }

    /** toRegex()Ljava/lang/String; */
    public static Object toRegex(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = api.ch.qos.logback.core.util.DatePatternToRegexUtil.$allocate();
        o1 = ((api.ch.qos.logback.core.rolling.helper.DateTokenConverter) self).datePattern;
        ((api.ch.qos.logback.core.util.DatePatternToRegexUtil) o0).$init(o1);
        o0 = ((api.ch.qos.logback.core.util.DatePatternToRegexUtil) o0).toRegex();
        return o0;
    }
}
