package lowered.ch.qos.logback.core.util;

/** ch.qos.logback.core.util.StatusPrinter */
public final class StatusPrinter {
    /** Lch/qos/logback/core/util/CachingDateFormatter; */
    public static Object cachingDateFormat;
    /** Ljava/io/PrintStream; */
    public static Object ps;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null;
        o0 = api.java.lang.System.out;
        api.ch.qos.logback.core.util.StatusPrinter.ps = o0;
        o0 = api.ch.qos.logback.core.util.CachingDateFormatter.$allocate();
        o1 = "HH:mm:ss,SSS";
        ((api.ch.qos.logback.core.util.CachingDateFormatter) o0).$init(o1);
        api.ch.qos.logback.core.util.StatusPrinter.cachingDateFormat = o0;
        return;
    }

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        ((api.java.lang.Object) self).$init();
        return;
    }

    /** appendThrowable(Ljava/lang/StringBuilder;Ljava/lang/Throwable;)V */
    public static void appendThrowable(Object arg1, Object arg2) throws Throwable {
        Object o1 = null, o3 = null, o4 = null;
        int i0 = 0, i1 = 0, i2 = 0, i4 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg2 = api.ch.qos.logback.core.helpers.ThrowableToStringArray.convert(arg2);
                    i0 = java.lang.reflect.Array.getLength(arg2);
                    i1 = 0;
                    o1 = null;
                    i2 = i1;
                case 1:
                    if (i2 >= i0) { block = 9; continue; }
                case 2:
                    o3 = ((Object[]) arg2)[i2];
                    o4 = "Caused by: ";
                    i4 = ((api.java.lang.String) o3).startsWith(o4);
                    if (i4 == 0) { block = 4; continue; }
                case 3:
                    block = 8; continue;
                case 4:
                    i4 = ((api.java.lang.String) o3).charAt(i1);
                    i4 = api.java.lang.Character.isDigit(i4);
                    if (i4 == 0) { block = 7; continue; }
                case 5:
                    o4 = "\t... ";
                case 6:
                    ((api.java.lang.StringBuilder) arg1).append(o4);
                    block = 8; continue;
                case 7:
                    o4 = "\tat ";
                    block = 6; continue;
                case 8:
                    ((api.java.lang.StringBuilder) arg1).append(o3);
                    o3 = api.ch.qos.logback.core.CoreConstants.LINE_SEPARATOR;
                    ((api.java.lang.StringBuilder) arg1).append(o3);
                    i2 = i2 + 1;
                    block = 1; continue;
                case 9:
                    return;
            }
        }
    }

    /** buildStr(Ljava/lang/StringBuilder;Ljava/lang/String;Lch/qos/logback/core/status/Status;)V */
    public static void buildStr(Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0;
        long l2 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.ch.qos.logback.core.status.Status) arg3).hasChildren();
                    if (i0 == 0) { block = 3; continue; }
                case 1:
                    o0 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o0).$init();
                    ((api.java.lang.StringBuilder) o0).append(arg2);
                    o1 = "+ ";
                case 2:
                    ((api.java.lang.StringBuilder) o0).append(o1);
                    o0 = ((api.java.lang.StringBuilder) o0).$toString();
                    block = 4; continue;
                case 3:
                    o0 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o0).$init();
                    ((api.java.lang.StringBuilder) o0).append(arg2);
                    o1 = "|-";
                    block = 2; continue;
                case 4:
                    o1 = api.ch.qos.logback.core.util.StatusPrinter.cachingDateFormat;
                    if (o1 == null) { block = 6; continue; }
                case 5:
                    o2 = ((api.ch.qos.logback.core.status.Status) arg3).getDate();
                    l2 = ((api.java.lang.Long) o2).longValue();
                    o1 = ((api.ch.qos.logback.core.util.CachingDateFormatter) o1).format(l2);
                    ((api.java.lang.StringBuilder) arg1).append(o1);
                    o1 = " ";
                    ((api.java.lang.StringBuilder) arg1).append(o1);
                case 6:
                    ((api.java.lang.StringBuilder) arg1).append(o0);
                    ((api.java.lang.StringBuilder) arg1).append$2(arg3);
                    o0 = api.ch.qos.logback.core.CoreConstants.LINE_SEPARATOR;
                    ((api.java.lang.StringBuilder) arg1).append(o0);
                    o0 = ((api.ch.qos.logback.core.status.Status) arg3).getThrowable();
                    if (o0 == null) { block = 8; continue; }
                case 7:
                    o0 = ((api.ch.qos.logback.core.status.Status) arg3).getThrowable();
                    api.ch.qos.logback.core.util.StatusPrinter.appendThrowable(arg1, o0);
                case 8:
                    i0 = ((api.ch.qos.logback.core.status.Status) arg3).hasChildren();
                    if (i0 == 0) { block = 12; continue; }
                case 9:
                    arg3 = ((api.ch.qos.logback.core.status.Status) arg3).iterator();
                case 10:
                    i0 = ((api.java.util.Iterator) arg3).hasNext();
                    if (i0 == 0) { block = 12; continue; }
                case 11:
                    o0 = ((api.java.util.Iterator) arg3).next();
                    o0 = bridge.Runtime.cast(o0, api.ch.qos.logback.core.status.Status.class);
                    o1 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o1).$init();
                    ((api.java.lang.StringBuilder) o1).append(arg2);
                    o2 = "  ";
                    ((api.java.lang.StringBuilder) o1).append(o2);
                    o1 = ((api.java.lang.StringBuilder) o1).$toString();
                    api.ch.qos.logback.core.util.StatusPrinter.buildStr(arg1, o1, o0);
                    block = 10; continue;
                case 12:
                    return;
            }
        }
    }

    /** buildStrFromStatusList(Ljava/lang/StringBuilder;Ljava/util/List;)V */
    public static void buildStrFromStatusList(Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg2 != null) { block = 2; continue; }
                case 1:
                    return;
                case 2:
                    arg2 = ((api.java.util.List) arg2).iterator();
                case 3:
                    i0 = ((api.java.util.Iterator) arg2).hasNext();
                    if (i0 == 0) { block = 5; continue; }
                case 4:
                    o0 = ((api.java.util.Iterator) arg2).next();
                    o0 = bridge.Runtime.cast(o0, api.ch.qos.logback.core.status.Status.class);
                    o1 = "";
                    api.ch.qos.logback.core.util.StatusPrinter.buildStr(arg1, o1, o0);
                    block = 3; continue;
                case 5:
                    return;
            }
        }
    }

    /** print(Lch/qos/logback/core/Context;)V */
    public static void print(Object arg1) throws Throwable {
        long l0 = 0L;
        l0 = 0L;
        api.ch.qos.logback.core.util.StatusPrinter.print(arg1, l0);
        return;
    }

    /** print(Lch/qos/logback/core/Context;J)V */
    public static void print$2(Object arg1, long arg2) throws Throwable {
        Object o0 = null, oA1 = null, oA2 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg1 == null) { block = 5; continue; }
                case 1:
                    o0 = ((api.ch.qos.logback.core.Context) arg1).getStatusManager();
                    if (o0 != null) { block = 3; continue; }
                case 2:
                    oA1 = api.ch.qos.logback.core.util.StatusPrinter.ps;
                    oA2 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) oA2).$init();
                    o0 = "WARN: Context named \"";
                    ((api.java.lang.StringBuilder) oA2).append(o0);
                    arg1 = ((api.ch.qos.logback.core.Context) arg1).getName();
                    ((api.java.lang.StringBuilder) oA2).append(arg1);
                    arg1 = "\" has no status manager";
                    ((api.java.lang.StringBuilder) oA2).append(arg1);
                    arg1 = ((api.java.lang.StringBuilder) oA2).$toString();
                    ((api.java.io.PrintStream) oA1).println(arg1);
                    block = 4; continue;
                case 3:
                    api.ch.qos.logback.core.util.StatusPrinter.print$2(o0, arg2);
                case 4:
                    return;
                case 5:
                    arg1 = api.java.lang.IllegalArgumentException.$allocate();
                    oA1 = "Context argument cannot be null";
                    ((api.java.lang.IllegalArgumentException) arg1).$init(oA1);
                    throw (Throwable) arg1;
            }
        }
    }

    /** print(Lch/qos/logback/core/status/StatusManager;)V */
    public static void print$3(Object arg1) throws Throwable {
        long l0 = 0L;
        l0 = 0L;
        api.ch.qos.logback.core.util.StatusPrinter.print$2(arg1, l0);
        return;
    }

    /** print(Lch/qos/logback/core/status/StatusManager;J)V */
    public static void print$4(Object arg1, long arg2) throws Throwable {
        Object o0 = null, oA1 = null;
        o0 = api.java.lang.StringBuilder.$allocate();
        ((api.java.lang.StringBuilder) o0).$init();
        arg1 = ((api.ch.qos.logback.core.status.StatusManager) arg1).getCopyOfStatusList();
        arg1 = api.ch.qos.logback.core.status.StatusUtil.filterStatusListByTimeThreshold(arg1, arg2);
        api.ch.qos.logback.core.util.StatusPrinter.buildStrFromStatusList(o0, arg1);
        arg1 = api.ch.qos.logback.core.util.StatusPrinter.ps;
        oA1 = ((api.java.lang.StringBuilder) o0).$toString();
        ((api.java.io.PrintStream) arg1).println(oA1);
        return;
    }

    /** print(Ljava/util/List;)V */
    public static void print$5(Object arg1) throws Throwable {
        Object o0 = null;
        o0 = api.java.lang.StringBuilder.$allocate();
        ((api.java.lang.StringBuilder) o0).$init();
        api.ch.qos.logback.core.util.StatusPrinter.buildStrFromStatusList(o0, arg1);
        arg1 = api.ch.qos.logback.core.util.StatusPrinter.ps;
        o0 = ((api.java.lang.StringBuilder) o0).$toString();
        ((api.java.io.PrintStream) arg1).println(o0);
        return;
    }

    /** printIfErrorsOccured(Lch/qos/logback/core/Context;)V */
    public static void printIfErrorsOccured(Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i1 = 0, iA0 = 0;
        long l2 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg1 == null) { block = 6; continue; }
                case 1:
                    o0 = ((api.ch.qos.logback.core.Context) arg1).getStatusManager();
                    if (o0 != null) { block = 3; continue; }
                case 2:
                    o0 = api.ch.qos.logback.core.util.StatusPrinter.ps;
                    o1 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o1).$init();
                    o2 = "WARN: Context named \"";
                    ((api.java.lang.StringBuilder) o1).append(o2);
                    arg1 = ((api.ch.qos.logback.core.Context) arg1).getName();
                    ((api.java.lang.StringBuilder) o1).append(arg1);
                    arg1 = "\" has no status manager";
                    ((api.java.lang.StringBuilder) o1).append(arg1);
                    arg1 = ((api.java.lang.StringBuilder) o1).$toString();
                    ((api.java.io.PrintStream) o0).println(arg1);
                    block = 5; continue;
                case 3:
                    o1 = api.ch.qos.logback.core.status.StatusUtil.$allocate();
                    ((api.ch.qos.logback.core.status.StatusUtil) o1).$init(arg1);
                    l2 = 0L;
                    iA0 = ((api.ch.qos.logback.core.status.StatusUtil) o1).getHighestLevel(l2);
                    i1 = 2;
                    if (iA0 != i1) { block = 5; continue; }
                case 4:
                    api.ch.qos.logback.core.util.StatusPrinter.print(o0);
                case 5:
                    return;
                case 6:
                    arg1 = api.java.lang.IllegalArgumentException.$allocate();
                    o0 = "Context argument cannot be null";
                    ((api.java.lang.IllegalArgumentException) arg1).$init(o0);
                    throw (Throwable) arg1;
            }
        }
    }

    /** printInCaseOfErrorsOrWarnings(Lch/qos/logback/core/Context;)V */
    public static void printInCaseOfErrorsOrWarnings(Object arg1) throws Throwable {
        long l0 = 0L;
        l0 = 0L;
        api.ch.qos.logback.core.util.StatusPrinter.printInCaseOfErrorsOrWarnings(arg1, l0);
        return;
    }

    /** printInCaseOfErrorsOrWarnings(Lch/qos/logback/core/Context;J)V */
    public static void printInCaseOfErrorsOrWarnings$2(Object arg1, long arg2) throws Throwable {
        Object o0 = null, o1 = null, oA1 = null, oA2 = null;
        int i1 = 0, iA0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg1 == null) { block = 6; continue; }
                case 1:
                    o0 = ((api.ch.qos.logback.core.Context) arg1).getStatusManager();
                    if (o0 != null) { block = 3; continue; }
                case 2:
                    oA1 = api.ch.qos.logback.core.util.StatusPrinter.ps;
                    oA2 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) oA2).$init();
                    o0 = "WARN: Context named \"";
                    ((api.java.lang.StringBuilder) oA2).append(o0);
                    arg1 = ((api.ch.qos.logback.core.Context) arg1).getName();
                    ((api.java.lang.StringBuilder) oA2).append(arg1);
                    arg1 = "\" has no status manager";
                    ((api.java.lang.StringBuilder) oA2).append(arg1);
                    arg1 = ((api.java.lang.StringBuilder) oA2).$toString();
                    ((api.java.io.PrintStream) oA1).println(arg1);
                    block = 5; continue;
                case 3:
                    o1 = api.ch.qos.logback.core.status.StatusUtil.$allocate();
                    ((api.ch.qos.logback.core.status.StatusUtil) o1).$init(arg1);
                    iA0 = ((api.ch.qos.logback.core.status.StatusUtil) o1).getHighestLevel(arg2);
                    i1 = 1;
                    if (iA0 < i1) { block = 5; continue; }
                case 4:
                    api.ch.qos.logback.core.util.StatusPrinter.print$2(o0, arg2);
                case 5:
                    return;
                case 6:
                    arg1 = api.java.lang.IllegalArgumentException.$allocate();
                    oA1 = "Context argument cannot be null";
                    ((api.java.lang.IllegalArgumentException) arg1).$init(oA1);
                    throw (Throwable) arg1;
            }
        }
    }

    /** setPrintStream(Ljava/io/PrintStream;)V */
    public static void setPrintStream(Object arg1) throws Throwable {
        api.ch.qos.logback.core.util.StatusPrinter.ps = arg1;
        return;
    }
}
