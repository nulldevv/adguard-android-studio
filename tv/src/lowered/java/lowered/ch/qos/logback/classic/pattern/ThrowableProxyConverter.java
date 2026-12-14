package lowered.ch.qos.logback.classic.pattern;

/** ch.qos.logback.classic.pattern.ThrowableProxyConverter */
public final class ThrowableProxyConverter {
    public static final int BUILDER_CAPACITY = 2048;
    public int errorCount;
    /** Ljava/util/List; */
    public Object evaluatorList;
    /** Ljava/util/List; */
    public Object ignoredStackTraceLines;
    public int lengthOption;

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        ((api.ch.qos.logback.classic.pattern.ThrowableHandlingConverter) self).$init();
        i0 = 0;
        o0 = null;
        ((api.ch.qos.logback.classic.pattern.ThrowableProxyConverter) self).evaluatorList = o0;
        ((api.ch.qos.logback.classic.pattern.ThrowableProxyConverter) self).ignoredStackTraceLines = o0;
        i0 = 0;
        o0 = null;
        ((api.ch.qos.logback.classic.pattern.ThrowableProxyConverter) self).errorCount = i0;
        return;
    }

    /** addEvaluator(Lch/qos/logback/core/boolex/EventEvaluator;)V */
    public static void addEvaluator(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.ch.qos.logback.classic.pattern.ThrowableProxyConverter) self).evaluatorList;
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    o0 = api.java.util.ArrayList.$allocate();
                    ((api.java.util.ArrayList) o0).$init();
                    ((api.ch.qos.logback.classic.pattern.ThrowableProxyConverter) self).evaluatorList = o0;
                case 2:
                    o0 = ((api.ch.qos.logback.classic.pattern.ThrowableProxyConverter) self).evaluatorList;
                    ((api.java.util.List) o0).add(arg1);
                    return;
            }
        }
    }

    /** addIgnoreStackTraceLine(Ljava/lang/String;)V */
    public static void addIgnoreStackTraceLine(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.ch.qos.logback.classic.pattern.ThrowableProxyConverter) self).ignoredStackTraceLines;
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    o0 = api.java.util.ArrayList.$allocate();
                    ((api.java.util.ArrayList) o0).$init();
                    ((api.ch.qos.logback.classic.pattern.ThrowableProxyConverter) self).ignoredStackTraceLines = o0;
                case 2:
                    o0 = ((api.ch.qos.logback.classic.pattern.ThrowableProxyConverter) self).ignoredStackTraceLines;
                    ((api.java.util.List) o0).add(arg1);
                    return;
            }
        }
    }

    /** isIgnoredStackTraceLine(Ljava/lang/String;)Z */
    public static int isIgnoredStackTraceLine(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.ch.qos.logback.classic.pattern.ThrowableProxyConverter) self).ignoredStackTraceLines;
                    if (o0 == null) { block = 5; continue; }
                case 1:
                    o0 = ((api.java.util.List) o0).iterator();
                case 2:
                    i1 = ((api.java.util.Iterator) o0).hasNext();
                    if (i1 == 0) { block = 5; continue; }
                case 3:
                    o1 = ((api.java.util.Iterator) o0).next();
                    o1 = bridge.Runtime.cast(o1, api.java.lang.String.class);
                    i1 = ((api.java.lang.String) arg1).contains(o1);
                    if (i1 == 0) { block = 2; continue; }
                case 4:
                    iA1 = 1;
                    return iA1;
                case 5:
                    iA1 = 0;
                    arg1 = null;
                    return iA1;
            }
        }
    }

    /** printIgnoredCount(Ljava/lang/StringBuilder;I)V */
    public static void printIgnoredCount(Object self, Object arg1, int arg2) throws Throwable {
        Object o0 = null, oA2 = null;
        o0 = " [";
        ((api.java.lang.StringBuilder) arg1).append(o0);
        ((api.java.lang.StringBuilder) arg1).append(arg2);
        oA2 = " skipped]";
        ((api.java.lang.StringBuilder) arg1).append(oA2);
        return;
    }

    /** printStackLine(Ljava/lang/StringBuilder;ILch/qos/logback/classic/spi/StackTraceElementProxy;)V */
    public static void printStackLine(Object self, Object arg1, int arg2, Object arg3) throws Throwable {
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.java.lang.StringBuilder) arg1).append$2(arg3);
                    ((api.ch.qos.logback.classic.pattern.ThrowableProxyConverter) self).extraData(arg1, arg3);
                    if (arg2 <= 0) { block = 2; continue; }
                case 1:
                    ((api.ch.qos.logback.classic.pattern.ThrowableProxyConverter) self).printIgnoredCount(arg1, arg2);
                case 2:
                    return;
            }
        }
    }

    /** recursiveAppend(Ljava/lang/StringBuilder;Ljava/lang/String;ILch/qos/logback/classic/spi/IThrowableProxy;)V */
    public static void recursiveAppend(Object self, Object arg1, Object arg2, int arg3, Object arg4) throws Throwable {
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
                    ((api.ch.qos.logback.classic.pattern.ThrowableProxyConverter) self).subjoinFirstLine(arg1, arg2, arg3, arg4);
                    arg2 = api.ch.qos.logback.core.CoreConstants.LINE_SEPARATOR;
                    ((api.java.lang.StringBuilder) arg1).append(arg2);
                    ((api.ch.qos.logback.classic.pattern.ThrowableProxyConverter) self).subjoinSTEPArray(arg1, arg3, arg4);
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
                    ((api.ch.qos.logback.classic.pattern.ThrowableProxyConverter) self).recursiveAppend(arg1, o4, i3, o2);
                    i1 = i1 + 1;
                    block = 4; continue;
                case 6:
                    arg2 = "Caused by: ";
                    arg4 = ((api.ch.qos.logback.classic.spi.IThrowableProxy) arg4).getCause();
                    ((api.ch.qos.logback.classic.pattern.ThrowableProxyConverter) self).recursiveAppend(arg1, arg2, arg3, arg4);
                    return;
            }
        }
    }

    /** subjoinExceptionMessage(Ljava/lang/StringBuilder;Lch/qos/logback/classic/spi/IThrowableProxy;)V */
    public static void subjoinExceptionMessage(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        o0 = ((api.ch.qos.logback.classic.spi.IThrowableProxy) arg2).getClassName();
        ((api.java.lang.StringBuilder) arg1).append(o0);
        o0 = ": ";
        ((api.java.lang.StringBuilder) arg1).append(o0);
        arg2 = ((api.ch.qos.logback.classic.spi.IThrowableProxy) arg2).getMessage();
        ((api.java.lang.StringBuilder) arg1).append(arg2);
        return;
    }

    /** subjoinFirstLine(Ljava/lang/StringBuilder;Ljava/lang/String;ILch/qos/logback/classic/spi/IThrowableProxy;)V */
    public static void subjoinFirstLine(Object self, Object arg1, Object arg2, int arg3, Object arg4) throws Throwable {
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
                    ((api.ch.qos.logback.classic.pattern.ThrowableProxyConverter) self).subjoinExceptionMessage(arg1, arg4);
                    return;
            }
        }
    }

    /** convert(Lch/qos/logback/classic/spi/ILoggingEvent;)Ljava/lang/String; */
    public static Object convert(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null;
        int i2 = 0, i3 = 0, i5 = 0, i7 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.ch.qos.logback.classic.spi.ILoggingEvent) arg1).getThrowableProxy();
                    o1 = "";
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    return o1;
                case 2:
                    o2 = ((api.ch.qos.logback.classic.pattern.ThrowableProxyConverter) self).evaluatorList;
                    if (o2 == null) { block = 14; continue; }
                case 3:
                    i2 = 0;
                    o2 = null;
                case 4:
                    o3 = ((api.ch.qos.logback.classic.pattern.ThrowableProxyConverter) self).evaluatorList;
                    i3 = ((api.java.util.List) o3).size();
                    if (i2 >= i3) { block = 14; continue; }
                case 5:
                    o3 = ((api.ch.qos.logback.classic.pattern.ThrowableProxyConverter) self).evaluatorList;
                    o3 = ((api.java.util.List) o3).get(i2);
                    o3 = bridge.Runtime.cast(o3, api.ch.qos.logback.core.boolex.EventEvaluator.class);
                case 6:
                    try {
                        i3 = ((api.ch.qos.logback.core.boolex.EventEvaluator) o3).evaluate(arg1);
                    } catch (caught.api.ch.qos.logback.core.boolex.EvaluationException error) {
                        caughtError = error;
                        block = 9; continue;
                    }
                case 7:
                    if (i3 == 0) { block = 13; continue; }
                case 8:
                    return o1;
                case 9:
                    o4 = caughtError;
                    i5 = ((api.ch.qos.logback.classic.pattern.ThrowableProxyConverter) self).errorCount;
                    i5 = i5 + 1;
                    ((api.ch.qos.logback.classic.pattern.ThrowableProxyConverter) self).errorCount = i5;
                    i5 = ((api.ch.qos.logback.classic.pattern.ThrowableProxyConverter) self).errorCount;
                    o6 = "Exception thrown for evaluator named [";
                    i7 = 4;
                    if (i5 >= i7) { block = 11; continue; }
                case 10:
                    o5 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o5).$init();
                    ((api.java.lang.StringBuilder) o5).append(o6);
                    o3 = ((api.ch.qos.logback.core.boolex.EventEvaluator) o3).getName();
                    ((api.java.lang.StringBuilder) o5).append(o3);
                    o3 = "]";
                    ((api.java.lang.StringBuilder) o5).append(o3);
                    o3 = ((api.java.lang.StringBuilder) o5).$toString();
                    ((api.ch.qos.logback.core.pattern.DynamicConverter) self).addError(o3, o4);
                    block = 13; continue;
                case 11:
                    i5 = ((api.ch.qos.logback.classic.pattern.ThrowableProxyConverter) self).errorCount;
                    if (i5 != i7) { block = 13; continue; }
                case 12:
                    o5 = api.ch.qos.logback.core.status.ErrorStatus.$allocate();
                    o7 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o7).$init();
                    ((api.java.lang.StringBuilder) o7).append(o6);
                    o3 = ((api.ch.qos.logback.core.boolex.EventEvaluator) o3).getName();
                    ((api.java.lang.StringBuilder) o7).append(o3);
                    o3 = "].";
                    ((api.java.lang.StringBuilder) o7).append(o3);
                    o3 = ((api.java.lang.StringBuilder) o7).$toString();
                    ((api.ch.qos.logback.core.status.ErrorStatus) o5).$init(o3, self, o4);
                    o3 = api.ch.qos.logback.core.status.ErrorStatus.$allocate();
                    o4 = "This was the last warning about this evaluator\'s errors.We don\'t want the StatusManager to get flooded.";
                    ((api.ch.qos.logback.core.status.ErrorStatus) o3).$init(o4, self);
                    ((api.ch.qos.logback.core.status.StatusBase) o5).add(o3);
                    ((api.ch.qos.logback.core.pattern.DynamicConverter) self).addStatus(o5);
                case 13:
                    i2 = i2 + 1;
                    block = 4; continue;
                case 14:
                    arg1 = ((api.ch.qos.logback.classic.pattern.ThrowableProxyConverter) self).throwableProxyToString(o0);
                    return arg1;
            }
        }
    }

    /** convert(Ljava/lang/Object;)Ljava/lang/String; */
    public static Object convert$2(Object self, Object arg1) throws Throwable {
        arg1 = bridge.Runtime.cast(arg1, api.ch.qos.logback.classic.spi.ILoggingEvent.class);
        arg1 = ((api.ch.qos.logback.classic.pattern.ThrowableProxyConverter) self).convert(arg1);
        return arg1;
    }

    /** extraData(Ljava/lang/StringBuilder;Lch/qos/logback/classic/spi/StackTraceElementProxy;)V */
    public static void extraData(Object self, Object arg1, Object arg2) throws Throwable {
        return;
    }

    /** start()V */
    public static void start(Object self) throws Throwable {
        Object o0 = null, o3 = null, o4 = null, o5 = null;
        int i1 = 0, i2 = 0, i3 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.ch.qos.logback.core.pattern.DynamicConverter) self).getFirstOption();
                    i1 = 0x7fffffff;
                    i2 = 1;
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    ((api.ch.qos.logback.classic.pattern.ThrowableProxyConverter) self).lengthOption = i1;
                    block = 9; continue;
                case 2:
                    o3 = api.java.util.Locale.US;
                    o0 = ((api.java.lang.String) o0).toLowerCase(o3);
                    o3 = "full";
                    i3 = ((api.java.lang.String) o3).$equals(o0);
                    if (i3 == 0) { block = 4; continue; }
                case 3:
                    block = 1; continue;
                case 4:
                    o3 = "short";
                    i3 = ((api.java.lang.String) o3).$equals(o0);
                    if (i3 == 0) { block = 6; continue; }
                case 5:
                    ((api.ch.qos.logback.classic.pattern.ThrowableProxyConverter) self).lengthOption = i2;
                    block = 9; continue;
                case 6:
                    try {
                        i3 = api.java.lang.Integer.parseInt(o0);
                        ((api.ch.qos.logback.classic.pattern.ThrowableProxyConverter) self).lengthOption = i3;
                    } catch (caught.api.java.lang.NumberFormatException error) {
                        caughtError = error;
                        block = 8; continue;
                    }
                case 7:
                    block = 9; continue;
                case 8:
                    o3 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o3).$init();
                    o4 = "Could not parse [";
                    ((api.java.lang.StringBuilder) o3).append(o4);
                    ((api.java.lang.StringBuilder) o3).append(o0);
                    o0 = "] as an integer";
                    ((api.java.lang.StringBuilder) o3).append(o0);
                    o0 = ((api.java.lang.StringBuilder) o3).$toString();
                    ((api.ch.qos.logback.core.pattern.DynamicConverter) self).addError(o0);
                    block = 1; continue;
                case 9:
                    o0 = ((api.ch.qos.logback.core.pattern.DynamicConverter) self).getOptionList();
                    if (o0 == null) { block = 17; continue; }
                case 10:
                    i1 = ((api.java.util.List) o0).size();
                    if (i1 <= i2) { block = 17; continue; }
                case 11:
                    i1 = ((api.java.util.List) o0).size();
                case 12:
                    if (i2 >= i1) { block = 17; continue; }
                case 13:
                    o3 = ((api.java.util.List) o0).get(i2);
                    o3 = bridge.Runtime.cast(o3, api.java.lang.String.class);
                    o4 = ((api.ch.qos.logback.core.pattern.DynamicConverter) self).getContext();
                    o5 = "EVALUATOR_MAP";
                    o4 = ((api.ch.qos.logback.core.Context) o4).getObject(o5);
                    o4 = bridge.Runtime.cast(o4, api.java.util.Map.class);
                    o4 = ((api.java.util.Map) o4).get(o3);
                    o4 = bridge.Runtime.cast(o4, api.ch.qos.logback.core.boolex.EventEvaluator.class);
                    if (o4 == null) { block = 15; continue; }
                case 14:
                    ((api.ch.qos.logback.classic.pattern.ThrowableProxyConverter) self).addEvaluator(o4);
                    block = 16; continue;
                case 15:
                    ((api.ch.qos.logback.classic.pattern.ThrowableProxyConverter) self).addIgnoreStackTraceLine(o3);
                case 16:
                    i2 = i2 + 1;
                    block = 12; continue;
                case 17:
                    ((api.ch.qos.logback.core.pattern.DynamicConverter) self).$parent$start();
                    return;
            }
        }
    }

    /** stop()V */
    public static void stop(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        i0 = 0;
        o0 = null;
        ((api.ch.qos.logback.classic.pattern.ThrowableProxyConverter) self).evaluatorList = o0;
        ((api.ch.qos.logback.core.pattern.DynamicConverter) self).$parent$stop();
        return;
    }

    /** subjoinSTEPArray(Ljava/lang/StringBuilder;ILch/qos/logback/classic/spi/IThrowableProxy;)V */
    public static void subjoinSTEPArray(Object self, Object arg1, int arg2, Object arg3) throws Throwable {
        Object o0 = null, o4 = null, o6 = null, o7 = null, o8 = null, oA2 = null;
        int i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0, i7 = 0, i8 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.ch.qos.logback.classic.spi.IThrowableProxy) arg3).getStackTraceElementProxyArray();
                    i1 = ((api.ch.qos.logback.classic.spi.IThrowableProxy) arg3).getCommonFrames();
                    i2 = ((api.ch.qos.logback.classic.pattern.ThrowableProxyConverter) self).lengthOption;
                    i3 = java.lang.reflect.Array.getLength(o0);
                    i4 = 0;
                    o4 = null;
                    if (i2 <= i3) { block = 2; continue; }
                case 1:
                    i3 = 1;
                    block = 3; continue;
                case 2:
                    i3 = i4;
                case 3:
                    if (i3 == 0) { block = 5; continue; }
                case 4:
                    i2 = java.lang.reflect.Array.getLength(o0);
                case 5:
                    if (i1 <= 0) { block = 8; continue; }
                case 6:
                    if (i3 == 0) { block = 8; continue; }
                case 7:
                    i2 = i2 - i1;
                case 8:
                    i5 = i4;
                    i6 = i5;
                case 9:
                    if (i5 >= i2) { block = 15; continue; }
                case 10:
                    o7 = ((Object[]) o0)[i5];
                    o8 = ((api.ch.qos.logback.classic.spi.StackTraceElementProxy) o7).$toString();
                    i8 = ((api.ch.qos.logback.classic.pattern.ThrowableProxyConverter) self).isIgnoredStackTraceLine(o8);
                    if (i8 != 0) { block = 12; continue; }
                case 11:
                    api.ch.qos.logback.classic.spi.ThrowableProxyUtil.indent(arg1, arg2);
                    ((api.ch.qos.logback.classic.pattern.ThrowableProxyConverter) self).printStackLine(arg1, i6, o7);
                    o6 = api.ch.qos.logback.core.CoreConstants.LINE_SEPARATOR;
                    ((api.java.lang.StringBuilder) arg1).append(o6);
                    i6 = i4;
                    block = 14; continue;
                case 12:
                    i6 = i6 + 1;
                    i7 = java.lang.reflect.Array.getLength(o0);
                    if (i2 >= i7) { block = 14; continue; }
                case 13:
                    i2 = i2 + 1;
                case 14:
                    i5 = i5 + 1;
                    block = 9; continue;
                case 15:
                    if (i6 <= 0) { block = 17; continue; }
                case 16:
                    ((api.ch.qos.logback.classic.pattern.ThrowableProxyConverter) self).printIgnoredCount(arg1, i6);
                    o0 = api.ch.qos.logback.core.CoreConstants.LINE_SEPARATOR;
                    ((api.java.lang.StringBuilder) arg1).append(o0);
                case 17:
                    if (i1 <= 0) { block = 20; continue; }
                case 18:
                    if (i3 == 0) { block = 20; continue; }
                case 19:
                    api.ch.qos.logback.classic.spi.ThrowableProxyUtil.indent(arg1, arg2);
                    oA2 = "... ";
                    ((api.java.lang.StringBuilder) arg1).append(oA2);
                    arg2 = ((api.ch.qos.logback.classic.spi.IThrowableProxy) arg3).getCommonFrames();
                    ((api.java.lang.StringBuilder) arg1).append(arg2);
                    oA2 = " common frames omitted";
                    ((api.java.lang.StringBuilder) arg1).append(oA2);
                    oA2 = api.ch.qos.logback.core.CoreConstants.LINE_SEPARATOR;
                    ((api.java.lang.StringBuilder) arg1).append(oA2);
                case 20:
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
        ((api.ch.qos.logback.classic.pattern.ThrowableProxyConverter) self).recursiveAppend(o0, o1, i2, arg1);
        arg1 = ((api.java.lang.StringBuilder) o0).$toString();
        return arg1;
    }
}
