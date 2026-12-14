package lowered.ch.qos.logback.classic.pattern;

/** ch.qos.logback.classic.pattern.SyslogStartConverter */
public final class SyslogStartConverter {
    /** Ljava/util/Calendar; */
    public Object calendar;
    public int facility;
    public long lastTimestamp;
    public String localHostName;
    /** Ljava/text/SimpleDateFormat; */
    public Object simpleMonthFormat;
    /** Ljava/text/SimpleDateFormat; */
    public Object simpleTimeFormat;
    public String timesmapStr;

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        long l0 = 0L;
        ((api.ch.qos.logback.classic.pattern.ClassicConverter) self).$init();
        l0 = -1L;
        ((api.ch.qos.logback.classic.pattern.SyslogStartConverter) self).lastTimestamp = l0;
        i0 = 0;
        o0 = null;
        ((api.ch.qos.logback.classic.pattern.SyslogStartConverter) self).timesmapStr = o0;
        o0 = api.java.util.Locale.US;
        o0 = api.java.util.Calendar.getInstance$2(o0);
        ((api.ch.qos.logback.classic.pattern.SyslogStartConverter) self).calendar = o0;
        o0 = "localhost";
        ((api.ch.qos.logback.classic.pattern.SyslogStartConverter) self).localHostName = o0;
        return;
    }

    /** computeTimeStampString(J)Ljava/lang/String; */
    public static Object computeTimeStampString(Object self, long arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, oA1 = null, oA2 = null;
        int i2 = 0, i3 = 0;
        long l0 = 0L, l2 = 0L, l4 = 0L;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    bridge.Runtime.lock(self);
                    l0 = 1000L;
                case 1:
                    try {
                        l2 = arg1 / l0;
                        l4 = ((api.ch.qos.logback.classic.pattern.SyslogStartConverter) self).lastTimestamp;
                        i2 = Long.compare(l2, l4);
                        if (i2 == 0) { block = 4; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 2:
                    try {
                        l0 = arg1 / l0;
                        ((api.ch.qos.logback.classic.pattern.SyslogStartConverter) self).lastTimestamp = l0;
                        o0 = api.java.util.Date.$allocate();
                        ((api.java.util.Date) o0).$init(arg1);
                        oA1 = ((api.ch.qos.logback.classic.pattern.SyslogStartConverter) self).calendar;
                        ((api.java.util.Calendar) oA1).setTime(o0);
                        oA1 = api.java.util.Locale.US;
                        oA2 = "%s %2d %s";
                        o1 = ((api.ch.qos.logback.classic.pattern.SyslogStartConverter) self).simpleMonthFormat;
                        o1 = ((api.java.text.DateFormat) o1).format(o0);
                        o2 = ((api.ch.qos.logback.classic.pattern.SyslogStartConverter) self).calendar;
                        i3 = 5;
                        i2 = ((api.java.util.Calendar) o2).get(i3);
                        o2 = api.java.lang.Integer.valueOf(i2);
                        o3 = ((api.ch.qos.logback.classic.pattern.SyslogStartConverter) self).simpleTimeFormat;
                        o0 = ((api.java.text.DateFormat) o3).format(o0);
                        o0 = new api.java.lang.Object[] {(api.java.lang.Object) o1, (api.java.lang.Object) o2, (api.java.lang.Object) o0};
                        oA1 = api.java.lang.String.format(oA1, oA2, o0);
                        ((api.ch.qos.logback.classic.pattern.SyslogStartConverter) self).timesmapStr = oA1;
                        block = 4; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 3:
                    try {
                        oA1 = caughtError;
                        block = 5; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 4:
                    try {
                        oA1 = ((api.ch.qos.logback.classic.pattern.SyslogStartConverter) self).timesmapStr;
                        bridge.Runtime.unlock(self);
                        return oA1;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 5:
                    try {
                        bridge.Runtime.unlock(self);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 6:
                    throw (Throwable) oA1;
            }
        }
    }

    /** convert(Lch/qos/logback/classic/spi/ILoggingEvent;)Ljava/lang/String; */
    public static Object convert(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i1 = 0, i2 = 0, iA1 = 0;
        long l1 = 0L;
        o0 = api.java.lang.StringBuilder.$allocate();
        ((api.java.lang.StringBuilder) o0).$init();
        i1 = ((api.ch.qos.logback.classic.pattern.SyslogStartConverter) self).facility;
        i2 = api.ch.qos.logback.classic.util.LevelToSyslogSeverity.convert(arg1);
        i1 = i1 + i2;
        o2 = "<";
        ((api.java.lang.StringBuilder) o0).append(o2);
        ((api.java.lang.StringBuilder) o0).append(i1);
        o1 = ">";
        ((api.java.lang.StringBuilder) o0).append(o1);
        l1 = ((api.ch.qos.logback.classic.spi.ILoggingEvent) arg1).getTimeStamp();
        arg1 = ((api.ch.qos.logback.classic.pattern.SyslogStartConverter) self).computeTimeStampString(l1);
        ((api.java.lang.StringBuilder) o0).append(arg1);
        iA1 = 32;
        ((api.java.lang.StringBuilder) o0).append$3(iA1);
        o1 = "localhost";
        ((api.java.lang.StringBuilder) o0).append(o1);
        ((api.java.lang.StringBuilder) o0).append$3(iA1);
        arg1 = ((api.java.lang.StringBuilder) o0).$toString();
        return arg1;
    }

    /** convert(Ljava/lang/Object;)Ljava/lang/String; */
    public static Object convert$2(Object self, Object arg1) throws Throwable {
        arg1 = bridge.Runtime.cast(arg1, api.ch.qos.logback.classic.spi.ILoggingEvent.class);
        arg1 = ((api.ch.qos.logback.classic.pattern.SyslogStartConverter) self).convert(arg1);
        return arg1;
    }

    /** start()V */
    public static void start(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.ch.qos.logback.core.pattern.DynamicConverter) self).getFirstOption();
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    o0 = "was expecting a facility string as an option";
                    ((api.ch.qos.logback.core.pattern.DynamicConverter) self).addError(o0);
                    return;
                case 2:
                    i0 = api.ch.qos.logback.core.net.SyslogAppenderBase.facilityStringToint(o0);
                    ((api.ch.qos.logback.classic.pattern.SyslogStartConverter) self).facility = i0;
                case 3:
                    try {
                        o0 = api.java.text.SimpleDateFormat.$allocate();
                        o1 = "MMM";
                        o2 = api.java.util.Locale.US;
                        ((api.java.text.SimpleDateFormat) o0).$init(o1, o2);
                        ((api.ch.qos.logback.classic.pattern.SyslogStartConverter) self).simpleMonthFormat = o0;
                        o0 = api.java.text.SimpleDateFormat.$allocate();
                        o1 = "HH:mm:ss";
                        ((api.java.text.SimpleDateFormat) o0).$init(o1, o2);
                        ((api.ch.qos.logback.classic.pattern.SyslogStartConverter) self).simpleTimeFormat = o0;
                        o1 = api.java.text.DateFormatSymbols.$allocate();
                        ((api.java.text.DateFormatSymbols) o1).$init(o2);
                        ((api.java.text.SimpleDateFormat) o0).setDateFormatSymbols(o1);
                        o0 = ((api.ch.qos.logback.classic.pattern.SyslogStartConverter) self).simpleMonthFormat;
                        o1 = api.java.text.DateFormatSymbols.$allocate();
                        ((api.java.text.DateFormatSymbols) o1).$init(o2);
                        ((api.java.text.SimpleDateFormat) o0).setDateFormatSymbols(o1);
                    } catch (caught.api.java.lang.IllegalArgumentException error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 4:
                    ((api.ch.qos.logback.core.pattern.DynamicConverter) self).$parent$start();
                    block = 6; continue;
                case 5:
                    o0 = caughtError;
                    o1 = "Could not instantiate SimpleDateFormat";
                    ((api.ch.qos.logback.core.pattern.DynamicConverter) self).addError(o1, o0);
                case 6:
                    return;
            }
        }
    }
}
