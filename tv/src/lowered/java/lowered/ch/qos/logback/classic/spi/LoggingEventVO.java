package lowered.ch.qos.logback.classic.spi;

/** ch.qos.logback.classic.spi.LoggingEventVO */
public final class LoggingEventVO {
    public static final int NULL_ARGUMENT_ARRAY = -1;
    public static final String NULL_ARGUMENT_ARRAY_ELEMENT = "NULL_ARGUMENT_ARRAY_ELEMENT";
    public static final long serialVersionUID = 6553722650255690312L;
    /** [Ljava/lang/Object; */
    public transient Object[] argumentArray;
    /** [Ljava/lang/StackTraceElement; */
    public Object[] callerDataArray;
    public transient String formattedMessage;
    /** Lch/qos/logback/classic/Level; */
    public transient Object level;
    /** Lch/qos/logback/classic/spi/LoggerContextVO; */
    public Object loggerContextVO;
    public String loggerName;
    /** Lr8/f; */
    public Object marker;
    /** Ljava/util/Map; */
    public Object mdcPropertyMap;
    public String message;
    public String threadName;
    /** Lch/qos/logback/classic/spi/ThrowableProxyVO; */
    public Object throwableProxy;
    public long timeStamp;

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        ((api.java.lang.Object) self).$init();
        return;
    }

    /** build(Lch/qos/logback/classic/spi/ILoggingEvent;)Lch/qos/logback/classic/spi/LoggingEventVO; */
    public static Object build(Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        long l1 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.ch.qos.logback.classic.spi.LoggingEventVO.$allocate();
                    ((api.ch.qos.logback.classic.spi.LoggingEventVO) o0).$init();
                    o1 = ((api.ch.qos.logback.classic.spi.ILoggingEvent) arg1).getLoggerName();
                    ((api.ch.qos.logback.classic.spi.LoggingEventVO) o0).loggerName = o1;
                    o1 = ((api.ch.qos.logback.classic.spi.ILoggingEvent) arg1).getLoggerContextVO();
                    ((api.ch.qos.logback.classic.spi.LoggingEventVO) o0).loggerContextVO = o1;
                    o1 = ((api.ch.qos.logback.classic.spi.ILoggingEvent) arg1).getThreadName();
                    ((api.ch.qos.logback.classic.spi.LoggingEventVO) o0).threadName = o1;
                    o1 = ((api.ch.qos.logback.classic.spi.ILoggingEvent) arg1).getLevel();
                    ((api.ch.qos.logback.classic.spi.LoggingEventVO) o0).level = o1;
                    o1 = ((api.ch.qos.logback.classic.spi.ILoggingEvent) arg1).getMessage();
                    ((api.ch.qos.logback.classic.spi.LoggingEventVO) o0).message = o1;
                    o1 = ((api.ch.qos.logback.classic.spi.ILoggingEvent) arg1).getArgumentArray();
                    ((api.ch.qos.logback.classic.spi.LoggingEventVO) o0).argumentArray = o1;
                    o1 = ((api.ch.qos.logback.classic.spi.ILoggingEvent) arg1).getMarker();
                    ((api.ch.qos.logback.classic.spi.LoggingEventVO) o0).marker = o1;
                    o1 = ((api.ch.qos.logback.classic.spi.ILoggingEvent) arg1).getMDCPropertyMap();
                    ((api.ch.qos.logback.classic.spi.LoggingEventVO) o0).mdcPropertyMap = o1;
                    l1 = ((api.ch.qos.logback.classic.spi.ILoggingEvent) arg1).getTimeStamp();
                    ((api.ch.qos.logback.classic.spi.LoggingEventVO) o0).timeStamp = l1;
                    o1 = ((api.ch.qos.logback.classic.spi.ILoggingEvent) arg1).getThrowableProxy();
                    o1 = api.ch.qos.logback.classic.spi.ThrowableProxyVO.build(o1);
                    ((api.ch.qos.logback.classic.spi.LoggingEventVO) o0).throwableProxy = o1;
                    i1 = ((api.ch.qos.logback.classic.spi.ILoggingEvent) arg1).hasCallerData();
                    if (i1 == 0) { block = 2; continue; }
                case 1:
                    arg1 = ((api.ch.qos.logback.classic.spi.ILoggingEvent) arg1).getCallerData();
                    ((api.ch.qos.logback.classic.spi.LoggingEventVO) o0).callerDataArray = arg1;
                case 2:
                    return o0;
            }
        }
    }

    /** readObject(Ljava/io/ObjectInputStream;)V */
    public static void readObject(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i0 = 0, i1 = 0, i3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.java.io.ObjectInputStream) arg1).defaultReadObject();
                    i0 = ((api.java.io.ObjectInputStream) arg1).readInt();
                    o0 = api.ch.qos.logback.classic.Level.toLevel(i0);
                    ((api.ch.qos.logback.classic.spi.LoggingEventVO) self).level = o0;
                    i0 = ((api.java.io.ObjectInputStream) arg1).readInt();
                    i1 = -1;
                    if (i0 == i1) { block = 6; continue; }
                case 1:
                    o1 = new api.java.lang.String[i0];
                    ((api.ch.qos.logback.classic.spi.LoggingEventVO) self).argumentArray = o1;
                    i1 = 0;
                    o1 = null;
                case 2:
                    if (i1 >= i0) { block = 6; continue; }
                case 3:
                    o2 = ((api.java.io.ObjectInputStream) arg1).readObject();
                    o3 = "NULL_ARGUMENT_ARRAY_ELEMENT";
                    i3 = ((api.java.lang.String) o3).$equals(o2);
                    if (i3 != 0) { block = 5; continue; }
                case 4:
                    o3 = ((api.ch.qos.logback.classic.spi.LoggingEventVO) self).argumentArray;
                    ((Object[]) o3)[i1] = o2;
                case 5:
                    i1 = i1 + 1;
                    block = 2; continue;
                case 6:
                    return;
            }
        }
    }

    /** writeObject(Ljava/io/ObjectOutputStream;)V */
    public static void writeObject(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.java.io.ObjectOutputStream) arg1).defaultWriteObject();
                    o0 = ((api.ch.qos.logback.classic.spi.LoggingEventVO) self).level;
                    i0 = ((api.ch.qos.logback.classic.Level) o0).levelInt;
                    ((api.java.io.ObjectOutputStream) arg1).writeInt(i0);
                    o0 = ((api.ch.qos.logback.classic.spi.LoggingEventVO) self).argumentArray;
                    if (o0 == null) { block = 8; continue; }
                case 1:
                    i0 = java.lang.reflect.Array.getLength(o0);
                    ((api.java.io.ObjectOutputStream) arg1).writeInt(i0);
                    i0 = 0;
                    o0 = null;
                case 2:
                    o1 = ((api.ch.qos.logback.classic.spi.LoggingEventVO) self).argumentArray;
                    i2 = java.lang.reflect.Array.getLength(o1);
                    if (i0 >= i2) { block = 9; continue; }
                case 3:
                    o1 = ((Object[]) o1)[i0];
                    if (o1 == null) { block = 6; continue; }
                case 4:
                    o1 = ((api.java.lang.Object) o1).$toString();
                case 5:
                    ((api.java.io.ObjectOutputStream) arg1).writeObject(o1);
                    block = 7; continue;
                case 6:
                    o1 = "NULL_ARGUMENT_ARRAY_ELEMENT";
                    block = 5; continue;
                case 7:
                    i0 = i0 + 1;
                    block = 2; continue;
                case 8:
                    i0 = -1;
                    ((api.java.io.ObjectOutputStream) arg1).writeInt(i0);
                case 9:
                    return;
            }
        }
    }

    /** equals(Ljava/lang/Object;)Z */
    public static int $equals(Object self, Object arg1) throws Throwable {
        Object o1 = null, o2 = null, o3 = null;
        int i0 = 0, i1 = 0, i2 = 0, iA1 = 0;
        long l2 = 0L, l4 = 0L;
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
                    arg1 = bridge.Runtime.cast(arg1, api.ch.qos.logback.classic.spi.LoggingEventVO.class);
                    o2 = ((api.ch.qos.logback.classic.spi.LoggingEventVO) self).message;
                    if (o2 != null) { block = 9; continue; }
                case 7:
                    o2 = ((api.ch.qos.logback.classic.spi.LoggingEventVO) arg1).message;
                    if (o2 == null) { block = 11; continue; }
                case 8:
                    return i1;
                case 9:
                    o3 = ((api.ch.qos.logback.classic.spi.LoggingEventVO) arg1).message;
                    i2 = ((api.java.lang.String) o2).$equals(o3);
                    if (i2 != 0) { block = 11; continue; }
                case 10:
                    return i1;
                case 11:
                    o2 = ((api.ch.qos.logback.classic.spi.LoggingEventVO) self).loggerName;
                    if (o2 != null) { block = 14; continue; }
                case 12:
                    o2 = ((api.ch.qos.logback.classic.spi.LoggingEventVO) arg1).loggerName;
                    if (o2 == null) { block = 16; continue; }
                case 13:
                    return i1;
                case 14:
                    o3 = ((api.ch.qos.logback.classic.spi.LoggingEventVO) arg1).loggerName;
                    i2 = ((api.java.lang.String) o2).$equals(o3);
                    if (i2 != 0) { block = 16; continue; }
                case 15:
                    return i1;
                case 16:
                    o2 = ((api.ch.qos.logback.classic.spi.LoggingEventVO) self).threadName;
                    if (o2 != null) { block = 19; continue; }
                case 17:
                    o2 = ((api.ch.qos.logback.classic.spi.LoggingEventVO) arg1).threadName;
                    if (o2 == null) { block = 21; continue; }
                case 18:
                    return i1;
                case 19:
                    o3 = ((api.ch.qos.logback.classic.spi.LoggingEventVO) arg1).threadName;
                    i2 = ((api.java.lang.String) o2).$equals(o3);
                    if (i2 != 0) { block = 21; continue; }
                case 20:
                    return i1;
                case 21:
                    l2 = ((api.ch.qos.logback.classic.spi.LoggingEventVO) self).timeStamp;
                    l4 = ((api.ch.qos.logback.classic.spi.LoggingEventVO) arg1).timeStamp;
                    i2 = Long.compare(l2, l4);
                    if (i2 == 0) { block = 23; continue; }
                case 22:
                    return i1;
                case 23:
                    o2 = ((api.ch.qos.logback.classic.spi.LoggingEventVO) self).marker;
                    if (o2 != null) { block = 26; continue; }
                case 24:
                    o2 = ((api.ch.qos.logback.classic.spi.LoggingEventVO) arg1).marker;
                    if (o2 == null) { block = 28; continue; }
                case 25:
                    return i1;
                case 26:
                    o3 = ((api.ch.qos.logback.classic.spi.LoggingEventVO) arg1).marker;
                    i2 = ((api.r8.Marker) o2).$equals(o3);
                    if (i2 != 0) { block = 28; continue; }
                case 27:
                    return i1;
                case 28:
                    o2 = ((api.ch.qos.logback.classic.spi.LoggingEventVO) self).mdcPropertyMap;
                    arg1 = ((api.ch.qos.logback.classic.spi.LoggingEventVO) arg1).mdcPropertyMap;
                    if (o2 != null) { block = 31; continue; }
                case 29:
                    if (arg1 == null) { block = 33; continue; }
                case 30:
                    return i1;
                case 31:
                    iA1 = ((api.java.util.Map) o2).$equals(arg1);
                    if (iA1 != 0) { block = 33; continue; }
                case 32:
                    return i1;
                case 33:
                    return i0;
            }
        }
    }

    /** getArgumentArray()[Ljava/lang/Object; */
    public static Object getArgumentArray(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.ch.qos.logback.classic.spi.LoggingEventVO) self).argumentArray;
        return o0;
    }

    /** getCallerData()[Ljava/lang/StackTraceElement; */
    public static Object getCallerData(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.ch.qos.logback.classic.spi.LoggingEventVO) self).callerDataArray;
        return o0;
    }

    /** getContextBirthTime()J */
    public static long getContextBirthTime(Object self) throws Throwable {
        Object o0 = null;
        long l0 = 0L;
        o0 = ((api.ch.qos.logback.classic.spi.LoggingEventVO) self).loggerContextVO;
        l0 = ((api.ch.qos.logback.classic.spi.LoggerContextVO) o0).getBirthTime();
        return l0;
    }

    /** getContextLoggerRemoteView()Lch/qos/logback/classic/spi/LoggerContextVO; */
    public static Object getContextLoggerRemoteView(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.ch.qos.logback.classic.spi.LoggingEventVO) self).loggerContextVO;
        return o0;
    }

    /** getFormattedMessage()Ljava/lang/String; */
    public static Object getFormattedMessage(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.ch.qos.logback.classic.spi.LoggingEventVO) self).formattedMessage;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    return o0;
                case 2:
                    o0 = ((api.ch.qos.logback.classic.spi.LoggingEventVO) self).argumentArray;
                    if (o0 == null) { block = 5; continue; }
                case 3:
                    o1 = ((api.ch.qos.logback.classic.spi.LoggingEventVO) self).message;
                    o0 = api.t8.MessageFormatter.a(o1, o0);
                    o0 = ((api.t8.FormattingTuple) o0).a();
                case 4:
                    ((api.ch.qos.logback.classic.spi.LoggingEventVO) self).formattedMessage = o0;
                    block = 6; continue;
                case 5:
                    o0 = ((api.ch.qos.logback.classic.spi.LoggingEventVO) self).message;
                    block = 4; continue;
                case 6:
                    o0 = ((api.ch.qos.logback.classic.spi.LoggingEventVO) self).formattedMessage;
                    return o0;
            }
        }
    }

    /** getLevel()Lch/qos/logback/classic/Level; */
    public static Object getLevel(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.ch.qos.logback.classic.spi.LoggingEventVO) self).level;
        return o0;
    }

    /** getLoggerContextVO()Lch/qos/logback/classic/spi/LoggerContextVO; */
    public static Object getLoggerContextVO(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.ch.qos.logback.classic.spi.LoggingEventVO) self).loggerContextVO;
        return o0;
    }

    /** getLoggerName()Ljava/lang/String; */
    public static Object getLoggerName(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.ch.qos.logback.classic.spi.LoggingEventVO) self).loggerName;
        return o0;
    }

    /** getMDCPropertyMap()Ljava/util/Map; */
    public static Object getMDCPropertyMap(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.ch.qos.logback.classic.spi.LoggingEventVO) self).mdcPropertyMap;
        return o0;
    }

    /** getMarker()Lr8/f; */
    public static Object getMarker(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.ch.qos.logback.classic.spi.LoggingEventVO) self).marker;
        return o0;
    }

    /** getMdc()Ljava/util/Map; */
    public static Object getMdc(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.ch.qos.logback.classic.spi.LoggingEventVO) self).mdcPropertyMap;
        return o0;
    }

    /** getMessage()Ljava/lang/String; */
    public static Object getMessage(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.ch.qos.logback.classic.spi.LoggingEventVO) self).message;
        return o0;
    }

    /** getThreadName()Ljava/lang/String; */
    public static Object getThreadName(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.ch.qos.logback.classic.spi.LoggingEventVO) self).threadName;
        return o0;
    }

    /** getThrowableProxy()Lch/qos/logback/classic/spi/IThrowableProxy; */
    public static Object getThrowableProxy(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.ch.qos.logback.classic.spi.LoggingEventVO) self).throwableProxy;
        return o0;
    }

    /** getTimeStamp()J */
    public static long getTimeStamp(Object self) throws Throwable {
        long l0 = 0L;
        l0 = ((api.ch.qos.logback.classic.spi.LoggingEventVO) self).timeStamp;
        return l0;
    }

    /** hasCallerData()Z */
    public static int hasCallerData(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.ch.qos.logback.classic.spi.LoggingEventVO) self).callerDataArray;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    i0 = 1;
                    block = 3; continue;
                case 2:
                    i0 = 0;
                    o0 = null;
                case 3:
                    return i0;
            }
        }
    }

    /** hashCode()I */
    public static int $hashCode(Object self) throws Throwable {
        Object o0 = null, o1 = null, o3 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0;
        long l1 = 0L, l3 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.ch.qos.logback.classic.spi.LoggingEventVO) self).message;
                    i1 = 0;
                    o1 = null;
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    i0 = i1;
                    block = 3; continue;
                case 2:
                    i0 = ((api.java.lang.String) o0).$hashCode();
                case 3:
                    i2 = 31;
                    i0 = i0 + i2;
                    i0 = i0 * i2;
                    o3 = ((api.ch.qos.logback.classic.spi.LoggingEventVO) self).threadName;
                    if (o3 != null) { block = 5; continue; }
                case 4:
                    block = 6; continue;
                case 5:
                    i1 = ((api.java.lang.String) o3).$hashCode();
                case 6:
                    i0 = i0 + i1;
                    i0 = i0 * i2;
                    l1 = ((api.ch.qos.logback.classic.spi.LoggingEventVO) self).timeStamp;
                    i3 = 32;
                    l3 = l1 >>> i3;
                    l1 = l1 ^ l3;
                    i1 = (int) l1;
                    i0 = i0 + i1;
                    return i0;
            }
        }
    }

    /** prepareForDeferredProcessing()V */
    public static void prepareForDeferredProcessing(Object self) throws Throwable {
        return;
    }
}
