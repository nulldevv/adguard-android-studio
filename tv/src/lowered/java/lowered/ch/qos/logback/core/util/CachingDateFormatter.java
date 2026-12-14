package lowered.ch.qos.logback.core.util;

/** ch.qos.logback.core.util.CachingDateFormatter */
public final class CachingDateFormatter {
    public String cachedStr;
    public long lastTimestamp;
    /** Ljava/text/SimpleDateFormat; */
    public Object sdf;

    /** <init>(Ljava/lang/String;)V */
    public static void initialize(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = api.java.util.Locale.US;
        ((api.ch.qos.logback.core.util.CachingDateFormatter) self).$init(arg1, o0);
        return;
    }

    /** <init>(Ljava/lang/String;Ljava/util/Locale;)V */
    public static void initialize$2(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        long l0 = 0L;
        ((api.java.lang.Object) self).$init();
        l0 = -1L;
        ((api.ch.qos.logback.core.util.CachingDateFormatter) self).lastTimestamp = l0;
        i0 = 0;
        o0 = null;
        ((api.ch.qos.logback.core.util.CachingDateFormatter) self).cachedStr = o0;
        o0 = api.java.text.SimpleDateFormat.$allocate();
        ((api.java.text.SimpleDateFormat) o0).$init(arg1, arg2);
        ((api.ch.qos.logback.core.util.CachingDateFormatter) self).sdf = o0;
        return;
    }

    /** format(J)Ljava/lang/String; */
    public static Object format(Object self, long arg1) throws Throwable {
        Object o0 = null, o1 = null, oA1 = null;
        int i0 = 0;
        long l0 = 0L;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    bridge.Runtime.lock(self);
                case 1:
                    try {
                        l0 = ((api.ch.qos.logback.core.util.CachingDateFormatter) self).lastTimestamp;
                        i0 = Long.compare(arg1, l0);
                        if (i0 == 0) { block = 4; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 2:
                    try {
                        ((api.ch.qos.logback.core.util.CachingDateFormatter) self).lastTimestamp = arg1;
                        o0 = ((api.ch.qos.logback.core.util.CachingDateFormatter) self).sdf;
                        o1 = api.java.util.Date.$allocate();
                        ((api.java.util.Date) o1).$init(arg1);
                        oA1 = ((api.java.text.DateFormat) o0).format(o1);
                        ((api.ch.qos.logback.core.util.CachingDateFormatter) self).cachedStr = oA1;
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
                        oA1 = ((api.ch.qos.logback.core.util.CachingDateFormatter) self).cachedStr;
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

    /** setTimeZone(Ljava/util/TimeZone;)V */
    public static void setTimeZone(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = ((api.ch.qos.logback.core.util.CachingDateFormatter) self).sdf;
        ((api.java.text.DateFormat) o0).setTimeZone(arg1);
        return;
    }
}
