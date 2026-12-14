package lowered.ch.qos.logback.classic.spi;

/** ch.qos.logback.classic.spi.ThrowableProxyUtil */
public final class ThrowableProxyUtil {
    public static final int BUILDER_CAPACITY = 2048;
    public static final int REGULAR_EXCEPTION_INDENT = 1;
    public static final int SUPPRESSED_EXCEPTION_INDENT = 1;

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        ((api.java.lang.Object) self).$init();
        return;
    }

    /** asString(Lch/qos/logback/classic/spi/IThrowableProxy;)Ljava/lang/String; */
    public static Object asString(Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0, i2 = 0;
        o0 = api.java.lang.StringBuilder.$allocate();
        i1 = 2048;
        ((api.java.lang.StringBuilder) o0).$init(i1);
        i1 = 0;
        o1 = null;
        i2 = 1;
        api.ch.qos.logback.classic.spi.ThrowableProxyUtil.recursiveAppend(o0, o1, i2, arg1);
        arg1 = ((api.java.lang.StringBuilder) o0).$toString();
        return arg1;
    }

    /** build(Lch/qos/logback/classic/spi/ThrowableProxy;Ljava/lang/Throwable;Lch/qos/logback/classic/spi/ThrowableProxy;)V */
    public static void build(Object arg1, Object arg2, Object arg3) throws Throwable {
        int iA2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg2 = ((api.java.lang.Throwable) arg2).getStackTrace();
                    if (arg3 == null) { block = 2; continue; }
                case 1:
                    arg3 = ((api.ch.qos.logback.classic.spi.ThrowableProxy) arg3).getStackTraceElementProxyArray();
                    iA2 = api.ch.qos.logback.classic.spi.ThrowableProxyUtil.findNumberOfCommonFrames(arg2, arg3);
                    block = 3; continue;
                case 2:
                    iA2 = -1;
                case 3:
                    ((api.ch.qos.logback.classic.spi.ThrowableProxy) arg1).commonFrames = iA2;
                    arg2 = api.ch.qos.logback.classic.spi.ThrowableProxyUtil.steArrayToStepArray(arg2);
                    ((api.ch.qos.logback.classic.spi.ThrowableProxy) arg1).stackTraceElementProxyArray = arg2;
                    return;
            }
        }
    }

    /** findNumberOfCommonFrames([Ljava/lang/StackTraceElement;[Lch/qos/logback/classic/spi/StackTraceElementProxy;)I */
    public static int findNumberOfCommonFrames(Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o3 = null, o4 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 0;
                    o0 = null;
                    if (arg2 == null) { block = 8; continue; }
                case 1:
                    if (arg1 != null) { block = 3; continue; }
                case 2:
                    block = 8; continue;
                case 3:
                    i1 = java.lang.reflect.Array.getLength(arg1);
                    i1 = i1 + -1;
                    i2 = java.lang.reflect.Array.getLength(arg2);
                    i2 = i2 + -1;
                case 4:
                    if (i1 < 0) { block = 8; continue; }
                case 5:
                    if (i2 < 0) { block = 8; continue; }
                case 6:
                    o3 = ((Object[]) arg1)[i1];
                    o4 = ((Object[]) arg2)[i2];
                    o4 = ((api.ch.qos.logback.classic.spi.StackTraceElementProxy) o4).ste;
                    i3 = ((api.java.lang.StackTraceElement) o3).$equals(o4);
                    if (i3 == 0) { block = 8; continue; }
                case 7:
                    i0 = i0 + 1;
                    i1 = i1 + -1;
                    i2 = i2 + -1;
                    block = 4; continue;
                case 8:
                    return i0;
            }
        }
    }

    /** indent(Ljava/lang/StringBuilder;I)V */
    public static void indent(Object arg1, int arg2) throws Throwable {
        Object o0 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 0;
                    o0 = null;
                case 1:
                    if (i0 >= arg2) { block = 3; continue; }
                case 2:
                    i1 = 9;
                    ((api.java.lang.StringBuilder) arg1).append$3(i1);
                    i0 = i0 + 1;
                    block = 1; continue;
                case 3:
                    return;
            }
        }
    }

    /** recursiveAppend(Ljava/lang/StringBuilder;Ljava/lang/String;ILch/qos/logback/classic/spi/IThrowableProxy;)V */
    public static void recursiveAppend(Object arg1, Object arg2, int arg3, Object arg4) throws Throwable {
        Object o1 = null, o2 = null, o4 = null;
        int i0 = 0, i1 = 0, i3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg4 != null) { block = 2; continue; }
                case 1:
                    return;
                case 2:
                    api.ch.qos.logback.classic.spi.ThrowableProxyUtil.subjoinFirstLine(arg1, arg2, arg3, arg4);
                    arg2 = api.ch.qos.logback.core.CoreConstants.LINE_SEPARATOR;
                    ((api.java.lang.StringBuilder) arg1).append(arg2);
                    api.ch.qos.logback.classic.spi.ThrowableProxyUtil.subjoinSTEPArray(arg1, arg3, arg4);
                    arg2 = ((api.ch.qos.logback.classic.spi.IThrowableProxy) arg4).getSuppressed();
                    if (arg2 == null) { block = 6; continue; }
                case 3:
                    i0 = java.lang.reflect.Array.getLength(arg2);
                    i1 = 0;
                    o1 = null;
                case 4:
                    if (i1 >= i0) { block = 6; continue; }
                case 5:
                    o2 = ((Object[]) arg2)[i1];
                    i3 = arg3 + 1;
                    o4 = "Suppressed: ";
                    api.ch.qos.logback.classic.spi.ThrowableProxyUtil.recursiveAppend(arg1, o4, i3, o2);
                    i1 = i1 + 1;
                    block = 4; continue;
                case 6:
                    arg2 = "Caused by: ";
                    arg4 = ((api.ch.qos.logback.classic.spi.IThrowableProxy) arg4).getCause();
                    api.ch.qos.logback.classic.spi.ThrowableProxyUtil.recursiveAppend(arg1, arg2, arg3, arg4);
                    return;
            }
        }
    }

    /** steArrayToStepArray([Ljava/lang/StackTraceElement;)[Lch/qos/logback/classic/spi/StackTraceElementProxy; */
    public static Object steArrayToStepArray(Object arg1) throws Throwable {
        Object o0 = null, o2 = null, o3 = null, o4 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 0;
                    o0 = null;
                    if (arg1 != null) { block = 2; continue; }
                case 1:
                    arg1 = new api.ch.qos.logback.classic.spi.StackTraceElementProxy[i0];
                    return arg1;
                case 2:
                    i1 = java.lang.reflect.Array.getLength(arg1);
                    o2 = new api.ch.qos.logback.classic.spi.StackTraceElementProxy[i1];
                case 3:
                    if (i0 >= i1) { block = 5; continue; }
                case 4:
                    o3 = api.ch.qos.logback.classic.spi.StackTraceElementProxy.$allocate();
                    o4 = ((Object[]) arg1)[i0];
                    ((api.ch.qos.logback.classic.spi.StackTraceElementProxy) o3).$init(o4);
                    ((Object[]) o2)[i0] = o3;
                    i0 = i0 + 1;
                    block = 3; continue;
                case 5:
                    return o2;
            }
        }
    }

    /** subjoinExceptionMessage(Ljava/lang/StringBuilder;Lch/qos/logback/classic/spi/IThrowableProxy;)V */
    public static void subjoinExceptionMessage(Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        o0 = ((api.ch.qos.logback.classic.spi.IThrowableProxy) arg2).getClassName();
        ((api.java.lang.StringBuilder) arg1).append(o0);
        o0 = ": ";
        ((api.java.lang.StringBuilder) arg1).append(o0);
        arg2 = ((api.ch.qos.logback.classic.spi.IThrowableProxy) arg2).getMessage();
        ((api.java.lang.StringBuilder) arg1).append(arg2);
        return;
    }

    /** subjoinFirstLine(Ljava/lang/StringBuilder;Lch/qos/logback/classic/spi/IThrowableProxy;)V */
    public static void subjoinFirstLine(Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.ch.qos.logback.classic.spi.IThrowableProxy) arg2).getCommonFrames();
                    if (i0 <= 0) { block = 2; continue; }
                case 1:
                    o0 = "Caused by: ";
                    ((api.java.lang.StringBuilder) arg1).append(o0);
                case 2:
                    api.ch.qos.logback.classic.spi.ThrowableProxyUtil.subjoinExceptionMessage(arg1, arg2);
                    return;
            }
        }
    }

    /** subjoinFirstLine(Ljava/lang/StringBuilder;Ljava/lang/String;ILch/qos/logback/classic/spi/IThrowableProxy;)V */
    public static void subjoinFirstLine$2(Object arg1, Object arg2, int arg3, Object arg4) throws Throwable {
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg3 = arg3 + -1;
                    api.ch.qos.logback.classic.spi.ThrowableProxyUtil.indent(arg1, arg3);
                    if (arg2 == null) { block = 2; continue; }
                case 1:
                    ((api.java.lang.StringBuilder) arg1).append(arg2);
                case 2:
                    api.ch.qos.logback.classic.spi.ThrowableProxyUtil.subjoinExceptionMessage(arg1, arg4);
                    return;
            }
        }
    }

    /** subjoinFirstLineRootCauseFirst(Ljava/lang/StringBuilder;Lch/qos/logback/classic/spi/IThrowableProxy;)V */
    public static void subjoinFirstLineRootCauseFirst(Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.ch.qos.logback.classic.spi.IThrowableProxy) arg2).getCause();
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    o0 = "Wrapped by: ";
                    ((api.java.lang.StringBuilder) arg1).append(o0);
                case 2:
                    api.ch.qos.logback.classic.spi.ThrowableProxyUtil.subjoinExceptionMessage(arg1, arg2);
                    return;
            }
        }
    }

    /** subjoinPackagingData(Ljava/lang/StringBuilder;Lch/qos/logback/classic/spi/StackTraceElementProxy;)V */
    public static void subjoinPackagingData(Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        int i0 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg2 == null) { block = 7; continue; }
                case 1:
                    arg2 = ((api.ch.qos.logback.classic.spi.StackTraceElementProxy) arg2).getClassPackagingData();
                    if (arg2 == null) { block = 7; continue; }
                case 2:
                    i0 = ((api.ch.qos.logback.classic.spi.ClassPackagingData) arg2).isExact();
                    if (i0 != 0) { block = 5; continue; }
                case 3:
                    o0 = " ~[";
                case 4:
                    ((api.java.lang.StringBuilder) arg1).append(o0);
                    block = 6; continue;
                case 5:
                    o0 = " [";
                    block = 4; continue;
                case 6:
                    o0 = ((api.ch.qos.logback.classic.spi.ClassPackagingData) arg2).getCodeLocation();
                    ((api.java.lang.StringBuilder) arg1).append(o0);
                    i0 = 58;
                    ((api.java.lang.StringBuilder) arg1).append$3(i0);
                    arg2 = ((api.ch.qos.logback.classic.spi.ClassPackagingData) arg2).getVersion();
                    ((api.java.lang.StringBuilder) arg1).append(arg2);
                    iA1 = 93;
                    ((api.java.lang.StringBuilder) arg1).append$3(iA1);
                case 7:
                    return;
            }
        }
    }

    /** subjoinSTEP(Ljava/lang/StringBuilder;Lch/qos/logback/classic/spi/StackTraceElementProxy;)V */
    public static void subjoinSTEP(Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        o0 = ((api.ch.qos.logback.classic.spi.StackTraceElementProxy) arg2).$toString();
        ((api.java.lang.StringBuilder) arg1).append(o0);
        api.ch.qos.logback.classic.spi.ThrowableProxyUtil.subjoinPackagingData(arg1, arg2);
        return;
    }

    /** subjoinSTEPArray(Ljava/lang/StringBuilder;ILch/qos/logback/classic/spi/IThrowableProxy;)V */
    public static void subjoinSTEPArray(Object arg1, int arg2, Object arg3) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, oA1 = null;
        int i1 = 0, i2 = 0, iA2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.ch.qos.logback.classic.spi.IThrowableProxy) arg3).getStackTraceElementProxyArray();
                    iA2 = ((api.ch.qos.logback.classic.spi.IThrowableProxy) arg3).getCommonFrames();
                    i1 = 0;
                    o1 = null;
                case 1:
                    i2 = java.lang.reflect.Array.getLength(o0);
                    i2 = i2 - iA2;
                    if (i1 >= i2) { block = 3; continue; }
                case 2:
                    o2 = ((Object[]) o0)[i1];
                    api.ch.qos.logback.classic.spi.ThrowableProxyUtil.indent(arg1, arg2);
                    api.ch.qos.logback.classic.spi.ThrowableProxyUtil.subjoinSTEP(arg1, o2);
                    o2 = api.ch.qos.logback.core.CoreConstants.LINE_SEPARATOR;
                    ((api.java.lang.StringBuilder) arg1).append(o2);
                    i1 = i1 + 1;
                    block = 1; continue;
                case 3:
                    if (iA2 <= 0) { block = 5; continue; }
                case 4:
                    api.ch.qos.logback.classic.spi.ThrowableProxyUtil.indent(arg1, arg2);
                    oA1 = "... ";
                    ((api.java.lang.StringBuilder) arg1).append(oA1);
                    ((api.java.lang.StringBuilder) arg1).append(iA2);
                    oA1 = " common frames omitted";
                    ((api.java.lang.StringBuilder) arg1).append(oA1);
                    oA1 = api.ch.qos.logback.core.CoreConstants.LINE_SEPARATOR;
                    ((api.java.lang.StringBuilder) arg1).append(oA1);
                case 5:
                    return;
            }
        }
    }

    /** subjoinSTEPArray(Ljava/lang/StringBuilder;Lch/qos/logback/classic/spi/IThrowableProxy;)V */
    public static void subjoinSTEPArray$2(Object arg1, Object arg2) throws Throwable {
        int i0 = 0;
        i0 = 1;
        api.ch.qos.logback.classic.spi.ThrowableProxyUtil.subjoinSTEPArray(arg1, i0, arg2);
        return;
    }
}
