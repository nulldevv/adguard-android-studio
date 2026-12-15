package lowered.ch.qos.logback.classic.sift;

/** ch.qos.logback.classic.sift.SiftingAppender */
public final class SiftingAppender {

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        ((api.ch.qos.logback.core.sift.SiftingAppenderBase) self).$init();
        return;
    }

    /** eventMarksEndOfLife(Lch/qos/logback/classic/spi/ILoggingEvent;)Z */
    public static int eventMarksEndOfLife(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg1 = ((api.ch.qos.logback.classic.spi.ILoggingEvent) arg1).getMarker();
                    if (arg1 != null) { block = 2; continue; }
                case 1:
                    iA1 = 0;
                    arg1 = null;
                    return iA1;
                case 2:
                    o0 = api.ch.qos.logback.classic.ClassicConstants.FINALIZE_SESSION_MARKER;
                    iA1 = ((api.r8.Marker) arg1).n(o0);
                    return iA1;
            }
        }
    }

    /** eventMarksEndOfLife(Ljava/lang/Object;)Z */
    public static int eventMarksEndOfLife$2(Object self, Object arg1) throws Throwable {
        int iA1 = 0;
        arg1 = bridge.Runtime.cast(arg1, api.ch.qos.logback.classic.spi.ILoggingEvent.class);
        iA1 = ((api.ch.qos.logback.classic.sift.SiftingAppender) self).eventMarksEndOfLife(arg1);
        return iA1;
    }

    /** getTimestamp(Lch/qos/logback/classic/spi/ILoggingEvent;)J */
    public static long getTimestamp(Object self, Object arg1) throws Throwable {
        long l0 = 0L;
        l0 = ((api.ch.qos.logback.classic.spi.ILoggingEvent) arg1).getTimeStamp();
        return l0;
    }

    /** getTimestamp(Ljava/lang/Object;)J */
    public static long getTimestamp$2(Object self, Object arg1) throws Throwable {
        long l0 = 0L;
        arg1 = bridge.Runtime.cast(arg1, api.ch.qos.logback.classic.spi.ILoggingEvent.class);
        l0 = ((api.ch.qos.logback.classic.sift.SiftingAppender) self).getTimestamp(arg1);
        return l0;
    }

    /** setDiscriminator(Lch/qos/logback/core/sift/Discriminator;)V */
    public static void setDiscriminator(Object self, Object arg1) throws Throwable {
        ((api.ch.qos.logback.core.sift.SiftingAppenderBase) self).$parent$setDiscriminator(arg1);
        return;
    }
}
