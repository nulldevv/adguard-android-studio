package lowered.ch.qos.logback.classic.pattern;

/** ch.qos.logback.classic.pattern.MarkerConverter */
public final class MarkerConverter {
    public static String EMPTY;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        return;
    }

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        ((api.ch.qos.logback.classic.pattern.ClassicConverter) self).$init();
        return;
    }

    /** convert(Lch/qos/logback/classic/spi/ILoggingEvent;)Ljava/lang/String; */
    public static Object convert(Object self, Object arg1) throws Throwable {
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg1 = ((api.ch.qos.logback.classic.spi.ILoggingEvent) arg1).getMarker();
                    if (arg1 != null) { block = 2; continue; }
                case 1:
                    arg1 = api.ch.qos.logback.classic.pattern.MarkerConverter.EMPTY;
                    return arg1;
                case 2:
                    arg1 = ((api.java.lang.Object) arg1).$toString();
                    return arg1;
            }
        }
    }

    /** convert(Ljava/lang/Object;)Ljava/lang/String; */
    public static Object convert$2(Object self, Object arg1) throws Throwable {
        arg1 = bridge.Runtime.cast(arg1, api.ch.qos.logback.classic.spi.ILoggingEvent.class);
        arg1 = ((api.ch.qos.logback.classic.pattern.MarkerConverter) self).convert(arg1);
        return arg1;
    }
}
