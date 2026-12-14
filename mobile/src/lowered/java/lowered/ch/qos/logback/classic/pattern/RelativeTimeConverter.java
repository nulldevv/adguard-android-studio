package lowered.ch.qos.logback.classic.pattern;

/** ch.qos.logback.classic.pattern.RelativeTimeConverter */
public final class RelativeTimeConverter {
    public long lastTimestamp;
    public String timesmapCache;

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        long l0 = 0L;
        ((api.ch.qos.logback.classic.pattern.ClassicConverter) self).$init();
        l0 = -1L;
        ((api.ch.qos.logback.classic.pattern.RelativeTimeConverter) self).lastTimestamp = l0;
        i0 = 0;
        o0 = null;
        ((api.ch.qos.logback.classic.pattern.RelativeTimeConverter) self).timesmapCache = o0;
        return;
    }

    /** convert(Lch/qos/logback/classic/spi/ILoggingEvent;)Ljava/lang/String; */
    public static Object convert(Object self, Object arg1) throws Throwable {
        int i2 = 0;
        long l0 = 0L, l2 = 0L;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    l0 = ((api.ch.qos.logback.classic.spi.ILoggingEvent) arg1).getTimeStamp();
                    bridge.Runtime.lock(self);
                case 1:
                    try {
                        l2 = ((api.ch.qos.logback.classic.pattern.RelativeTimeConverter) self).lastTimestamp;
                        i2 = Long.compare(l0, l2);
                        if (i2 == 0) { block = 4; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 2:
                    try {
                        ((api.ch.qos.logback.classic.pattern.RelativeTimeConverter) self).lastTimestamp = l0;
                        arg1 = ((api.ch.qos.logback.classic.spi.ILoggingEvent) arg1).getLoggerContextVO();
                        l2 = ((api.ch.qos.logback.classic.spi.LoggerContextVO) arg1).getBirthTime();
                        l0 = l0 - l2;
                        arg1 = api.java.lang.Long.$toString(l0);
                        ((api.ch.qos.logback.classic.pattern.RelativeTimeConverter) self).timesmapCache = arg1;
                        block = 4; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 3:
                    try {
                        arg1 = caughtError;
                        block = 5; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 4:
                    try {
                        arg1 = ((api.ch.qos.logback.classic.pattern.RelativeTimeConverter) self).timesmapCache;
                        bridge.Runtime.unlock(self);
                        return arg1;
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
                    throw (Throwable) arg1;
            }
        }
    }

    /** convert(Ljava/lang/Object;)Ljava/lang/String; */
    public static Object convert$2(Object self, Object arg1) throws Throwable {
        arg1 = bridge.Runtime.cast(arg1, api.ch.qos.logback.classic.spi.ILoggingEvent.class);
        arg1 = ((api.ch.qos.logback.classic.pattern.RelativeTimeConverter) self).convert(arg1);
        return arg1;
    }
}
