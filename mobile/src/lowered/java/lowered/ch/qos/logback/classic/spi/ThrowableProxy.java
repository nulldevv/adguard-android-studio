package lowered.ch.qos.logback.classic.spi;

/** ch.qos.logback.classic.spi.ThrowableProxy */
public final class ThrowableProxy {
    /** Ljava/lang/reflect/Method; */
    public static Object GET_SUPPRESSED_METHOD;
    /** [Lch/qos/logback/classic/spi/StackTraceElementProxy; */
    public static Object[] NO_STACK_TRACE;
    /** [Lch/qos/logback/classic/spi/ThrowableProxy; */
    public static Object[] NO_SUPPRESSED;
    public boolean calculatedPackageData;
    /** Lch/qos/logback/classic/spi/ThrowableProxy; */
    public Object cause;
    public String className;
    public int commonFrames;
    public String message;
    /** Lch/qos/logback/classic/spi/PackagingDataCalculator; */
    public transient Object packagingDataCalculator;
    /** [Lch/qos/logback/classic/spi/StackTraceElementProxy; */
    public Object[] stackTraceElementProxyArray;
    /** [Lch/qos/logback/classic/spi/ThrowableProxy; */
    public Object[] suppressed;
    /** Ljava/lang/Throwable; */
    public Object throwable;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 0;
                    o0 = null;
                case 1:
                    try {
                        o1 = api.java.lang.Throwable.class;
                        o2 = "getSuppressed";
                        o0 = ((api.java.lang.Class) o1).getMethod(o2, o0);
                    } catch (caught.api.java.lang.NoSuchMethodException error) {
                        caughtError = error;
                        block = 2; continue;
                    }
                case 2:
                    api.ch.qos.logback.classic.spi.ThrowableProxy.GET_SUPPRESSED_METHOD = o0;
                    i0 = 0;
                    o0 = null;
                    o1 = new api.ch.qos.logback.classic.spi.ThrowableProxy[i0];
                    api.ch.qos.logback.classic.spi.ThrowableProxy.NO_SUPPRESSED = o1;
                    o0 = new api.ch.qos.logback.classic.spi.StackTraceElementProxy[i0];
                    api.ch.qos.logback.classic.spi.ThrowableProxy.NO_STACK_TRACE = o0;
                    return;
            }
        }
    }

    /** <init>(Ljava/lang/Throwable;)V */
    public static void initialize(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i1 = 0;
        o0 = api.java.util.IdentityHashMap.$allocate();
        i1 = 1;
        ((api.java.util.IdentityHashMap) o0).$init(i1);
        o0 = api.java.util.Collections.newSetFromMap(o0);
        ((api.ch.qos.logback.classic.spi.ThrowableProxy) self).$init(arg1, o0);
        return;
    }

    /** <init>(Ljava/lang/Throwable;Ljava/util/Set;)V */
    public static void initialize$2(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i0 = 0, i1 = 0, i2 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.java.lang.Object) self).$init();
                    o0 = api.ch.qos.logback.classic.spi.ThrowableProxy.NO_SUPPRESSED;
                    ((api.ch.qos.logback.classic.spi.ThrowableProxy) self).suppressed = o0;
                    i0 = 0;
                    o0 = null;
                    ((api.ch.qos.logback.classic.spi.ThrowableProxy) self).calculatedPackageData = i0;
                    ((api.ch.qos.logback.classic.spi.ThrowableProxy) self).throwable = arg1;
                    o1 = ((api.java.lang.Object) arg1).$getClass();
                    o1 = ((api.java.lang.Class) o1).getName();
                    ((api.ch.qos.logback.classic.spi.ThrowableProxy) self).className = o1;
                    o1 = ((api.java.lang.Throwable) arg1).getMessage();
                    ((api.ch.qos.logback.classic.spi.ThrowableProxy) self).message = o1;
                    o1 = ((api.java.lang.Throwable) arg1).getStackTrace();
                    o1 = api.ch.qos.logback.classic.spi.ThrowableProxyUtil.steArrayToStepArray(o1);
                    ((api.ch.qos.logback.classic.spi.ThrowableProxy) self).stackTraceElementProxyArray = o1;
                    i1 = ((api.java.util.Set) arg2).contains(arg1);
                    if (i1 == 0) { block = 2; continue; }
                case 1:
                    arg2 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) arg2).$init();
                    o0 = "CIRCULAR REFERENCE:";
                    ((api.java.lang.StringBuilder) arg2).append(o0);
                    arg1 = ((api.java.lang.Object) arg1).$getClass();
                    arg1 = ((api.java.lang.Class) arg1).getName();
                    ((api.java.lang.StringBuilder) arg2).append(arg1);
                    arg1 = ((api.java.lang.StringBuilder) arg2).$toString();
                    ((api.ch.qos.logback.classic.spi.ThrowableProxy) self).className = arg1;
                    arg1 = api.ch.qos.logback.classic.spi.ThrowableProxy.NO_STACK_TRACE;
                    ((api.ch.qos.logback.classic.spi.ThrowableProxy) self).stackTraceElementProxyArray = arg1;
                    block = 12; continue;
                case 2:
                    ((api.java.util.Set) arg2).add(arg1);
                    o1 = ((api.java.lang.Throwable) arg1).getCause();
                    if (o1 == null) { block = 4; continue; }
                case 3:
                    o2 = api.ch.qos.logback.classic.spi.ThrowableProxy.$allocate();
                    ((api.ch.qos.logback.classic.spi.ThrowableProxy) o2).$init(o1, arg2);
                    ((api.ch.qos.logback.classic.spi.ThrowableProxy) self).cause = o2;
                    o1 = ((api.java.lang.Throwable) o1).getStackTrace();
                    o3 = ((api.ch.qos.logback.classic.spi.ThrowableProxy) self).stackTraceElementProxyArray;
                    i1 = api.ch.qos.logback.classic.spi.ThrowableProxyUtil.findNumberOfCommonFrames(o1, o3);
                    ((api.ch.qos.logback.classic.spi.ThrowableProxy) o2).commonFrames = i1;
                case 4:
                    o1 = api.ch.qos.logback.classic.spi.ThrowableProxy.GET_SUPPRESSED_METHOD;
                    if (o1 == null) { block = 12; continue; }
                case 5:
                    i2 = 0;
                    o2 = null;
                case 6:
                    try {
                        arg1 = ((api.java.lang.reflect.Method) o1).invoke(arg1, o2);
                        i1 = (arg1 instanceof api.java.lang.Throwable[] ? 1 : 0);
                        if (i1 == 0) { block = 12; continue; }
                    } catch (caught.api.java.lang.IllegalAccessException error) {
                        caughtError = error;
                        block = 12; continue;
                    } catch (caught.api.java.lang.reflect.InvocationTargetException error) {
                        caughtError = error;
                        block = 12; continue;
                    }
                case 7:
                    try {
                        arg1 = bridge.Runtime.cast(arg1, api.java.lang.Throwable[].class);
                        i1 = java.lang.reflect.Array.getLength(arg1);
                        if (i1 <= 0) { block = 12; continue; }
                    } catch (caught.api.java.lang.IllegalAccessException error) {
                        caughtError = error;
                        block = 12; continue;
                    } catch (caught.api.java.lang.reflect.InvocationTargetException error) {
                        caughtError = error;
                        block = 12; continue;
                    }
                case 8:
                    try {
                        i1 = java.lang.reflect.Array.getLength(arg1);
                        o1 = new api.ch.qos.logback.classic.spi.ThrowableProxy[i1];
                        ((api.ch.qos.logback.classic.spi.ThrowableProxy) self).suppressed = o1;
                    } catch (caught.api.java.lang.IllegalAccessException error) {
                        caughtError = error;
                        block = 12; continue;
                    } catch (caught.api.java.lang.reflect.InvocationTargetException error) {
                        caughtError = error;
                        block = 12; continue;
                    }
                case 9:
                    try {
                        i1 = java.lang.reflect.Array.getLength(arg1);
                        if (i0 >= i1) { block = 12; continue; }
                    } catch (caught.api.java.lang.IllegalAccessException error) {
                        caughtError = error;
                        block = 12; continue;
                    } catch (caught.api.java.lang.reflect.InvocationTargetException error) {
                        caughtError = error;
                        block = 12; continue;
                    }
                case 10:
                    try {
                        o1 = ((api.ch.qos.logback.classic.spi.ThrowableProxy) self).suppressed;
                        o2 = api.ch.qos.logback.classic.spi.ThrowableProxy.$allocate();
                        o3 = ((Object[]) arg1)[i0];
                        ((api.ch.qos.logback.classic.spi.ThrowableProxy) o2).$init(o3, arg2);
                        ((Object[]) o1)[i0] = o2;
                        o1 = ((api.ch.qos.logback.classic.spi.ThrowableProxy) self).suppressed;
                        o1 = ((Object[]) o1)[i0];
                        o2 = ((Object[]) arg1)[i0];
                        o2 = ((api.java.lang.Throwable) o2).getStackTrace();
                        o3 = ((api.ch.qos.logback.classic.spi.ThrowableProxy) self).stackTraceElementProxyArray;
                        i2 = api.ch.qos.logback.classic.spi.ThrowableProxyUtil.findNumberOfCommonFrames(o2, o3);
                        ((api.ch.qos.logback.classic.spi.ThrowableProxy) o1).commonFrames = i2;
                    } catch (caught.api.java.lang.IllegalAccessException error) {
                        caughtError = error;
                        block = 12; continue;
                    } catch (caught.api.java.lang.reflect.InvocationTargetException error) {
                        caughtError = error;
                        block = 12; continue;
                    }
                case 11:
                    i0 = i0 + 1;
                    block = 9; continue;
                case 12:
                    return;
            }
        }
    }

    /** calculatePackagingData()V */
    public static void calculatePackagingData(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.ch.qos.logback.classic.spi.ThrowableProxy) self).calculatedPackageData;
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    return;
                case 2:
                    o0 = ((api.ch.qos.logback.classic.spi.ThrowableProxy) self).getPackagingDataCalculator();
                    if (o0 == null) { block = 4; continue; }
                case 3:
                    i1 = 1;
                    ((api.ch.qos.logback.classic.spi.ThrowableProxy) self).calculatedPackageData = i1;
                    ((api.ch.qos.logback.classic.spi.PackagingDataCalculator) o0).calculate(self);
                case 4:
                    return;
            }
        }
    }

    /** fullDump()V */
    public static void fullDump(Object self) throws Throwable {
        Object o0 = null, o1 = null, o3 = null, o4 = null, o5 = null;
        int i2 = 0, i3 = 0, i6 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o0).$init();
                    o1 = ((api.ch.qos.logback.classic.spi.ThrowableProxy) self).stackTraceElementProxyArray;
                    i2 = java.lang.reflect.Array.getLength(o1);
                    i3 = 0;
                    o3 = null;
                case 1:
                    if (i3 >= i2) { block = 3; continue; }
                case 2:
                    o4 = ((Object[]) o1)[i3];
                    o5 = ((api.ch.qos.logback.classic.spi.StackTraceElementProxy) o4).$toString();
                    i6 = 9;
                    ((api.java.lang.StringBuilder) o0).append$3(i6);
                    ((api.java.lang.StringBuilder) o0).append(o5);
                    api.ch.qos.logback.classic.spi.ThrowableProxyUtil.subjoinPackagingData(o0, o4);
                    o4 = api.ch.qos.logback.core.CoreConstants.LINE_SEPARATOR;
                    ((api.java.lang.StringBuilder) o0).append(o4);
                    i3 = i3 + 1;
                    block = 1; continue;
                case 3:
                    o1 = api.java.lang.System.out;
                    o0 = ((api.java.lang.StringBuilder) o0).$toString();
                    ((api.java.io.PrintStream) o1).println(o0);
                    return;
            }
        }
    }

    /** getCause()Lch/qos/logback/classic/spi/IThrowableProxy; */
    public static Object getCause(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.ch.qos.logback.classic.spi.ThrowableProxy) self).cause;
        return o0;
    }

    /** getClassName()Ljava/lang/String; */
    public static Object getClassName(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.ch.qos.logback.classic.spi.ThrowableProxy) self).className;
        return o0;
    }

    /** getCommonFrames()I */
    public static int getCommonFrames(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.ch.qos.logback.classic.spi.ThrowableProxy) self).commonFrames;
        return i0;
    }

    /** getMessage()Ljava/lang/String; */
    public static Object getMessage(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.ch.qos.logback.classic.spi.ThrowableProxy) self).message;
        return o0;
    }

    /** getPackagingDataCalculator()Lch/qos/logback/classic/spi/PackagingDataCalculator; */
    public static Object getPackagingDataCalculator(Object self) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.ch.qos.logback.classic.spi.ThrowableProxy) self).throwable;
                    if (o0 == null) { block = 3; continue; }
                case 1:
                    o0 = ((api.ch.qos.logback.classic.spi.ThrowableProxy) self).packagingDataCalculator;
                    if (o0 != null) { block = 3; continue; }
                case 2:
                    o0 = api.ch.qos.logback.classic.spi.PackagingDataCalculator.$allocate();
                    ((api.ch.qos.logback.classic.spi.PackagingDataCalculator) o0).$init();
                    ((api.ch.qos.logback.classic.spi.ThrowableProxy) self).packagingDataCalculator = o0;
                case 3:
                    o0 = ((api.ch.qos.logback.classic.spi.ThrowableProxy) self).packagingDataCalculator;
                    return o0;
            }
        }
    }

    /** getStackTraceElementProxyArray()[Lch/qos/logback/classic/spi/StackTraceElementProxy; */
    public static Object getStackTraceElementProxyArray(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.ch.qos.logback.classic.spi.ThrowableProxy) self).stackTraceElementProxyArray;
        return o0;
    }

    /** getSuppressed()[Lch/qos/logback/classic/spi/IThrowableProxy; */
    public static Object getSuppressed(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.ch.qos.logback.classic.spi.ThrowableProxy) self).suppressed;
        return o0;
    }

    /** getThrowable()Ljava/lang/Throwable; */
    public static Object getThrowable(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.ch.qos.logback.classic.spi.ThrowableProxy) self).throwable;
        return o0;
    }
}
