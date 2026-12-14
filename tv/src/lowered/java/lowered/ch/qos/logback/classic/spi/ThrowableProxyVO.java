package lowered.ch.qos.logback.classic.spi;

/** ch.qos.logback.classic.spi.ThrowableProxyVO */
public final class ThrowableProxyVO {
    public static final long serialVersionUID = -773438177285807139L;
    /** Lch/qos/logback/classic/spi/IThrowableProxy; */
    public Object cause;
    public String className;
    public int commonFramesCount;
    public String message;
    /** [Lch/qos/logback/classic/spi/StackTraceElementProxy; */
    public Object[] stackTraceElementProxyArray;
    /** [Lch/qos/logback/classic/spi/IThrowableProxy; */
    public Object[] suppressed;

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        ((api.java.lang.Object) self).$init();
        return;
    }

    /** build(Lch/qos/logback/classic/spi/IThrowableProxy;)Lch/qos/logback/classic/spi/ThrowableProxyVO; */
    public static Object build(Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i1 = 0, i2 = 0, iA0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg1 != null) { block = 2; continue; }
                case 1:
                    iA0 = 0;
                    arg1 = null;
                    return arg1;
                case 2:
                    o0 = api.ch.qos.logback.classic.spi.ThrowableProxyVO.$allocate();
                    ((api.ch.qos.logback.classic.spi.ThrowableProxyVO) o0).$init();
                    o1 = ((api.ch.qos.logback.classic.spi.IThrowableProxy) arg1).getClassName();
                    ((api.ch.qos.logback.classic.spi.ThrowableProxyVO) o0).className = o1;
                    o1 = ((api.ch.qos.logback.classic.spi.IThrowableProxy) arg1).getMessage();
                    ((api.ch.qos.logback.classic.spi.ThrowableProxyVO) o0).message = o1;
                    i1 = ((api.ch.qos.logback.classic.spi.IThrowableProxy) arg1).getCommonFrames();
                    ((api.ch.qos.logback.classic.spi.ThrowableProxyVO) o0).commonFramesCount = i1;
                    o1 = ((api.ch.qos.logback.classic.spi.IThrowableProxy) arg1).getStackTraceElementProxyArray();
                    ((api.ch.qos.logback.classic.spi.ThrowableProxyVO) o0).stackTraceElementProxyArray = o1;
                    o1 = ((api.ch.qos.logback.classic.spi.IThrowableProxy) arg1).getCause();
                    if (o1 == null) { block = 4; continue; }
                case 3:
                    o1 = api.ch.qos.logback.classic.spi.ThrowableProxyVO.build(o1);
                    ((api.ch.qos.logback.classic.spi.ThrowableProxyVO) o0).cause = o1;
                case 4:
                    arg1 = ((api.ch.qos.logback.classic.spi.IThrowableProxy) arg1).getSuppressed();
                    if (arg1 == null) { block = 8; continue; }
                case 5:
                    i1 = java.lang.reflect.Array.getLength(arg1);
                    o1 = new api.ch.qos.logback.classic.spi.IThrowableProxy[i1];
                    ((api.ch.qos.logback.classic.spi.ThrowableProxyVO) o0).suppressed = o1;
                    i1 = 0;
                    o1 = null;
                case 6:
                    i2 = java.lang.reflect.Array.getLength(arg1);
                    if (i1 >= i2) { block = 8; continue; }
                case 7:
                    o2 = ((api.ch.qos.logback.classic.spi.ThrowableProxyVO) o0).suppressed;
                    o3 = ((Object[]) arg1)[i1];
                    o3 = api.ch.qos.logback.classic.spi.ThrowableProxyVO.build(o3);
                    ((Object[]) o2)[i1] = o3;
                    i1 = i1 + 1;
                    block = 6; continue;
                case 8:
                    return o0;
            }
        }
    }

    /** equals(Ljava/lang/Object;)Z */
    public static int $equals(Object self, Object arg1) throws Throwable {
        Object o1 = null, o2 = null, o3 = null;
        int i0 = 0, i1 = 0, i2 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 1;
                    if (self != arg1) { block = 2; continue; }
                case 1:
                    return i0;
                case 2:
                    i1 = 0;
                    o1 = null;
                    if (arg1 != null) { block = 4; continue; }
                case 3:
                    return i1;
                case 4:
                    o2 = ((api.java.lang.Object) self).$getClass();
                    o3 = ((api.java.lang.Object) arg1).$getClass();
                    if (o2 == o3) { block = 6; continue; }
                case 5:
                    return i1;
                case 6:
                    arg1 = bridge.Runtime.cast(arg1, api.ch.qos.logback.classic.spi.ThrowableProxyVO.class);
                    o2 = ((api.ch.qos.logback.classic.spi.ThrowableProxyVO) self).className;
                    if (o2 != null) { block = 9; continue; }
                case 7:
                    o2 = ((api.ch.qos.logback.classic.spi.ThrowableProxyVO) arg1).className;
                    if (o2 == null) { block = 11; continue; }
                case 8:
                    return i1;
                case 9:
                    o3 = ((api.ch.qos.logback.classic.spi.ThrowableProxyVO) arg1).className;
                    i2 = ((api.java.lang.String) o2).$equals(o3);
                    if (i2 != 0) { block = 11; continue; }
                case 10:
                    return i1;
                case 11:
                    o2 = ((api.ch.qos.logback.classic.spi.ThrowableProxyVO) self).stackTraceElementProxyArray;
                    o3 = ((api.ch.qos.logback.classic.spi.ThrowableProxyVO) arg1).stackTraceElementProxyArray;
                    i2 = api.java.util.Arrays.$equals$2(o2, o3);
                    if (i2 != 0) { block = 13; continue; }
                case 12:
                    return i1;
                case 13:
                    o2 = ((api.ch.qos.logback.classic.spi.ThrowableProxyVO) self).suppressed;
                    o3 = ((api.ch.qos.logback.classic.spi.ThrowableProxyVO) arg1).suppressed;
                    i2 = api.java.util.Arrays.$equals$2(o2, o3);
                    if (i2 != 0) { block = 15; continue; }
                case 14:
                    return i1;
                case 15:
                    o2 = ((api.ch.qos.logback.classic.spi.ThrowableProxyVO) self).cause;
                    arg1 = ((api.ch.qos.logback.classic.spi.ThrowableProxyVO) arg1).cause;
                    if (o2 != null) { block = 18; continue; }
                case 16:
                    if (arg1 == null) { block = 20; continue; }
                case 17:
                    return i1;
                case 18:
                    iA1 = ((api.java.lang.Object) o2).$equals(arg1);
                    if (iA1 != 0) { block = 20; continue; }
                case 19:
                    return i1;
                case 20:
                    return i0;
            }
        }
    }

    /** getCause()Lch/qos/logback/classic/spi/IThrowableProxy; */
    public static Object getCause(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.ch.qos.logback.classic.spi.ThrowableProxyVO) self).cause;
        return o0;
    }

    /** getClassName()Ljava/lang/String; */
    public static Object getClassName(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.ch.qos.logback.classic.spi.ThrowableProxyVO) self).className;
        return o0;
    }

    /** getCommonFrames()I */
    public static int getCommonFrames(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.ch.qos.logback.classic.spi.ThrowableProxyVO) self).commonFramesCount;
        return i0;
    }

    /** getMessage()Ljava/lang/String; */
    public static Object getMessage(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.ch.qos.logback.classic.spi.ThrowableProxyVO) self).message;
        return o0;
    }

    /** getStackTraceElementProxyArray()[Lch/qos/logback/classic/spi/StackTraceElementProxy; */
    public static Object getStackTraceElementProxyArray(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.ch.qos.logback.classic.spi.ThrowableProxyVO) self).stackTraceElementProxyArray;
        return o0;
    }

    /** getSuppressed()[Lch/qos/logback/classic/spi/IThrowableProxy; */
    public static Object getSuppressed(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.ch.qos.logback.classic.spi.ThrowableProxyVO) self).suppressed;
        return o0;
    }

    /** hashCode()I */
    public static int $hashCode(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.ch.qos.logback.classic.spi.ThrowableProxyVO) self).className;
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    i0 = 0;
                    o0 = null;
                    block = 3; continue;
                case 2:
                    i0 = ((api.java.lang.String) o0).$hashCode();
                case 3:
                    i1 = 31;
                    i1 = i1 + i0;
                    return i1;
            }
        }
    }
}
