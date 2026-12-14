package lowered.ch.qos.logback.classic.html;

/** ch.qos.logback.classic.html.DefaultThrowableRenderer */
public final class DefaultThrowableRenderer {
    public static final String TRACE_PREFIX = "<br />&nbsp;&nbsp;&nbsp;&nbsp;";

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        ((api.java.lang.Object) self).$init();
        return;
    }

    /** printFirstLine(Ljava/lang/StringBuilder;Lch/qos/logback/classic/spi/IThrowableProxy;)V */
    public static void printFirstLine(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.ch.qos.logback.classic.spi.IThrowableProxy) arg2).getCommonFrames();
                    if (i0 <= 0) { block = 2; continue; }
                case 1:
                    o0 = "<br />";
                    ((api.java.lang.StringBuilder) arg1).append(o0);
                    o0 = "Caused by: ";
                    ((api.java.lang.StringBuilder) arg1).append(o0);
                case 2:
                    o0 = ((api.ch.qos.logback.classic.spi.IThrowableProxy) arg2).getClassName();
                    ((api.java.lang.StringBuilder) arg1).append(o0);
                    o0 = ": ";
                    ((api.java.lang.StringBuilder) arg1).append(o0);
                    arg2 = ((api.ch.qos.logback.classic.spi.IThrowableProxy) arg2).getMessage();
                    arg2 = api.ch.qos.logback.core.helpers.Transform.escapeTags(arg2);
                    ((api.java.lang.StringBuilder) arg1).append(arg2);
                    arg2 = api.ch.qos.logback.core.CoreConstants.LINE_SEPARATOR;
                    ((api.java.lang.StringBuilder) arg1).append(arg2);
                    return;
            }
        }
    }

    /** render(Ljava/lang/StringBuilder;Lch/qos/logback/classic/spi/ILoggingEvent;)V */
    public static void render(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg2 = ((api.ch.qos.logback.classic.spi.ILoggingEvent) arg2).getThrowableProxy();
                    o0 = "<tr><td class=\"Exception\" colspan=\"6\">";
                    ((api.java.lang.StringBuilder) arg1).append(o0);
                case 1:
                    if (arg2 == null) { block = 3; continue; }
                case 2:
                    ((api.ch.qos.logback.classic.html.DefaultThrowableRenderer) self).render(arg1, arg2);
                    arg2 = ((api.ch.qos.logback.classic.spi.IThrowableProxy) arg2).getCause();
                    block = 1; continue;
                case 3:
                    arg2 = "</td></tr>";
                    ((api.java.lang.StringBuilder) arg1).append(arg2);
                    return;
            }
        }
    }

    /** render(Ljava/lang/StringBuilder;Lch/qos/logback/classic/spi/IThrowableProxy;)V */
    public static void render$2(Object self, Object arg1, Object arg2) throws Throwable {
        Object o1 = null, o2 = null, o3 = null;
        int i0 = 0, i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.ch.qos.logback.classic.html.DefaultThrowableRenderer) self).printFirstLine(arg1, arg2);
                    i0 = ((api.ch.qos.logback.classic.spi.IThrowableProxy) arg2).getCommonFrames();
                    arg2 = ((api.ch.qos.logback.classic.spi.IThrowableProxy) arg2).getStackTraceElementProxyArray();
                    i1 = 0;
                    o1 = null;
                case 1:
                    i2 = java.lang.reflect.Array.getLength(arg2);
                    i2 = i2 - i0;
                    o3 = "<br />&nbsp;&nbsp;&nbsp;&nbsp;";
                    if (i1 >= i2) { block = 3; continue; }
                case 2:
                    o2 = ((Object[]) arg2)[i1];
                    ((api.java.lang.StringBuilder) arg1).append(o3);
                    o2 = ((api.ch.qos.logback.classic.spi.StackTraceElementProxy) o2).$toString();
                    o2 = api.ch.qos.logback.core.helpers.Transform.escapeTags(o2);
                    ((api.java.lang.StringBuilder) arg1).append(o2);
                    o2 = api.ch.qos.logback.core.CoreConstants.LINE_SEPARATOR;
                    ((api.java.lang.StringBuilder) arg1).append(o2);
                    i1 = i1 + 1;
                    block = 1; continue;
                case 3:
                    if (i0 <= 0) { block = 5; continue; }
                case 4:
                    ((api.java.lang.StringBuilder) arg1).append(o3);
                    arg2 = "\t... ";
                    ((api.java.lang.StringBuilder) arg1).append(arg2);
                    ((api.java.lang.StringBuilder) arg1).append(i0);
                    arg2 = " common frames omitted";
                    ((api.java.lang.StringBuilder) arg1).append(arg2);
                    arg2 = api.ch.qos.logback.core.CoreConstants.LINE_SEPARATOR;
                    ((api.java.lang.StringBuilder) arg1).append(arg2);
                case 5:
                    return;
            }
        }
    }

    /** render(Ljava/lang/StringBuilder;Ljava/lang/Object;)V */
    public static void render$3(Object self, Object arg1, Object arg2) throws Throwable {
        arg2 = bridge.Runtime.cast(arg2, api.ch.qos.logback.classic.spi.ILoggingEvent.class);
        ((api.ch.qos.logback.classic.html.DefaultThrowableRenderer) self).render$2(arg1, arg2);
        return;
    }
}
