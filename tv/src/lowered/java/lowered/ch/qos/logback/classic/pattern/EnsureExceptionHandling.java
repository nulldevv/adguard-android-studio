package lowered.ch.qos.logback.classic.pattern;

/** ch.qos.logback.classic.pattern.EnsureExceptionHandling */
public final class EnsureExceptionHandling {

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        ((api.java.lang.Object) self).$init();
        return;
    }

    /** chainHandlesThrowable(Lch/qos/logback/core/pattern/Converter;)Z */
    public static int chainHandlesThrowable(Object self, Object arg1) throws Throwable {
        int i0 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg1 == null) { block = 4; continue; }
                case 1:
                    i0 = (arg1 instanceof api.ch.qos.logback.classic.pattern.ThrowableHandlingConverter ? 1 : 0);
                    if (i0 == 0) { block = 3; continue; }
                case 2:
                    iA1 = 1;
                    return iA1;
                case 3:
                    arg1 = ((api.ch.qos.logback.core.pattern.Converter) arg1).getNext();
                    block = 0; continue;
                case 4:
                    iA1 = 0;
                    arg1 = null;
                    return iA1;
            }
        }
    }

    /** process(Lch/qos/logback/core/Context;Lch/qos/logback/core/pattern/Converter;)V */
    public static void process(Object self, Object arg1, Object arg2) throws Throwable {
        int i0 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg2 == null) { block = 7; continue; }
                case 1:
                    i0 = ((api.ch.qos.logback.classic.pattern.EnsureExceptionHandling) self).chainHandlesThrowable(arg2);
                    if (i0 != 0) { block = 6; continue; }
                case 2:
                    arg2 = api.ch.qos.logback.core.pattern.ConverterUtil.findTail(arg2);
                    arg1 = bridge.Runtime.cast(arg1, api.ch.qos.logback.classic.LoggerContext.class);
                    iA1 = ((api.ch.qos.logback.classic.LoggerContext) arg1).isPackagingDataEnabled();
                    if (iA1 == 0) { block = 4; continue; }
                case 3:
                    arg1 = api.ch.qos.logback.classic.pattern.ExtendedThrowableProxyConverter.$allocate();
                    ((api.ch.qos.logback.classic.pattern.ExtendedThrowableProxyConverter) arg1).$init();
                    block = 5; continue;
                case 4:
                    arg1 = api.ch.qos.logback.classic.pattern.ThrowableProxyConverter.$allocate();
                    ((api.ch.qos.logback.classic.pattern.ThrowableProxyConverter) arg1).$init();
                case 5:
                    ((api.ch.qos.logback.core.pattern.Converter) arg2).setNext(arg1);
                case 6:
                    return;
                case 7:
                    arg1 = api.java.lang.IllegalArgumentException.$allocate();
                    arg2 = "cannot process empty chain";
                    ((api.java.lang.IllegalArgumentException) arg1).$init(arg2);
                    throw (Throwable) arg1;
            }
        }
    }
}
