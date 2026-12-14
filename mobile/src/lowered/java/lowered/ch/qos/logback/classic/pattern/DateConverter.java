package lowered.ch.qos.logback.classic.pattern;

/** ch.qos.logback.classic.pattern.DateConverter */
public final class DateConverter {
    /** Lch/qos/logback/core/util/CachingDateFormatter; */
    public Object cachingDateFormatter;

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        ((api.ch.qos.logback.classic.pattern.ClassicConverter) self).$init();
        i0 = 0;
        o0 = null;
        ((api.ch.qos.logback.classic.pattern.DateConverter) self).cachingDateFormatter = o0;
        return;
    }

    /** parseLocale(Ljava/lang/String;)Ljava/util/Locale; */
    public static Object parseLocale(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ",";
                    arg1 = ((api.java.lang.String) arg1).split(o0);
                    i0 = java.lang.reflect.Array.getLength(arg1);
                    i1 = 0;
                    o1 = null;
                    i2 = 1;
                    if (i0 <= i2) { block = 2; continue; }
                case 1:
                    o0 = api.java.util.Locale.$allocate();
                    o1 = ((Object[]) arg1)[i1];
                    arg1 = ((Object[]) arg1)[i2];
                    ((api.java.util.Locale) o0).$init(o1, arg1);
                    block = 3; continue;
                case 2:
                    o0 = api.java.util.Locale.$allocate();
                    arg1 = ((Object[]) arg1)[i1];
                    ((api.java.util.Locale) o0).$init(arg1);
                case 3:
                    return o0;
            }
        }
    }

    /** convert(Lch/qos/logback/classic/spi/ILoggingEvent;)Ljava/lang/String; */
    public static Object convert(Object self, Object arg1) throws Throwable {
        long l0 = 0L;
        l0 = ((api.ch.qos.logback.classic.spi.ILoggingEvent) arg1).getTimeStamp();
        arg1 = ((api.ch.qos.logback.classic.pattern.DateConverter) self).cachingDateFormatter;
        arg1 = ((api.ch.qos.logback.core.util.CachingDateFormatter) arg1).format(l0);
        return arg1;
    }

    /** convert(Ljava/lang/Object;)Ljava/lang/String; */
    public static Object convert$2(Object self, Object arg1) throws Throwable {
        arg1 = bridge.Runtime.cast(arg1, api.ch.qos.logback.classic.spi.ILoggingEvent.class);
        arg1 = ((api.ch.qos.logback.classic.pattern.DateConverter) self).convert(arg1);
        return arg1;
    }

    /** start()V */
    public static void start(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null;
        int i2 = 0, i5 = 0, i6 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.ch.qos.logback.core.pattern.DynamicConverter) self).getFirstOption();
                    o1 = "yyyy-MM-dd HH:mm:ss,SSS";
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    o0 = o1;
                case 2:
                    o2 = "ISO8601";
                    i2 = ((api.java.lang.String) o0).$equals(o2);
                    if (i2 == 0) { block = 4; continue; }
                case 3:
                    o0 = o1;
                case 4:
                    o2 = api.java.util.TimeZone.getDefault();
                    o3 = api.java.util.Locale.ENGLISH;
                    o4 = ((api.ch.qos.logback.core.pattern.DynamicConverter) self).getOptionList();
                    if (o4 == null) { block = 9; continue; }
                case 5:
                    i5 = ((api.java.util.List) o4).size();
                    i6 = 1;
                    if (i5 <= i6) { block = 7; continue; }
                case 6:
                    o2 = ((api.java.util.List) o4).get(i6);
                    o2 = bridge.Runtime.cast(o2, api.java.lang.String.class);
                    o2 = api.java.util.TimeZone.getTimeZone(o2);
                case 7:
                    i5 = ((api.java.util.List) o4).size();
                    i6 = 2;
                    if (i5 <= i6) { block = 9; continue; }
                case 8:
                    o3 = ((api.java.util.List) o4).get(i6);
                    o3 = bridge.Runtime.cast(o3, api.java.lang.String.class);
                    o3 = ((api.ch.qos.logback.classic.pattern.DateConverter) self).parseLocale(o3);
                case 9:
                    try {
                        o4 = api.ch.qos.logback.core.util.CachingDateFormatter.$allocate();
                        ((api.ch.qos.logback.core.util.CachingDateFormatter) o4).$init(o0, o3);
                        ((api.ch.qos.logback.classic.pattern.DateConverter) self).cachingDateFormatter = o4;
                    } catch (caught.api.java.lang.IllegalArgumentException error) {
                        caughtError = error;
                        block = 11; continue;
                    }
                case 10:
                    block = 12; continue;
                case 11:
                    o4 = caughtError;
                    o5 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o5).$init();
                    o6 = "Could not instantiate SimpleDateFormat with pattern ";
                    ((api.java.lang.StringBuilder) o5).append(o6);
                    ((api.java.lang.StringBuilder) o5).append(o0);
                    o0 = ((api.java.lang.StringBuilder) o5).$toString();
                    ((api.ch.qos.logback.core.pattern.DynamicConverter) self).addWarn(o0, o4);
                    o0 = api.ch.qos.logback.core.util.CachingDateFormatter.$allocate();
                    ((api.ch.qos.logback.core.util.CachingDateFormatter) o0).$init(o1, o3);
                    ((api.ch.qos.logback.classic.pattern.DateConverter) self).cachingDateFormatter = o0;
                case 12:
                    o0 = ((api.ch.qos.logback.classic.pattern.DateConverter) self).cachingDateFormatter;
                    ((api.ch.qos.logback.core.util.CachingDateFormatter) o0).setTimeZone(o2);
                    return;
            }
        }
    }
}
