package lowered.ch.qos.logback.classic.pattern;

/** ch.qos.logback.classic.pattern.RootCauseFirstThrowableProxyConverter */
public final class RootCauseFirstThrowableProxyConverter {

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        ((api.ch.qos.logback.classic.pattern.ExtendedThrowableProxyConverter) self).$init();
        return;
    }

    /** recursiveAppendRootCauseFirst(Ljava/lang/StringBuilder;Ljava/lang/String;ILch/qos/logback/classic/spi/IThrowableProxy;)V */
    public static void recursiveAppendRootCauseFirst(Object self, Object arg1, Object arg2, int arg3, Object arg4) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, i3 = 0, iA2 = 0, iA4 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.ch.qos.logback.classic.spi.IThrowableProxy) arg4).getCause();
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    o0 = ((api.ch.qos.logback.classic.spi.IThrowableProxy) arg4).getCause();
                    ((api.ch.qos.logback.classic.pattern.RootCauseFirstThrowableProxyConverter) self).recursiveAppendRootCauseFirst(arg1, arg2, arg3, o0);
                    iA2 = 0;
                    arg2 = null;
                case 2:
                    i0 = arg3 + -1;
                    api.ch.qos.logback.classic.spi.ThrowableProxyUtil.indent(arg1, i0);
                    if (arg2 == null) { block = 4; continue; }
                case 3:
                    ((api.java.lang.StringBuilder) arg1).append(arg2);
                case 4:
                    api.ch.qos.logback.classic.spi.ThrowableProxyUtil.subjoinFirstLineRootCauseFirst(arg1, arg4);
                    arg2 = api.ch.qos.logback.core.CoreConstants.LINE_SEPARATOR;
                    ((api.java.lang.StringBuilder) arg1).append(arg2);
                    ((api.ch.qos.logback.classic.pattern.ThrowableProxyConverter) self).subjoinSTEPArray(arg1, arg3, arg4);
                    arg2 = ((api.ch.qos.logback.classic.spi.IThrowableProxy) arg4).getSuppressed();
                    if (arg2 == null) { block = 8; continue; }
                case 5:
                    iA4 = java.lang.reflect.Array.getLength(arg2);
                    i0 = 0;
                    o0 = null;
                case 6:
                    if (i0 >= iA4) { block = 8; continue; }
                case 7:
                    o1 = ((Object[]) arg2)[i0];
                    o2 = "Suppressed: ";
                    i3 = arg3 + 1;
                    ((api.ch.qos.logback.classic.pattern.RootCauseFirstThrowableProxyConverter) self).recursiveAppendRootCauseFirst(arg1, o2, i3, o1);
                    i0 = i0 + 1;
                    block = 6; continue;
                case 8:
                    return;
            }
        }
    }

    /** throwableProxyToString(Lch/qos/logback/classic/spi/IThrowableProxy;)Ljava/lang/String; */
    public static Object throwableProxyToString(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0, i2 = 0;
        o0 = api.java.lang.StringBuilder.$allocate();
        i1 = 2048;
        ((api.java.lang.StringBuilder) o0).$init(i1);
        i1 = 0;
        o1 = null;
        i2 = 1;
        ((api.ch.qos.logback.classic.pattern.RootCauseFirstThrowableProxyConverter) self).recursiveAppendRootCauseFirst(o0, o1, i2, arg1);
        arg1 = ((api.java.lang.StringBuilder) o0).$toString();
        return arg1;
    }
}
