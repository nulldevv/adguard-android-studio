package lowered.ch.qos.logback.classic.spi;

/** ch.qos.logback.classic.spi.LoggingEvent */
public final class LoggingEvent {
    /** [Ljava/lang/Object; */
    public transient Object[] argumentArray;
    /** [Ljava/lang/StackTraceElement; */
    public Object[] callerDataArray;
    public transient String formattedMessage;
    public transient String fqnOfLoggerClass;
    /** Lch/qos/logback/classic/Level; */
    public transient Object level;
    /** Lch/qos/logback/classic/LoggerContext; */
    public Object loggerContext;
    /** Lch/qos/logback/classic/spi/LoggerContextVO; */
    public Object loggerContextVO;
    public String loggerName;
    /** Lr8/f; */
    public Object marker;
    /** Ljava/util/Map; */
    public Object mdcPropertyMap;
    public String message;
    public String threadName;
    /** Lch/qos/logback/classic/spi/ThrowableProxy; */
    public Object throwableProxy;
    public long timeStamp;

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        ((api.java.lang.Object) self).$init();
        return;
    }

    /** <init>(Ljava/lang/String;Lch/qos/logback/classic/Logger;Lch/qos/logback/classic/Level;Ljava/lang/String;Ljava/lang/Throwable;[Ljava/lang/Object;)V */
    public static void initialize$2(Object self, Object arg1, Object arg2, Object arg3, Object arg4, Object arg5, Object arg6) throws Throwable {
        int iA1 = 0;
        long lA1 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.java.lang.Object) self).$init();
                    ((api.ch.qos.logback.classic.spi.LoggingEvent) self).fqnOfLoggerClass = arg1;
                    arg1 = ((api.ch.qos.logback.classic.Logger) arg2).getName();
                    ((api.ch.qos.logback.classic.spi.LoggingEvent) self).loggerName = arg1;
                    arg1 = ((api.ch.qos.logback.classic.Logger) arg2).getLoggerContext();
                    ((api.ch.qos.logback.classic.spi.LoggingEvent) self).loggerContext = arg1;
                    arg1 = ((api.ch.qos.logback.classic.LoggerContext) arg1).getLoggerContextRemoteView();
                    ((api.ch.qos.logback.classic.spi.LoggingEvent) self).loggerContextVO = arg1;
                    ((api.ch.qos.logback.classic.spi.LoggingEvent) self).level = arg3;
                    ((api.ch.qos.logback.classic.spi.LoggingEvent) self).message = arg4;
                    ((api.ch.qos.logback.classic.spi.LoggingEvent) self).argumentArray = arg6;
                    if (arg5 != null) { block = 2; continue; }
                case 1:
                    arg5 = ((api.ch.qos.logback.classic.spi.LoggingEvent) self).extractThrowableAnRearrangeArguments(arg6);
                case 2:
                    if (arg5 == null) { block = 5; continue; }
                case 3:
                    arg1 = api.ch.qos.logback.classic.spi.ThrowableProxy.$allocate();
                    ((api.ch.qos.logback.classic.spi.ThrowableProxy) arg1).$init(arg5);
                    ((api.ch.qos.logback.classic.spi.LoggingEvent) self).throwableProxy = arg1;
                    arg1 = ((api.ch.qos.logback.classic.Logger) arg2).getLoggerContext();
                    iA1 = ((api.ch.qos.logback.classic.LoggerContext) arg1).isPackagingDataEnabled();
                    if (iA1 == 0) { block = 5; continue; }
                case 4:
                    arg1 = ((api.ch.qos.logback.classic.spi.LoggingEvent) self).throwableProxy;
                    ((api.ch.qos.logback.classic.spi.ThrowableProxy) arg1).calculatePackagingData();
                case 5:
                    lA1 = api.java.lang.System.currentTimeMillis();
                    ((api.ch.qos.logback.classic.spi.LoggingEvent) self).timeStamp = lA1;
                    return;
            }
        }
    }

    /** extractThrowableAnRearrangeArguments([Ljava/lang/Object;)Ljava/lang/Throwable; */
    public static Object extractThrowableAnRearrangeArguments(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.ch.qos.logback.classic.spi.EventArgUtil.extractThrowable(arg1);
                    i1 = api.ch.qos.logback.classic.spi.EventArgUtil.successfulExtraction(o0);
                    if (i1 == 0) { block = 2; continue; }
                case 1:
                    arg1 = api.ch.qos.logback.classic.spi.EventArgUtil.trimmedCopy(arg1);
                    ((api.ch.qos.logback.classic.spi.LoggingEvent) self).argumentArray = arg1;
                case 2:
                    return o0;
            }
        }
    }

    /** writeObject(Ljava/io/ObjectOutputStream;)V */
    public static void writeObject(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        arg1 = api.java.lang.UnsupportedOperationException.$allocate();
        o0 = api.java.lang.StringBuilder.$allocate();
        ((api.java.lang.StringBuilder) o0).$init();
        o1 = ((api.java.lang.Object) self).$getClass();
        ((api.java.lang.StringBuilder) o0).append$2(o1);
        o1 = " does not support serialization. Use LoggerEventVO instance instead. See also LoggerEventVO.build method.";
        ((api.java.lang.StringBuilder) o0).append(o1);
        o0 = ((api.java.lang.StringBuilder) o0).$toString();
        ((api.java.lang.UnsupportedOperationException) arg1).$init(o0);
        throw (Throwable) arg1;
    }

    /** getArgumentArray()[Ljava/lang/Object; */
    public static Object getArgumentArray(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.ch.qos.logback.classic.spi.LoggingEvent) self).argumentArray;
        return o0;
    }

    /** getCallerData()[Ljava/lang/StackTraceElement; */
    public static Object getCallerData(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.ch.qos.logback.classic.spi.LoggingEvent) self).callerDataArray;
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    o0 = api.java.lang.Throwable.$allocate();
                    ((api.java.lang.Throwable) o0).$init();
                    o1 = ((api.ch.qos.logback.classic.spi.LoggingEvent) self).fqnOfLoggerClass;
                    o2 = ((api.ch.qos.logback.classic.spi.LoggingEvent) self).loggerContext;
                    i2 = ((api.ch.qos.logback.classic.LoggerContext) o2).getMaxCallerDataDepth();
                    o3 = ((api.ch.qos.logback.classic.spi.LoggingEvent) self).loggerContext;
                    o3 = ((api.ch.qos.logback.classic.LoggerContext) o3).getFrameworkPackages();
                    o0 = api.ch.qos.logback.classic.spi.CallerData.extract(o0, o1, i2, o3);
                    ((api.ch.qos.logback.classic.spi.LoggingEvent) self).callerDataArray = o0;
                case 2:
                    o0 = ((api.ch.qos.logback.classic.spi.LoggingEvent) self).callerDataArray;
                    return o0;
            }
        }
    }

    /** getContextBirthTime()J */
    public static long getContextBirthTime(Object self) throws Throwable {
        Object o0 = null;
        long l0 = 0L;
        o0 = ((api.ch.qos.logback.classic.spi.LoggingEvent) self).loggerContextVO;
        l0 = ((api.ch.qos.logback.classic.spi.LoggerContextVO) o0).getBirthTime();
        return l0;
    }

    /** getFormattedMessage()Ljava/lang/String; */
    public static Object getFormattedMessage(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.ch.qos.logback.classic.spi.LoggingEvent) self).formattedMessage;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    return o0;
                case 2:
                    o0 = ((api.ch.qos.logback.classic.spi.LoggingEvent) self).argumentArray;
                    if (o0 == null) { block = 5; continue; }
                case 3:
                    o1 = ((api.ch.qos.logback.classic.spi.LoggingEvent) self).message;
                    o0 = api.t8.e.a(o1, o0);
                    o0 = ((api.t8.c) o0).a();
                case 4:
                    ((api.ch.qos.logback.classic.spi.LoggingEvent) self).formattedMessage = o0;
                    block = 6; continue;
                case 5:
                    o0 = ((api.ch.qos.logback.classic.spi.LoggingEvent) self).message;
                    block = 4; continue;
                case 6:
                    o0 = ((api.ch.qos.logback.classic.spi.LoggingEvent) self).formattedMessage;
                    return o0;
            }
        }
    }

    /** getLevel()Lch/qos/logback/classic/Level; */
    public static Object getLevel(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.ch.qos.logback.classic.spi.LoggingEvent) self).level;
        return o0;
    }

    /** getLoggerContextVO()Lch/qos/logback/classic/spi/LoggerContextVO; */
    public static Object getLoggerContextVO(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.ch.qos.logback.classic.spi.LoggingEvent) self).loggerContextVO;
        return o0;
    }

    /** getLoggerName()Ljava/lang/String; */
    public static Object getLoggerName(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.ch.qos.logback.classic.spi.LoggingEvent) self).loggerName;
        return o0;
    }

    /** getMDCPropertyMap()Ljava/util/Map; */
    public static Object getMDCPropertyMap(Object self) throws Throwable {
        Object o0 = null;
        int i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.ch.qos.logback.classic.spi.LoggingEvent) self).mdcPropertyMap;
                    if (o0 != null) { block = 5; continue; }
                case 1:
                    o0 = api.r8.e.c();
                    i1 = (o0 instanceof api.ch.qos.logback.classic.util.LogbackMDCAdapter ? 1 : 0);
                    if (i1 == 0) { block = 4; continue; }
                case 2:
                    o0 = bridge.Runtime.cast(o0, api.ch.qos.logback.classic.util.LogbackMDCAdapter.class);
                    o0 = ((api.ch.qos.logback.classic.util.LogbackMDCAdapter) o0).getPropertyMap();
                case 3:
                    ((api.ch.qos.logback.classic.spi.LoggingEvent) self).mdcPropertyMap = o0;
                    block = 5; continue;
                case 4:
                    o0 = ((api.v8.a) o0).getCopyOfContextMap();
                    block = 3; continue;
                case 5:
                    o0 = ((api.ch.qos.logback.classic.spi.LoggingEvent) self).mdcPropertyMap;
                    if (o0 != null) { block = 7; continue; }
                case 6:
                    o0 = api.java.util.Collections.emptyMap();
                    ((api.ch.qos.logback.classic.spi.LoggingEvent) self).mdcPropertyMap = o0;
                case 7:
                    o0 = ((api.ch.qos.logback.classic.spi.LoggingEvent) self).mdcPropertyMap;
                    return o0;
            }
        }
    }

    /** getMarker()Lr8/f; */
    public static Object getMarker(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.ch.qos.logback.classic.spi.LoggingEvent) self).marker;
        return o0;
    }

    /** getMdc()Ljava/util/Map; */
    public static Object getMdc(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.ch.qos.logback.classic.spi.LoggingEvent) self).getMDCPropertyMap();
        return o0;
    }

    /** getMessage()Ljava/lang/String; */
    public static Object getMessage(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.ch.qos.logback.classic.spi.LoggingEvent) self).message;
        return o0;
    }

    /** getThreadName()Ljava/lang/String; */
    public static Object getThreadName(Object self) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.ch.qos.logback.classic.spi.LoggingEvent) self).threadName;
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    o0 = api.java.lang.Thread.currentThread();
                    o0 = ((api.java.lang.Thread) o0).getName();
                    ((api.ch.qos.logback.classic.spi.LoggingEvent) self).threadName = o0;
                case 2:
                    o0 = ((api.ch.qos.logback.classic.spi.LoggingEvent) self).threadName;
                    return o0;
            }
        }
    }

    /** getThrowableProxy()Lch/qos/logback/classic/spi/IThrowableProxy; */
    public static Object getThrowableProxy(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.ch.qos.logback.classic.spi.LoggingEvent) self).throwableProxy;
        return o0;
    }

    /** getTimeStamp()J */
    public static long getTimeStamp(Object self) throws Throwable {
        long l0 = 0L;
        l0 = ((api.ch.qos.logback.classic.spi.LoggingEvent) self).timeStamp;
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
                    o0 = ((api.ch.qos.logback.classic.spi.LoggingEvent) self).callerDataArray;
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

    /** prepareForDeferredProcessing()V */
    public static void prepareForDeferredProcessing(Object self) throws Throwable {
        ((api.ch.qos.logback.classic.spi.LoggingEvent) self).getFormattedMessage();
        ((api.ch.qos.logback.classic.spi.LoggingEvent) self).getThreadName();
        ((api.ch.qos.logback.classic.spi.LoggingEvent) self).getMDCPropertyMap();
        return;
    }

    /** setArgumentArray([Ljava/lang/Object;)V */
    public static void setArgumentArray(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.ch.qos.logback.classic.spi.LoggingEvent) self).argumentArray;
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    ((api.ch.qos.logback.classic.spi.LoggingEvent) self).argumentArray = arg1;
                    return;
                case 2:
                    arg1 = api.java.lang.IllegalStateException.$allocate();
                    o0 = "argArray has been already set";
                    ((api.java.lang.IllegalStateException) arg1).$init(o0);
                    throw (Throwable) arg1;
            }
        }
    }

    /** setCallerData([Ljava/lang/StackTraceElement;)V */
    public static void setCallerData(Object self, Object arg1) throws Throwable {
        ((api.ch.qos.logback.classic.spi.LoggingEvent) self).callerDataArray = arg1;
        return;
    }

    /** setLevel(Lch/qos/logback/classic/Level;)V */
    public static void setLevel(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.ch.qos.logback.classic.spi.LoggingEvent) self).level;
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    ((api.ch.qos.logback.classic.spi.LoggingEvent) self).level = arg1;
                    return;
                case 2:
                    arg1 = api.java.lang.IllegalStateException.$allocate();
                    o0 = "The level has been already set for this event.";
                    ((api.java.lang.IllegalStateException) arg1).$init(o0);
                    throw (Throwable) arg1;
            }
        }
    }

    /** setLoggerContextRemoteView(Lch/qos/logback/classic/spi/LoggerContextVO;)V */
    public static void setLoggerContextRemoteView(Object self, Object arg1) throws Throwable {
        ((api.ch.qos.logback.classic.spi.LoggingEvent) self).loggerContextVO = arg1;
        return;
    }

    /** setLoggerName(Ljava/lang/String;)V */
    public static void setLoggerName(Object self, Object arg1) throws Throwable {
        ((api.ch.qos.logback.classic.spi.LoggingEvent) self).loggerName = arg1;
        return;
    }

    /** setMDCPropertyMap(Ljava/util/Map;)V */
    public static void setMDCPropertyMap(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.ch.qos.logback.classic.spi.LoggingEvent) self).mdcPropertyMap;
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    ((api.ch.qos.logback.classic.spi.LoggingEvent) self).mdcPropertyMap = arg1;
                    return;
                case 2:
                    arg1 = api.java.lang.IllegalStateException.$allocate();
                    o0 = "The MDCPropertyMap has been already set for this event.";
                    ((api.java.lang.IllegalStateException) arg1).$init(o0);
                    throw (Throwable) arg1;
            }
        }
    }

    /** setMarker(Lr8/f;)V */
    public static void setMarker(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.ch.qos.logback.classic.spi.LoggingEvent) self).marker;
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    ((api.ch.qos.logback.classic.spi.LoggingEvent) self).marker = arg1;
                    return;
                case 2:
                    arg1 = api.java.lang.IllegalStateException.$allocate();
                    o0 = "The marker has been already set for this event.";
                    ((api.java.lang.IllegalStateException) arg1).$init(o0);
                    throw (Throwable) arg1;
            }
        }
    }

    /** setMessage(Ljava/lang/String;)V */
    public static void setMessage(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.ch.qos.logback.classic.spi.LoggingEvent) self).message;
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    ((api.ch.qos.logback.classic.spi.LoggingEvent) self).message = arg1;
                    return;
                case 2:
                    arg1 = api.java.lang.IllegalStateException.$allocate();
                    o0 = "The message for this event has been set already.";
                    ((api.java.lang.IllegalStateException) arg1).$init(o0);
                    throw (Throwable) arg1;
            }
        }
    }

    /** setThreadName(Ljava/lang/String;)V */
    public static void setThreadName(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.ch.qos.logback.classic.spi.LoggingEvent) self).threadName;
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    ((api.ch.qos.logback.classic.spi.LoggingEvent) self).threadName = arg1;
                    return;
                case 2:
                    arg1 = api.java.lang.IllegalStateException.$allocate();
                    o0 = "threadName has been already set";
                    ((api.java.lang.IllegalStateException) arg1).$init(o0);
                    throw (Throwable) arg1;
            }
        }
    }

    /** setThrowableProxy(Lch/qos/logback/classic/spi/ThrowableProxy;)V */
    public static void setThrowableProxy(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.ch.qos.logback.classic.spi.LoggingEvent) self).throwableProxy;
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    ((api.ch.qos.logback.classic.spi.LoggingEvent) self).throwableProxy = arg1;
                    return;
                case 2:
                    arg1 = api.java.lang.IllegalStateException.$allocate();
                    o0 = "ThrowableProxy has been already set.";
                    ((api.java.lang.IllegalStateException) arg1).$init(o0);
                    throw (Throwable) arg1;
            }
        }
    }

    /** setTimeStamp(J)V */
    public static void setTimeStamp(Object self, long arg1) throws Throwable {
        ((api.ch.qos.logback.classic.spi.LoggingEvent) self).timeStamp = arg1;
        return;
    }

    /** toString()Ljava/lang/String; */
    public static Object $toString(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        o0 = api.java.lang.StringBuilder.$allocate();
        ((api.java.lang.StringBuilder) o0).$init();
        i1 = 91;
        ((api.java.lang.StringBuilder) o0).append$2(i1);
        o1 = ((api.ch.qos.logback.classic.spi.LoggingEvent) self).level;
        ((api.java.lang.StringBuilder) o0).append$2(o1);
        o1 = "] ";
        ((api.java.lang.StringBuilder) o0).append(o1);
        o1 = ((api.ch.qos.logback.classic.spi.LoggingEvent) self).getFormattedMessage();
        ((api.java.lang.StringBuilder) o0).append(o1);
        o0 = ((api.java.lang.StringBuilder) o0).$toString();
        return o0;
    }
}
