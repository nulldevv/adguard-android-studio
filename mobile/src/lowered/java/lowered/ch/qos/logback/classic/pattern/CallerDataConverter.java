package lowered.ch.qos.logback.classic.pattern;

/** ch.qos.logback.classic.pattern.CallerDataConverter */
public final class CallerDataConverter {
    public static final String DEFAULT_CALLER_LINE_PREFIX = "Caller+";
    public static final String DEFAULT_RANGE_DELIMITER = "..";
    public int MAX_ERROR_COUNT;
    public int depthEnd;
    public int depthStart;
    public int errorCount;
    /** Ljava/util/List; */
    public Object evaluatorList;

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0;
        ((api.ch.qos.logback.classic.pattern.ClassicConverter) self).$init();
        i0 = 0;
        o0 = null;
        ((api.ch.qos.logback.classic.pattern.CallerDataConverter) self).depthStart = i0;
        i1 = 5;
        ((api.ch.qos.logback.classic.pattern.CallerDataConverter) self).depthEnd = i1;
        i1 = 0;
        o1 = null;
        ((api.ch.qos.logback.classic.pattern.CallerDataConverter) self).evaluatorList = o1;
        i1 = 4;
        ((api.ch.qos.logback.classic.pattern.CallerDataConverter) self).MAX_ERROR_COUNT = i1;
        ((api.ch.qos.logback.classic.pattern.CallerDataConverter) self).errorCount = i0;
        return;
    }

    /** addEvaluator(Lch/qos/logback/core/boolex/EventEvaluator;)V */
    public static void addEvaluator(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.ch.qos.logback.classic.pattern.CallerDataConverter) self).evaluatorList;
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    o0 = api.java.util.ArrayList.$allocate();
                    ((api.java.util.ArrayList) o0).$init();
                    ((api.ch.qos.logback.classic.pattern.CallerDataConverter) self).evaluatorList = o0;
                case 2:
                    o0 = ((api.ch.qos.logback.classic.pattern.CallerDataConverter) self).evaluatorList;
                    ((api.java.util.List) o0).add(arg1);
                    return;
            }
        }
    }

    /** checkRange()V */
    public static void checkRange(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.ch.qos.logback.classic.pattern.CallerDataConverter) self).depthStart;
                    o1 = ", ";
                    if (i0 < 0) { block = 6; continue; }
                case 1:
                    i2 = ((api.ch.qos.logback.classic.pattern.CallerDataConverter) self).depthEnd;
                    if (i2 >= 0) { block = 3; continue; }
                case 2:
                    block = 6; continue;
                case 3:
                    if (i0 < i2) { block = 7; continue; }
                case 4:
                    o0 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o0).$init();
                    o2 = "Invalid depthEnd range [";
                    ((api.java.lang.StringBuilder) o0).append(o2);
                    i2 = ((api.ch.qos.logback.classic.pattern.CallerDataConverter) self).depthStart;
                    ((api.java.lang.StringBuilder) o0).append(i2);
                    ((api.java.lang.StringBuilder) o0).append(o1);
                    i1 = ((api.ch.qos.logback.classic.pattern.CallerDataConverter) self).depthEnd;
                    ((api.java.lang.StringBuilder) o0).append(i1);
                    o1 = "] (start greater or equal to end)";
                case 5:
                    ((api.java.lang.StringBuilder) o0).append(o1);
                    o0 = ((api.java.lang.StringBuilder) o0).$toString();
                    ((api.ch.qos.logback.core.pattern.DynamicConverter) self).addError(o0);
                    block = 7; continue;
                case 6:
                    o0 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o0).$init();
                    o2 = "Invalid depthStart/depthEnd range [";
                    ((api.java.lang.StringBuilder) o0).append(o2);
                    i2 = ((api.ch.qos.logback.classic.pattern.CallerDataConverter) self).depthStart;
                    ((api.java.lang.StringBuilder) o0).append(i2);
                    ((api.java.lang.StringBuilder) o0).append(o1);
                    i1 = ((api.ch.qos.logback.classic.pattern.CallerDataConverter) self).depthEnd;
                    ((api.java.lang.StringBuilder) o0).append(i1);
                    o1 = "] (negative values are not allowed)";
                    block = 5; continue;
                case 7:
                    return;
            }
        }
    }

    /** isRange(Ljava/lang/String;)Z */
    public static int isRange(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int iA1 = 0;
        o0 = ((api.ch.qos.logback.classic.pattern.CallerDataConverter) self).getDefaultRangeDelimiter();
        iA1 = ((api.java.lang.String) arg1).contains(o0);
        return iA1;
    }

    /** splitRange(Ljava/lang/String;)[Ljava/lang/String; */
    public static Object splitRange(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i1 = 0;
        o0 = ((api.ch.qos.logback.classic.pattern.CallerDataConverter) self).getDefaultRangeDelimiter();
        o0 = api.java.util.regex.Pattern.quote(o0);
        i1 = 2;
        arg1 = ((api.java.lang.String) arg1).split(o0, i1);
        return arg1;
    }

    /** convert(Lch/qos/logback/classic/spi/ILoggingEvent;)Ljava/lang/String; */
    public static Object convert(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null;
        int i1 = 0, i2 = 0, i3 = 0, i4 = 0, i6 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o0).$init();
                    o1 = ((api.ch.qos.logback.classic.pattern.CallerDataConverter) self).evaluatorList;
                    if (o1 == null) { block = 13; continue; }
                case 1:
                    i1 = 0;
                    o1 = null;
                case 2:
                    o2 = ((api.ch.qos.logback.classic.pattern.CallerDataConverter) self).evaluatorList;
                    i2 = ((api.java.util.List) o2).size();
                    if (i1 >= i2) { block = 12; continue; }
                case 3:
                    o2 = ((api.ch.qos.logback.classic.pattern.CallerDataConverter) self).evaluatorList;
                    o2 = ((api.java.util.List) o2).get(i1);
                    o2 = bridge.Runtime.cast(o2, api.ch.qos.logback.core.boolex.EventEvaluator.class);
                case 4:
                    try {
                        i2 = ((api.ch.qos.logback.core.boolex.EventEvaluator) o2).evaluate(arg1);
                    } catch (caught.api.ch.qos.logback.core.boolex.EvaluationException error) {
                        caughtError = error;
                        block = 7; continue;
                    }
                case 5:
                    if (i2 == 0) { block = 11; continue; }
                case 6:
                    block = 13; continue;
                case 7:
                    o3 = caughtError;
                    i4 = ((api.ch.qos.logback.classic.pattern.CallerDataConverter) self).errorCount;
                    i4 = i4 + 1;
                    ((api.ch.qos.logback.classic.pattern.CallerDataConverter) self).errorCount = i4;
                    i4 = ((api.ch.qos.logback.classic.pattern.CallerDataConverter) self).errorCount;
                    o5 = "Exception thrown for evaluator named [";
                    i6 = 4;
                    if (i4 >= i6) { block = 9; continue; }
                case 8:
                    o4 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o4).$init();
                    ((api.java.lang.StringBuilder) o4).append(o5);
                    o2 = ((api.ch.qos.logback.core.boolex.EventEvaluator) o2).getName();
                    ((api.java.lang.StringBuilder) o4).append(o2);
                    o2 = "]";
                    ((api.java.lang.StringBuilder) o4).append(o2);
                    o2 = ((api.java.lang.StringBuilder) o4).$toString();
                    ((api.ch.qos.logback.core.pattern.DynamicConverter) self).addError(o2, o3);
                    block = 11; continue;
                case 9:
                    i4 = ((api.ch.qos.logback.classic.pattern.CallerDataConverter) self).errorCount;
                    if (i4 != i6) { block = 11; continue; }
                case 10:
                    o4 = api.ch.qos.logback.core.status.ErrorStatus.$allocate();
                    o6 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o6).$init();
                    ((api.java.lang.StringBuilder) o6).append(o5);
                    o2 = ((api.ch.qos.logback.core.boolex.EventEvaluator) o2).getName();
                    ((api.java.lang.StringBuilder) o6).append(o2);
                    o2 = "].";
                    ((api.java.lang.StringBuilder) o6).append(o2);
                    o2 = ((api.java.lang.StringBuilder) o6).$toString();
                    ((api.ch.qos.logback.core.status.ErrorStatus) o4).$init(o2, self, o3);
                    o2 = api.ch.qos.logback.core.status.ErrorStatus.$allocate();
                    o3 = "This was the last warning about this evaluator\'s errors.We don\'t want the StatusManager to get flooded.";
                    ((api.ch.qos.logback.core.status.ErrorStatus) o2).$init(o3, self);
                    ((api.ch.qos.logback.core.status.StatusBase) o4).add(o2);
                    ((api.ch.qos.logback.core.pattern.DynamicConverter) self).addStatus(o4);
                case 11:
                    i1 = i1 + 1;
                    block = 2; continue;
                case 12:
                    arg1 = "";
                    return arg1;
                case 13:
                    arg1 = ((api.ch.qos.logback.classic.spi.ILoggingEvent) arg1).getCallerData();
                    if (arg1 == null) { block = 21; continue; }
                case 14:
                    i1 = java.lang.reflect.Array.getLength(arg1);
                    i2 = ((api.ch.qos.logback.classic.pattern.CallerDataConverter) self).depthStart;
                    if (i1 <= i2) { block = 21; continue; }
                case 15:
                    i1 = ((api.ch.qos.logback.classic.pattern.CallerDataConverter) self).depthEnd;
                    i3 = java.lang.reflect.Array.getLength(arg1);
                    if (i1 >= i3) { block = 17; continue; }
                case 16:
                    block = 18; continue;
                case 17:
                    i1 = java.lang.reflect.Array.getLength(arg1);
                case 18:
                    if (i2 >= i1) { block = 20; continue; }
                case 19:
                    o3 = ((api.ch.qos.logback.classic.pattern.CallerDataConverter) self).getCallerLinePrefix();
                    ((api.java.lang.StringBuilder) o0).append(o3);
                    ((api.java.lang.StringBuilder) o0).append(i2);
                    o3 = "\t at ";
                    ((api.java.lang.StringBuilder) o0).append(o3);
                    o3 = ((Object[]) arg1)[i2];
                    ((api.java.lang.StringBuilder) o0).append$2(o3);
                    o3 = api.ch.qos.logback.core.CoreConstants.LINE_SEPARATOR;
                    ((api.java.lang.StringBuilder) o0).append(o3);
                    i2 = i2 + 1;
                    block = 18; continue;
                case 20:
                    arg1 = ((api.java.lang.StringBuilder) o0).$toString();
                    return arg1;
                case 21:
                    arg1 = api.ch.qos.logback.classic.spi.CallerData.CALLER_DATA_NA;
                    return arg1;
            }
        }
    }

    /** convert(Ljava/lang/Object;)Ljava/lang/String; */
    public static Object convert$2(Object self, Object arg1) throws Throwable {
        arg1 = bridge.Runtime.cast(arg1, api.ch.qos.logback.classic.spi.ILoggingEvent.class);
        arg1 = ((api.ch.qos.logback.classic.pattern.CallerDataConverter) self).convert(arg1);
        return arg1;
    }

    /** getCallerLinePrefix()Ljava/lang/String; */
    public static Object getCallerLinePrefix(Object self) throws Throwable {
        Object o0 = null;
        o0 = "Caller+";
        return o0;
    }

    /** getDefaultRangeDelimiter()Ljava/lang/String; */
    public static Object getDefaultRangeDelimiter(Object self) throws Throwable {
        Object o0 = null;
        o0 = "..";
        return o0;
    }

    /** start()V */
    public static void start(Object self) throws Throwable {
        Object o0 = null, o1 = null, o3 = null, o4 = null, o5 = null;
        int i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "]";
                    o1 = ((api.ch.qos.logback.core.pattern.DynamicConverter) self).getFirstOption();
                    if (o1 != null) { block = 2; continue; }
                case 1:
                    return;
                case 2:
                    i2 = 1;
                case 3:
                    try {
                        i3 = ((api.ch.qos.logback.classic.pattern.CallerDataConverter) self).isRange(o1);
                        if (i3 == 0) { block = 8; continue; }
                    } catch (caught.api.java.lang.NumberFormatException error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 4:
                    try {
                        o3 = ((api.ch.qos.logback.classic.pattern.CallerDataConverter) self).splitRange(o1);
                        i4 = java.lang.reflect.Array.getLength(o3);
                        i5 = 2;
                        if (i4 != i5) { block = 7; continue; }
                    } catch (caught.api.java.lang.NumberFormatException error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 5:
                    try {
                        i4 = 0;
                        o4 = null;
                        o4 = ((Object[]) o3)[i4];
                        i4 = api.java.lang.Integer.parseInt(o4);
                        ((api.ch.qos.logback.classic.pattern.CallerDataConverter) self).depthStart = i4;
                        o3 = ((Object[]) o3)[i2];
                        i3 = api.java.lang.Integer.parseInt(o3);
                        ((api.ch.qos.logback.classic.pattern.CallerDataConverter) self).depthEnd = i3;
                        ((api.ch.qos.logback.classic.pattern.CallerDataConverter) self).checkRange();
                        block = 11; continue;
                    } catch (caught.api.java.lang.NumberFormatException error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 6:
                    try {
                        o3 = caughtError;
                        block = 10; continue;
                    } catch (caught.api.java.lang.NumberFormatException error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 7:
                    try {
                        o3 = api.java.lang.StringBuilder.$allocate();
                        ((api.java.lang.StringBuilder) o3).$init();
                        o4 = "Failed to parse depth option as range [";
                        ((api.java.lang.StringBuilder) o3).append(o4);
                        ((api.java.lang.StringBuilder) o3).append(o1);
                        ((api.java.lang.StringBuilder) o3).append(o0);
                        o3 = ((api.java.lang.StringBuilder) o3).$toString();
                        ((api.ch.qos.logback.core.pattern.DynamicConverter) self).addError(o3);
                        block = 11; continue;
                    } catch (caught.api.java.lang.NumberFormatException error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 8:
                    try {
                        i3 = api.java.lang.Integer.parseInt(o1);
                        ((api.ch.qos.logback.classic.pattern.CallerDataConverter) self).depthEnd = i3;
                    } catch (caught.api.java.lang.NumberFormatException error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 9:
                    block = 11; continue;
                case 10:
                    o4 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o4).$init();
                    o5 = "Failed to parse depth option [";
                    ((api.java.lang.StringBuilder) o4).append(o5);
                    ((api.java.lang.StringBuilder) o4).append(o1);
                    ((api.java.lang.StringBuilder) o4).append(o0);
                    o0 = ((api.java.lang.StringBuilder) o4).$toString();
                    ((api.ch.qos.logback.core.pattern.DynamicConverter) self).addError(o0, o3);
                case 11:
                    o0 = ((api.ch.qos.logback.core.pattern.DynamicConverter) self).getOptionList();
                    if (o0 == null) { block = 19; continue; }
                case 12:
                    i1 = ((api.java.util.List) o0).size();
                    if (i1 <= i2) { block = 19; continue; }
                case 13:
                    i1 = ((api.java.util.List) o0).size();
                case 14:
                    if (i2 >= i1) { block = 19; continue; }
                case 15:
                    o3 = ((api.java.util.List) o0).get(i2);
                    o3 = bridge.Runtime.cast(o3, api.java.lang.String.class);
                    o4 = ((api.ch.qos.logback.core.pattern.DynamicConverter) self).getContext();
                    if (o4 == null) { block = 18; continue; }
                case 16:
                    o5 = "EVALUATOR_MAP";
                    o4 = ((api.ch.qos.logback.core.Context) o4).getObject(o5);
                    o4 = bridge.Runtime.cast(o4, api.java.util.Map.class);
                    o3 = ((api.java.util.Map) o4).get(o3);
                    o3 = bridge.Runtime.cast(o3, api.ch.qos.logback.core.boolex.EventEvaluator.class);
                    if (o3 == null) { block = 18; continue; }
                case 17:
                    ((api.ch.qos.logback.classic.pattern.CallerDataConverter) self).addEvaluator(o3);
                case 18:
                    i2 = i2 + 1;
                    block = 14; continue;
                case 19:
                    return;
            }
        }
    }
}
