package lowered.ch.qos.logback.classic.turbo;

/** ch.qos.logback.classic.turbo.ReconfigureOnChangeFilter */
public final class ReconfigureOnChangeFilter {
    public static final long DEFAULT_REFRESH_PERIOD = 60000L;
    public static final long MASK_DECREASE_THRESHOLD = 800L;
    public static final long MASK_INCREASE_THRESHOLD = 100L;
    public static final int MAX_MASK = 65535;
    /** Lch/qos/logback/core/joran/spi/ConfigurationWatchList; */
    public Object configurationWatchList;
    public long invocationCounter;
    public volatile long lastMaskCheck;
    /** Ljava/net/URL; */
    public Object mainConfigurationURL;
    public volatile long mask;
    public volatile long nextCheck;
    public long refreshPeriod;

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        long l0 = 0L;
        ((api.ch.qos.logback.classic.turbo.TurboFilter) self).$init();
        l0 = 60000L;
        ((api.ch.qos.logback.classic.turbo.ReconfigureOnChangeFilter) self).refreshPeriod = l0;
        l0 = 0L;
        ((api.ch.qos.logback.classic.turbo.ReconfigureOnChangeFilter) self).invocationCounter = l0;
        l0 = 15L;
        ((api.ch.qos.logback.classic.turbo.ReconfigureOnChangeFilter) self).mask = l0;
        l0 = api.java.lang.System.currentTimeMillis();
        ((api.ch.qos.logback.classic.turbo.ReconfigureOnChangeFilter) self).lastMaskCheck = l0;
        return;
    }

    /** access$000(Lch/qos/logback/classic/turbo/ReconfigureOnChangeFilter;)Lch/qos/logback/core/Context; */
    public static Object access$000(Object arg1) throws Throwable {
        arg1 = ((api.ch.qos.logback.core.spi.ContextAwareBase) arg1).context;
        return arg1;
    }

    /** access$100(Lch/qos/logback/classic/turbo/ReconfigureOnChangeFilter;)Lch/qos/logback/core/Context; */
    public static Object access$100(Object arg1) throws Throwable {
        arg1 = ((api.ch.qos.logback.core.spi.ContextAwareBase) arg1).context;
        return arg1;
    }

    /** updateMaskIfNecessary(J)V */
    public static void updateMaskIfNecessary(Object self, long arg1) throws Throwable {
        int i0 = 0, iA1 = 0;
        long l0 = 0L, l2 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    l0 = ((api.ch.qos.logback.classic.turbo.ReconfigureOnChangeFilter) self).lastMaskCheck;
                    l0 = arg1 - l0;
                    ((api.ch.qos.logback.classic.turbo.ReconfigureOnChangeFilter) self).lastMaskCheck = arg1;
                    arg1 = 100L;
                    iA1 = Long.compare(l0, arg1);
                    if (iA1 >= 0) { block = 4; continue; }
                case 1:
                    arg1 = ((api.ch.qos.logback.classic.turbo.ReconfigureOnChangeFilter) self).mask;
                    l2 = 65535L;
                    iA1 = Long.compare(arg1, l2);
                    if (iA1 >= 0) { block = 4; continue; }
                case 2:
                    arg1 = ((api.ch.qos.logback.classic.turbo.ReconfigureOnChangeFilter) self).mask;
                    i0 = 1;
                    arg1 = arg1 << i0;
                    l0 = 1L;
                    arg1 = arg1 | l0;
                case 3:
                    ((api.ch.qos.logback.classic.turbo.ReconfigureOnChangeFilter) self).mask = arg1;
                    block = 6; continue;
                case 4:
                    arg1 = 800L;
                    iA1 = Long.compare(l0, arg1);
                    if (iA1 <= 0) { block = 6; continue; }
                case 5:
                    arg1 = ((api.ch.qos.logback.classic.turbo.ReconfigureOnChangeFilter) self).mask;
                    i0 = 2;
                    arg1 = arg1 >>> i0;
                    block = 3; continue;
                case 6:
                    return;
            }
        }
    }

    /** changeDetected(J)Z */
    public static int changeDetected(Object self, long arg1) throws Throwable {
        Object oA1 = null;
        int i0 = 0, iA1 = 0;
        long l0 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    l0 = ((api.ch.qos.logback.classic.turbo.ReconfigureOnChangeFilter) self).nextCheck;
                    i0 = Long.compare(arg1, l0);
                    if (i0 < 0) { block = 2; continue; }
                case 1:
                    ((api.ch.qos.logback.classic.turbo.ReconfigureOnChangeFilter) self).updateNextCheck(arg1);
                    oA1 = ((api.ch.qos.logback.classic.turbo.ReconfigureOnChangeFilter) self).configurationWatchList;
                    iA1 = ((api.ch.qos.logback.core.joran.spi.ConfigurationWatchList) oA1).changeDetected();
                    return iA1;
                case 2:
                    iA1 = 0;
                    oA1 = null;
                    return iA1;
            }
        }
    }

    /** decide(Lo9/f;Lch/qos/logback/classic/Logger;Lch/qos/logback/classic/Level;Ljava/lang/String;[Ljava/lang/Object;Ljava/lang/Throwable;)Lch/qos/logback/core/spi/FilterReply; */
    public static Object decide(Object self, Object arg1, Object arg2, Object arg3, Object arg4, Object arg5, Object arg6) throws Throwable {
        int iA1 = 0;
        long lA1 = 0L, lA3 = 0L;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    iA1 = ((api.ch.qos.logback.classic.turbo.TurboFilter) self).isStarted();
                    if (iA1 != 0) { block = 2; continue; }
                case 1:
                    arg1 = api.ch.qos.logback.core.spi.FilterReply.NEUTRAL;
                    return arg1;
                case 2:
                    lA1 = ((api.ch.qos.logback.classic.turbo.ReconfigureOnChangeFilter) self).invocationCounter;
                    lA3 = 1L;
                    lA3 = lA3 + lA1;
                    ((api.ch.qos.logback.classic.turbo.ReconfigureOnChangeFilter) self).invocationCounter = lA3;
                    lA3 = ((api.ch.qos.logback.classic.turbo.ReconfigureOnChangeFilter) self).mask;
                    lA1 = lA1 & lA3;
                    lA3 = ((api.ch.qos.logback.classic.turbo.ReconfigureOnChangeFilter) self).mask;
                    iA1 = Long.compare(lA1, lA3);
                    if (iA1 == 0) { block = 4; continue; }
                case 3:
                    arg1 = api.ch.qos.logback.core.spi.FilterReply.NEUTRAL;
                    return arg1;
                case 4:
                    lA1 = api.java.lang.System.currentTimeMillis();
                    arg3 = ((api.ch.qos.logback.classic.turbo.ReconfigureOnChangeFilter) self).configurationWatchList;
                    bridge.Runtime.lock(arg3);
                case 5:
                    try {
                        ((api.ch.qos.logback.classic.turbo.ReconfigureOnChangeFilter) self).updateMaskIfNecessary(lA1);
                        iA1 = ((api.ch.qos.logback.classic.turbo.ReconfigureOnChangeFilter) self).changeDetected(lA1);
                        if (iA1 == 0) { block = 8; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 7; continue;
                    }
                case 6:
                    try {
                        ((api.ch.qos.logback.classic.turbo.ReconfigureOnChangeFilter) self).disableSubsequentReconfiguration();
                        ((api.ch.qos.logback.classic.turbo.ReconfigureOnChangeFilter) self).detachReconfigurationToNewThread();
                        block = 8; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 7; continue;
                    }
                case 7:
                    try {
                        arg1 = caughtError;
                        block = 10; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 7; continue;
                    }
                case 8:
                    try {
                        bridge.Runtime.unlock(arg3);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 7; continue;
                    }
                case 9:
                    arg1 = api.ch.qos.logback.core.spi.FilterReply.NEUTRAL;
                    return arg1;
                case 10:
                    try {
                        bridge.Runtime.unlock(arg3);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 7; continue;
                    }
                case 11:
                    throw (Throwable) arg1;
            }
        }
    }

    /** detachReconfigurationToNewThread()V */
    public static void detachReconfigurationToNewThread(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = api.java.lang.StringBuilder.$allocate();
        ((api.java.lang.StringBuilder) o0).$init();
        o1 = "Detected change in [";
        ((api.java.lang.StringBuilder) o0).append(o1);
        o1 = ((api.ch.qos.logback.classic.turbo.ReconfigureOnChangeFilter) self).configurationWatchList;
        o1 = ((api.ch.qos.logback.core.joran.spi.ConfigurationWatchList) o1).getCopyOfFileWatchList();
        ((api.java.lang.StringBuilder) o0).append$2(o1);
        o1 = "]";
        ((api.java.lang.StringBuilder) o0).append(o1);
        o0 = ((api.java.lang.StringBuilder) o0).$toString();
        ((api.ch.qos.logback.core.spi.ContextAwareBase) self).addInfo(o0);
        o0 = ((api.ch.qos.logback.core.spi.ContextAwareBase) self).context;
        o0 = ((api.ch.qos.logback.core.Context) o0).getScheduledExecutorService();
        o1 = api.ch.qos.logback.classic.turbo.ReconfigureOnChangeFilter$ReconfiguringThread.$allocate();
        ((api.ch.qos.logback.classic.turbo.ReconfigureOnChangeFilter$ReconfiguringThread) o1).$init(self);
        ((api.java.util.concurrent.ExecutorService) o0).submit$2(o1);
        return;
    }

    /** disableSubsequentReconfiguration()V */
    public static void disableSubsequentReconfiguration(Object self) throws Throwable {
        long l0 = 0L;
        l0 = 9223372036854775807L;
        ((api.ch.qos.logback.classic.turbo.ReconfigureOnChangeFilter) self).nextCheck = l0;
        return;
    }

    /** getRefreshPeriod()J */
    public static long getRefreshPeriod(Object self) throws Throwable {
        long l0 = 0L;
        l0 = ((api.ch.qos.logback.classic.turbo.ReconfigureOnChangeFilter) self).refreshPeriod;
        return l0;
    }

    /** setRefreshPeriod(J)V */
    public static void setRefreshPeriod(Object self, long arg1) throws Throwable {
        ((api.ch.qos.logback.classic.turbo.ReconfigureOnChangeFilter) self).refreshPeriod = arg1;
        return;
    }

    /** start()V */
    public static void start(Object self) throws Throwable {
        Object o0 = null, o1 = null, o3 = null, o4 = null;
        long l1 = 0L, l3 = 0L;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.ch.qos.logback.core.spi.ContextAwareBase) self).context;
                    o0 = api.ch.qos.logback.core.joran.util.ConfigurationWatchListUtil.getConfigurationWatchList(o0);
                    ((api.ch.qos.logback.classic.turbo.ReconfigureOnChangeFilter) self).configurationWatchList = o0;
                    if (o0 == null) { block = 9; continue; }
                case 1:
                    o0 = ((api.ch.qos.logback.core.joran.spi.ConfigurationWatchList) o0).getMainURL();
                    ((api.ch.qos.logback.classic.turbo.ReconfigureOnChangeFilter) self).mainConfigurationURL = o0;
                    if (o0 != null) { block = 3; continue; }
                case 2:
                    o0 = "Due to missing top level configuration file, automatic reconfiguration is impossible.";
                    ((api.ch.qos.logback.core.spi.ContextAwareBase) self).addWarn(o0);
                    return;
                case 3:
                    o0 = ((api.ch.qos.logback.classic.turbo.ReconfigureOnChangeFilter) self).configurationWatchList;
                    o0 = ((api.ch.qos.logback.core.joran.spi.ConfigurationWatchList) o0).getCopyOfFileWatchList();
                    l1 = ((api.ch.qos.logback.classic.turbo.ReconfigureOnChangeFilter) self).refreshPeriod;
                    l3 = 1000L;
                    l1 = l1 / l3;
                    o3 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o3).$init();
                    o4 = "Will scan for changes in [";
                    ((api.java.lang.StringBuilder) o3).append(o4);
                    ((api.java.lang.StringBuilder) o3).append$2(o0);
                    o0 = "] every ";
                    ((api.java.lang.StringBuilder) o3).append(o0);
                    ((api.java.lang.StringBuilder) o3).append(l1);
                    o0 = " seconds. ";
                    ((api.java.lang.StringBuilder) o3).append(o0);
                    o0 = ((api.java.lang.StringBuilder) o3).$toString();
                    ((api.ch.qos.logback.core.spi.ContextAwareBase) self).addInfo(o0);
                    o0 = ((api.ch.qos.logback.classic.turbo.ReconfigureOnChangeFilter) self).configurationWatchList;
                    bridge.Runtime.lock(o0);
                case 4:
                    try {
                        l1 = api.java.lang.System.currentTimeMillis();
                        ((api.ch.qos.logback.classic.turbo.ReconfigureOnChangeFilter) self).updateNextCheck(l1);
                        bridge.Runtime.unlock(o0);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 5:
                    ((api.ch.qos.logback.classic.turbo.TurboFilter) self).$parent$start();
                    block = 10; continue;
                case 6:
                    o1 = caughtError;
                case 7:
                    try {
                        bridge.Runtime.unlock(o0);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 8:
                    throw (Throwable) o1;
                case 9:
                    o0 = "Empty ConfigurationWatchList in context";
                    ((api.ch.qos.logback.core.spi.ContextAwareBase) self).addWarn(o0);
                case 10:
                    return;
            }
        }
    }

    /** toString()Ljava/lang/String; */
    public static Object $toString(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        long l1 = 0L;
        o0 = api.java.lang.StringBuilder.$allocate();
        ((api.java.lang.StringBuilder) o0).$init();
        o1 = "ReconfigureOnChangeFilter{invocationCounter=";
        ((api.java.lang.StringBuilder) o0).append(o1);
        l1 = ((api.ch.qos.logback.classic.turbo.ReconfigureOnChangeFilter) self).invocationCounter;
        ((api.java.lang.StringBuilder) o0).append(l1);
        i1 = 125;
        ((api.java.lang.StringBuilder) o0).append$3(i1);
        o0 = ((api.java.lang.StringBuilder) o0).$toString();
        return o0;
    }

    /** updateNextCheck(J)V */
    public static void updateNextCheck(Object self, long arg1) throws Throwable {
        long l0 = 0L;
        l0 = ((api.ch.qos.logback.classic.turbo.ReconfigureOnChangeFilter) self).refreshPeriod;
        arg1 = arg1 + l0;
        ((api.ch.qos.logback.classic.turbo.ReconfigureOnChangeFilter) self).nextCheck = arg1;
        return;
    }
}
