package lowered.ch.qos.logback.core.status;

/** ch.qos.logback.core.status.OnPrintStreamStatusListenerBase */
public abstract class OnPrintStreamStatusListenerBase {
    public static final long DEFAULT_RETROSPECTIVE = 300L;
    public boolean isStarted;
    public String prefix;
    public long retrospectiveThresold;

    /** getPrintStream()Ljava/io/PrintStream; */
    public abstract Object getPrintStream();

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        long l0 = 0L;
        ((api.ch.qos.logback.core.spi.ContextAwareBase) self).$init();
        i0 = 0;
        o0 = null;
        ((api.ch.qos.logback.core.status.OnPrintStreamStatusListenerBase) self).isStarted = i0;
        l0 = 300L;
        ((api.ch.qos.logback.core.status.OnPrintStreamStatusListenerBase) self).retrospectiveThresold = l0;
        return;
    }

    /** isElapsedTimeLongerThanThreshold(JJ)Z */
    public static int isElapsedTimeLongerThanThreshold(Object self, long arg1, long arg2) throws Throwable {
        Object oA1 = null;
        int iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg1 = arg1 - arg2;
                    arg2 = ((api.ch.qos.logback.core.status.OnPrintStreamStatusListenerBase) self).retrospectiveThresold;
                    iA1 = Long.compare(arg1, arg2);
                    if (iA1 >= 0) { block = 2; continue; }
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

    /** print(Lch/qos/logback/core/status/Status;)V */
    public static void print(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o0).$init();
                    o1 = ((api.ch.qos.logback.core.status.OnPrintStreamStatusListenerBase) self).prefix;
                    if (o1 == null) { block = 2; continue; }
                case 1:
                    ((api.java.lang.StringBuilder) o0).append(o1);
                case 2:
                    o1 = "";
                    api.ch.qos.logback.core.util.StatusPrinter.buildStr(o0, o1, arg1);
                    arg1 = ((api.ch.qos.logback.core.status.OnPrintStreamStatusListenerBase) self).getPrintStream();
                    ((api.java.io.PrintStream) arg1).print$2(o0);
                    return;
            }
        }
    }

    /** retrospectivePrint()V */
    public static void retrospectivePrint(Object self) throws Throwable {
        Object o0 = null, o2 = null, o3 = null, o4 = null;
        int i3 = 0, i4 = 0;
        long l0 = 0L, l4 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.ch.qos.logback.core.spi.ContextAwareBase) self).context;
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    return;
                case 2:
                    l0 = api.java.lang.System.currentTimeMillis();
                    o2 = ((api.ch.qos.logback.core.spi.ContextAwareBase) self).context;
                    o2 = ((api.ch.qos.logback.core.Context) o2).getStatusManager();
                    o2 = ((api.ch.qos.logback.core.status.StatusManager) o2).getCopyOfStatusList();
                    o2 = ((api.java.util.List) o2).iterator();
                case 3:
                    i3 = ((api.java.util.Iterator) o2).hasNext();
                    if (i3 == 0) { block = 6; continue; }
                case 4:
                    o3 = ((api.java.util.Iterator) o2).next();
                    o3 = bridge.Runtime.cast(o3, api.ch.qos.logback.core.status.Status.class);
                    o4 = ((api.ch.qos.logback.core.status.Status) o3).getDate();
                    l4 = ((api.java.lang.Long) o4).longValue();
                    i4 = ((api.ch.qos.logback.core.status.OnPrintStreamStatusListenerBase) self).isElapsedTimeLongerThanThreshold(l0, l4);
                    if (i4 == 0) { block = 3; continue; }
                case 5:
                    ((api.ch.qos.logback.core.status.OnPrintStreamStatusListenerBase) self).print(o3);
                    block = 3; continue;
                case 6:
                    return;
            }
        }
    }

    /** addStatusEvent(Lch/qos/logback/core/status/Status;)V */
    public static void addStatusEvent(Object self, Object arg1) throws Throwable {
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.ch.qos.logback.core.status.OnPrintStreamStatusListenerBase) self).isStarted;
                    if (i0 != 0) { block = 2; continue; }
                case 1:
                    return;
                case 2:
                    ((api.ch.qos.logback.core.status.OnPrintStreamStatusListenerBase) self).print(arg1);
                    return;
            }
        }
    }

    /** getPrefix()Ljava/lang/String; */
    public static Object getPrefix(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.ch.qos.logback.core.status.OnPrintStreamStatusListenerBase) self).prefix;
        return o0;
    }

    /** getRetrospective()J */
    public static long getRetrospective(Object self) throws Throwable {
        long l0 = 0L;
        l0 = ((api.ch.qos.logback.core.status.OnPrintStreamStatusListenerBase) self).retrospectiveThresold;
        return l0;
    }

    /** isStarted()Z */
    public static int isStarted(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.ch.qos.logback.core.status.OnPrintStreamStatusListenerBase) self).isStarted;
        return i0;
    }

    /** setPrefix(Ljava/lang/String;)V */
    public static void setPrefix(Object self, Object arg1) throws Throwable {
        ((api.ch.qos.logback.core.status.OnPrintStreamStatusListenerBase) self).prefix = arg1;
        return;
    }

    /** setRetrospective(J)V */
    public static void setRetrospective(Object self, long arg1) throws Throwable {
        ((api.ch.qos.logback.core.status.OnPrintStreamStatusListenerBase) self).retrospectiveThresold = arg1;
        return;
    }

    /** start()V */
    public static void start(Object self) throws Throwable {
        int i0 = 0;
        long l0 = 0L, l2 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 1;
                    ((api.ch.qos.logback.core.status.OnPrintStreamStatusListenerBase) self).isStarted = i0;
                    l0 = ((api.ch.qos.logback.core.status.OnPrintStreamStatusListenerBase) self).retrospectiveThresold;
                    l2 = 0L;
                    i0 = Long.compare(l0, l2);
                    if (i0 <= 0) { block = 2; continue; }
                case 1:
                    ((api.ch.qos.logback.core.status.OnPrintStreamStatusListenerBase) self).retrospectivePrint();
                case 2:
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
        ((api.ch.qos.logback.core.status.OnPrintStreamStatusListenerBase) self).isStarted = i0;
        return;
    }
}
