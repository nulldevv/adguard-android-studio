package lowered.ch.qos.logback.core.status;

/** ch.qos.logback.core.status.StatusUtil */
public final class StatusUtil {
    /** Lch/qos/logback/core/status/StatusManager; */
    public Object sm;

    /** <init>(Lch/qos/logback/core/Context;)V */
    public static void initialize(Object self, Object arg1) throws Throwable {
        ((api.java.lang.Object) self).$init();
        arg1 = ((api.ch.qos.logback.core.Context) arg1).getStatusManager();
        ((api.ch.qos.logback.core.status.StatusUtil) self).sm = arg1;
        return;
    }

    /** <init>(Lch/qos/logback/core/status/StatusManager;)V */
    public static void initialize$2(Object self, Object arg1) throws Throwable {
        ((api.java.lang.Object) self).$init();
        ((api.ch.qos.logback.core.status.StatusUtil) self).sm = arg1;
        return;
    }

    /** contextHasStatusListener(Lch/qos/logback/core/Context;)Z */
    public static int contextHasStatusListener(Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0, iA0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg1 = ((api.ch.qos.logback.core.Context) arg1).getStatusManager();
                    i0 = 0;
                    o0 = null;
                    if (arg1 != null) { block = 2; continue; }
                case 1:
                    return i0;
                case 2:
                    arg1 = ((api.ch.qos.logback.core.status.StatusManager) arg1).getCopyOfStatusListenerList();
                    if (arg1 == null) { block = 6; continue; }
                case 3:
                    iA0 = ((api.java.util.List) arg1).size();
                    if (iA0 != 0) { block = 5; continue; }
                case 4:
                    block = 6; continue;
                case 5:
                    iA0 = 1;
                    return iA0;
                case 6:
                    return i0;
            }
        }
    }

    /** filterStatusListByTimeThreshold(Ljava/util/List;J)Ljava/util/List; */
    public static Object filterStatusListByTimeThreshold(Object arg1, long arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i1 = 0, i2 = 0;
        long l2 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.java.util.ArrayList.$allocate();
                    ((api.java.util.ArrayList) o0).$init();
                    arg1 = ((api.java.util.List) arg1).iterator();
                case 1:
                    i1 = ((api.java.util.Iterator) arg1).hasNext();
                    if (i1 == 0) { block = 4; continue; }
                case 2:
                    o1 = ((api.java.util.Iterator) arg1).next();
                    o1 = bridge.Runtime.cast(o1, api.ch.qos.logback.core.status.Status.class);
                    o2 = ((api.ch.qos.logback.core.status.Status) o1).getDate();
                    l2 = ((api.java.lang.Long) o2).longValue();
                    i2 = Long.compare(l2, arg2);
                    if (i2 < 0) { block = 1; continue; }
                case 3:
                    ((api.java.util.List) o0).add(o1);
                    block = 1; continue;
                case 4:
                    return o0;
            }
        }
    }

    /** addError(Ljava/lang/Object;Ljava/lang/String;Ljava/lang/Throwable;)V */
    public static void addError(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null;
        o0 = api.ch.qos.logback.core.status.ErrorStatus.$allocate();
        ((api.ch.qos.logback.core.status.ErrorStatus) o0).$init(arg2, arg1, arg3);
        ((api.ch.qos.logback.core.status.StatusUtil) self).addStatus(o0);
        return;
    }

    /** addInfo(Ljava/lang/Object;Ljava/lang/String;)V */
    public static void addInfo(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        o0 = api.ch.qos.logback.core.status.InfoStatus.$allocate();
        ((api.ch.qos.logback.core.status.InfoStatus) o0).$init(arg2, arg1);
        ((api.ch.qos.logback.core.status.StatusUtil) self).addStatus(o0);
        return;
    }

    /** addStatus(Lch/qos/logback/core/status/Status;)V */
    public static void addStatus(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.ch.qos.logback.core.status.StatusUtil) self).sm;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    ((api.ch.qos.logback.core.status.StatusManager) o0).add(arg1);
                case 2:
                    return;
            }
        }
    }

    /** addWarn(Ljava/lang/Object;Ljava/lang/String;)V */
    public static void addWarn(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        o0 = api.ch.qos.logback.core.status.WarnStatus.$allocate();
        ((api.ch.qos.logback.core.status.WarnStatus) o0).$init(arg2, arg1);
        ((api.ch.qos.logback.core.status.StatusUtil) self).addStatus(o0);
        return;
    }

    /** containsException(Ljava/lang/Class;)Z */
    public static int containsException(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i1 = 0, i2 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.ch.qos.logback.core.status.StatusUtil) self).sm;
                    o0 = ((api.ch.qos.logback.core.status.StatusManager) o0).getCopyOfStatusList();
                    o0 = ((api.java.util.List) o0).iterator();
                case 1:
                    i1 = ((api.java.util.Iterator) o0).hasNext();
                    if (i1 == 0) { block = 7; continue; }
                case 2:
                    o1 = ((api.java.util.Iterator) o0).next();
                    o1 = bridge.Runtime.cast(o1, api.ch.qos.logback.core.status.Status.class);
                    o1 = ((api.ch.qos.logback.core.status.Status) o1).getThrowable();
                case 3:
                    if (o1 == null) { block = 1; continue; }
                case 4:
                    o2 = ((api.java.lang.Object) o1).$getClass();
                    o2 = ((api.java.lang.Class) o2).getName();
                    o3 = ((api.java.lang.Class) arg1).getName();
                    i2 = ((api.java.lang.String) o2).$equals(o3);
                    if (i2 == 0) { block = 6; continue; }
                case 5:
                    iA1 = 1;
                    return iA1;
                case 6:
                    o1 = ((api.java.lang.Throwable) o1).getCause();
                    block = 3; continue;
                case 7:
                    iA1 = 0;
                    arg1 = null;
                    return iA1;
            }
        }
    }

    /** containsMatch(ILjava/lang/String;)Z */
    public static int containsMatch(Object self, int arg1, Object arg2) throws Throwable {
        long l0 = 0L;
        l0 = 0L;
        arg1 = ((api.ch.qos.logback.core.status.StatusUtil) self).containsMatch(l0, arg1, arg2);
        return arg1;
    }

    /** containsMatch(JILjava/lang/String;)Z */
    public static int containsMatch$2(Object self, long arg1, int arg2, Object arg3) throws Throwable {
        Object o0 = null, oA1 = null, oA2 = null;
        int i0 = 0, iA1 = 0, iA4 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.ch.qos.logback.core.status.StatusUtil) self).sm;
                    o0 = ((api.ch.qos.logback.core.status.StatusManager) o0).getCopyOfStatusList();
                    oA1 = api.ch.qos.logback.core.status.StatusUtil.filterStatusListByTimeThreshold(o0, arg1);
                    oA2 = api.java.util.regex.Pattern.compile(arg3);
                    oA1 = ((api.java.util.List) oA1).iterator();
                case 1:
                    iA4 = ((api.java.util.Iterator) oA1).hasNext();
                    if (iA4 == 0) { block = 6; continue; }
                case 2:
                    arg3 = ((api.java.util.Iterator) oA1).next();
                    arg3 = bridge.Runtime.cast(arg3, api.ch.qos.logback.core.status.Status.class);
                    i0 = ((api.ch.qos.logback.core.status.Status) arg3).getLevel();
                    if (arg2 == i0) { block = 4; continue; }
                case 3:
                    block = 1; continue;
                case 4:
                    arg3 = ((api.ch.qos.logback.core.status.Status) arg3).getMessage();
                    arg3 = ((api.java.util.regex.Pattern) oA2).matcher(arg3);
                    iA4 = ((api.java.util.regex.Matcher) arg3).lookingAt();
                    if (iA4 == 0) { block = 1; continue; }
                case 5:
                    iA1 = 1;
                    return iA1;
                case 6:
                    iA1 = 0;
                    oA1 = null;
                    return iA1;
            }
        }
    }

    /** containsMatch(Ljava/lang/String;)Z */
    public static int containsMatch$3(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg1 = api.java.util.regex.Pattern.compile(arg1);
                    o0 = ((api.ch.qos.logback.core.status.StatusUtil) self).sm;
                    o0 = ((api.ch.qos.logback.core.status.StatusManager) o0).getCopyOfStatusList();
                    o0 = ((api.java.util.List) o0).iterator();
                case 1:
                    i1 = ((api.java.util.Iterator) o0).hasNext();
                    if (i1 == 0) { block = 4; continue; }
                case 2:
                    o1 = ((api.java.util.Iterator) o0).next();
                    o1 = bridge.Runtime.cast(o1, api.ch.qos.logback.core.status.Status.class);
                    o1 = ((api.ch.qos.logback.core.status.Status) o1).getMessage();
                    o1 = ((api.java.util.regex.Pattern) arg1).matcher(o1);
                    i1 = ((api.java.util.regex.Matcher) o1).lookingAt();
                    if (i1 == 0) { block = 1; continue; }
                case 3:
                    iA1 = 1;
                    return iA1;
                case 4:
                    iA1 = 0;
                    arg1 = null;
                    return iA1;
            }
        }
    }

    /** getHighestLevel(J)I */
    public static int getHighestLevel(Object self, long arg1) throws Throwable {
        Object o0 = null, oA1 = null, oA2 = null;
        int i0 = 0, i1 = 0, iA2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.ch.qos.logback.core.status.StatusUtil) self).sm;
                    o0 = ((api.ch.qos.logback.core.status.StatusManager) o0).getCopyOfStatusList();
                    oA1 = api.ch.qos.logback.core.status.StatusUtil.filterStatusListByTimeThreshold(o0, arg1);
                    oA1 = ((api.java.util.List) oA1).iterator();
                    iA2 = 0;
                    oA2 = null;
                case 1:
                    i0 = ((api.java.util.Iterator) oA1).hasNext();
                    if (i0 == 0) { block = 4; continue; }
                case 2:
                    o0 = ((api.java.util.Iterator) oA1).next();
                    o0 = bridge.Runtime.cast(o0, api.ch.qos.logback.core.status.Status.class);
                    i1 = ((api.ch.qos.logback.core.status.Status) o0).getLevel();
                    if (i1 <= iA2) { block = 1; continue; }
                case 3:
                    iA2 = ((api.ch.qos.logback.core.status.Status) o0).getLevel();
                    block = 1; continue;
                case 4:
                    return iA2;
            }
        }
    }

    /** hasXMLParsingErrors(J)Z */
    public static int hasXMLParsingErrors(Object self, long arg1) throws Throwable {
        Object o1 = null;
        int i0 = 0, iA1 = 0;
        i0 = 2;
        o1 = "XML_PARSING";
        iA1 = ((api.ch.qos.logback.core.status.StatusUtil) self).containsMatch(arg1, i0, o1);
        return iA1;
    }

    /** isErrorFree(J)Z */
    public static int isErrorFree(Object self, long arg1) throws Throwable {
        Object oA1 = null;
        int i0 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 2;
                    iA1 = ((api.ch.qos.logback.core.status.StatusUtil) self).getHighestLevel(arg1);
                    if (i0 <= iA1) { block = 2; continue; }
                case 1:
                    iA1 = 1;
                    block = 3; continue;
                case 2:
                    iA1 = 0;
                    oA1 = null;
                case 3:
                    return iA1;
            }
        }
    }

    /** isWarningOrErrorFree(J)Z */
    public static int isWarningOrErrorFree(Object self, long arg1) throws Throwable {
        Object oA2 = null;
        int iA1 = 0, iA2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    iA1 = ((api.ch.qos.logback.core.status.StatusUtil) self).getHighestLevel(arg1);
                    iA2 = 1;
                    if (iA2 <= iA1) { block = 2; continue; }
                case 1:
                    block = 3; continue;
                case 2:
                    iA2 = 0;
                    oA2 = null;
                case 3:
                    return iA2;
            }
        }
    }

    /** matchCount(Ljava/lang/String;)I */
    public static int matchCount(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg1 = api.java.util.regex.Pattern.compile(arg1);
                    o0 = ((api.ch.qos.logback.core.status.StatusUtil) self).sm;
                    o0 = ((api.ch.qos.logback.core.status.StatusManager) o0).getCopyOfStatusList();
                    o0 = ((api.java.util.List) o0).iterator();
                    i1 = 0;
                    o1 = null;
                case 1:
                    i2 = ((api.java.util.Iterator) o0).hasNext();
                    if (i2 == 0) { block = 4; continue; }
                case 2:
                    o2 = ((api.java.util.Iterator) o0).next();
                    o2 = bridge.Runtime.cast(o2, api.ch.qos.logback.core.status.Status.class);
                    o2 = ((api.ch.qos.logback.core.status.Status) o2).getMessage();
                    o2 = ((api.java.util.regex.Pattern) arg1).matcher(o2);
                    i2 = ((api.java.util.regex.Matcher) o2).lookingAt();
                    if (i2 == 0) { block = 1; continue; }
                case 3:
                    i1 = i1 + 1;
                    block = 1; continue;
                case 4:
                    return i1;
            }
        }
    }

    /** noXMLParsingErrorsOccurred(J)Z */
    public static int noXMLParsingErrorsOccurred(Object self, long arg1) throws Throwable {
        int iA1 = 0;
        iA1 = ((api.ch.qos.logback.core.status.StatusUtil) self).hasXMLParsingErrors(arg1);
        iA1 = iA1 ^ 1;
        return iA1;
    }

    /** timeOfLastReset()J */
    public static long timeOfLastReset(Object self) throws Throwable {
        Object o0 = null, o4 = null, o5 = null, o6 = null;
        int i3 = 0, i5 = 0;
        long l0 = 0L, l1 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.ch.qos.logback.core.status.StatusUtil) self).sm;
                    o0 = ((api.ch.qos.logback.core.status.StatusManager) o0).getCopyOfStatusList();
                    l1 = -1L;
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    return l1;
                case 2:
                    i3 = ((api.java.util.List) o0).size();
                    i3 = i3 + -1;
                case 3:
                    if (i3 < 0) { block = 7; continue; }
                case 4:
                    o4 = ((api.java.util.List) o0).get(i3);
                    o4 = bridge.Runtime.cast(o4, api.ch.qos.logback.core.status.Status.class);
                    o5 = ((api.ch.qos.logback.core.status.Status) o4).getMessage();
                    o6 = "Will reset and reconfigure context ";
                    i5 = ((api.java.lang.String) o6).$equals(o5);
                    if (i5 == 0) { block = 6; continue; }
                case 5:
                    o0 = ((api.ch.qos.logback.core.status.Status) o4).getDate();
                    l0 = ((api.java.lang.Long) o0).longValue();
                    return l0;
                case 6:
                    i3 = i3 + -1;
                    block = 3; continue;
                case 7:
                    return l1;
            }
        }
    }
}
