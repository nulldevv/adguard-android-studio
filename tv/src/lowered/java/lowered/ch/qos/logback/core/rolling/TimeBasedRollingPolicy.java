package lowered.ch.qos.logback.core.rolling;

/** ch.qos.logback.core.rolling.TimeBasedRollingPolicy */
public final class TimeBasedRollingPolicy {
    public static final String FNP_NOT_SET = "The FileNamePattern option must be set before using TimeBasedRollingPolicy. ";
    /** Lch/qos/logback/core/rolling/helper/ArchiveRemover; */
    public Object archiveRemover;
    public boolean cleanHistoryOnStart;
    /** Ljava/util/concurrent/Future; */
    public Object cleanUpFuture;
    /** Ljava/util/concurrent/Future; */
    public Object compressionFuture;
    /** Lch/qos/logback/core/rolling/helper/Compressor; */
    public Object compressor;
    /** Lch/qos/logback/core/rolling/helper/FileNamePattern; */
    public Object fileNamePatternWithoutCompSuffix;
    public int maxHistory;
    /** Lch/qos/logback/core/rolling/helper/RenameUtil; */
    public Object renameUtil;
    /** Lch/qos/logback/core/rolling/TimeBasedFileNamingAndTriggeringPolicy; */
    public Object timeBasedFileNamingAndTriggeringPolicy;
    /** Lch/qos/logback/core/util/FileSize; */
    public Object totalSizeCap;

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0;
        long l2 = 0L;
        ((api.ch.qos.logback.core.rolling.RollingPolicyBase) self).$init();
        o0 = api.ch.qos.logback.core.rolling.helper.RenameUtil.$allocate();
        ((api.ch.qos.logback.core.rolling.helper.RenameUtil) o0).$init();
        ((api.ch.qos.logback.core.rolling.TimeBasedRollingPolicy) self).renameUtil = o0;
        i0 = 0;
        o0 = null;
        ((api.ch.qos.logback.core.rolling.TimeBasedRollingPolicy) self).maxHistory = i0;
        o1 = api.ch.qos.logback.core.util.FileSize.$allocate();
        l2 = 0L;
        ((api.ch.qos.logback.core.util.FileSize) o1).$init(l2);
        ((api.ch.qos.logback.core.rolling.TimeBasedRollingPolicy) self).totalSizeCap = o1;
        ((api.ch.qos.logback.core.rolling.TimeBasedRollingPolicy) self).cleanHistoryOnStart = i0;
        return;
    }

    /** transformFileNamePattern2ZipEntry(Ljava/lang/String;)Ljava/lang/String; */
    public static Object transformFileNamePattern2ZipEntry(Object self, Object arg1) throws Throwable {
        arg1 = api.ch.qos.logback.core.rolling.helper.FileFilterUtil.slashify(arg1);
        arg1 = api.ch.qos.logback.core.rolling.helper.FileFilterUtil.afterLastSlash(arg1);
        return arg1;
    }

    /** waitForAsynchronousJobToStop(Ljava/util/concurrent/Future;Ljava/lang/String;)V */
    public static void waitForAsynchronousJobToStop(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        long l2 = 0L;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = " job to finish";
                    if (arg1 == null) { block = 8; continue; }
                case 1:
                    try {
                        o1 = api.java.util.concurrent.TimeUnit.SECONDS;
                        l2 = 30L;
                        ((api.java.util.concurrent.Future) arg1).get(l2, o1);
                    } catch (caught.api.java.util.concurrent.TimeoutException error) {
                        caughtError = error;
                        block = 4; continue;
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 2:
                    block = 8; continue;
                case 3:
                    arg1 = caughtError;
                    block = 5; continue;
                case 4:
                    arg1 = caughtError;
                    block = 7; continue;
                case 5:
                    o1 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o1).$init();
                    o2 = "Unexpected exception while waiting for ";
                case 6:
                    ((api.java.lang.StringBuilder) o1).append(o2);
                    ((api.java.lang.StringBuilder) o1).append(arg2);
                    ((api.java.lang.StringBuilder) o1).append(o0);
                    arg2 = ((api.java.lang.StringBuilder) o1).$toString();
                    ((api.ch.qos.logback.core.spi.ContextAwareBase) self).addError(arg2, arg1);
                    block = 8; continue;
                case 7:
                    o1 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o1).$init();
                    o2 = "Timeout while waiting for ";
                    block = 6; continue;
                case 8:
                    return;
            }
        }
    }

    /** getActiveFileName()Ljava/lang/String; */
    public static Object getActiveFileName(Object self) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.ch.qos.logback.core.rolling.RollingPolicyBase) self).getParentsRawFileProperty();
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    return o0;
                case 2:
                    o0 = ((api.ch.qos.logback.core.rolling.TimeBasedRollingPolicy) self).timeBasedFileNamingAndTriggeringPolicy;
                    o0 = ((api.ch.qos.logback.core.rolling.TimeBasedFileNamingAndTriggeringPolicy) o0).getCurrentPeriodsFileNameWithoutCompressionSuffix();
                    return o0;
            }
        }
    }

    /** getMaxHistory()I */
    public static int getMaxHistory(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.ch.qos.logback.core.rolling.TimeBasedRollingPolicy) self).maxHistory;
        return i0;
    }

    /** getTimeBasedFileNamingAndTriggeringPolicy()Lch/qos/logback/core/rolling/TimeBasedFileNamingAndTriggeringPolicy; */
    public static Object getTimeBasedFileNamingAndTriggeringPolicy(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.ch.qos.logback.core.rolling.TimeBasedRollingPolicy) self).timeBasedFileNamingAndTriggeringPolicy;
        return o0;
    }

    /** isCleanHistoryOnStart()Z */
    public static int isCleanHistoryOnStart(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.ch.qos.logback.core.rolling.TimeBasedRollingPolicy) self).cleanHistoryOnStart;
        return i0;
    }

    /** isTriggeringEvent(Ljava/io/File;Ljava/lang/Object;)Z */
    public static int isTriggeringEvent(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        int iA1 = 0;
        o0 = ((api.ch.qos.logback.core.rolling.TimeBasedRollingPolicy) self).timeBasedFileNamingAndTriggeringPolicy;
        iA1 = ((api.ch.qos.logback.core.rolling.TriggeringPolicy) o0).isTriggeringEvent(arg1, arg2);
        return iA1;
    }

    /** isUnboundedTotalSizeCap()Z */
    public static int isUnboundedTotalSizeCap(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        long l0 = 0L, l2 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.ch.qos.logback.core.rolling.TimeBasedRollingPolicy) self).totalSizeCap;
                    l0 = ((api.ch.qos.logback.core.util.FileSize) o0).getSize();
                    l2 = 0L;
                    i0 = Long.compare(l0, l2);
                    if (i0 != 0) { block = 2; continue; }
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

    /** renameRawAndAsyncCompress(Ljava/lang/String;Ljava/lang/String;)Ljava/util/concurrent/Future; */
    public static Object renameRawAndAsyncCompress(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        long l2 = 0L;
        o0 = ((api.ch.qos.logback.core.rolling.RollingPolicyBase) self).getParentsRawFileProperty();
        o1 = api.java.lang.StringBuilder.$allocate();
        ((api.java.lang.StringBuilder) o1).$init();
        ((api.java.lang.StringBuilder) o1).append(arg1);
        l2 = api.java.lang.System.nanoTime();
        ((api.java.lang.StringBuilder) o1).append(l2);
        o2 = ".tmp";
        ((api.java.lang.StringBuilder) o1).append(o2);
        o1 = ((api.java.lang.StringBuilder) o1).$toString();
        o2 = ((api.ch.qos.logback.core.rolling.TimeBasedRollingPolicy) self).renameUtil;
        ((api.ch.qos.logback.core.rolling.helper.RenameUtil) o2).rename(o0, o1);
        o0 = ((api.ch.qos.logback.core.rolling.TimeBasedRollingPolicy) self).compressor;
        arg1 = ((api.ch.qos.logback.core.rolling.helper.Compressor) o0).asyncCompress(o1, arg1, arg2);
        return arg1;
    }

    /** rollover()V */
    public static void rollover(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        long l1 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.ch.qos.logback.core.rolling.TimeBasedRollingPolicy) self).timeBasedFileNamingAndTriggeringPolicy;
                    o0 = ((api.ch.qos.logback.core.rolling.TimeBasedFileNamingAndTriggeringPolicy) o0).getElapsedPeriodsFileName();
                    o1 = api.ch.qos.logback.core.rolling.helper.FileFilterUtil.afterLastSlash(o0);
                    o2 = ((api.ch.qos.logback.core.rolling.RollingPolicyBase) self).compressionMode;
                    o3 = api.ch.qos.logback.core.rolling.helper.CompressionMode.NONE;
                    if (o2 != o3) { block = 3; continue; }
                case 1:
                    o1 = ((api.ch.qos.logback.core.rolling.RollingPolicyBase) self).getParentsRawFileProperty();
                    if (o1 == null) { block = 7; continue; }
                case 2:
                    o1 = ((api.ch.qos.logback.core.rolling.TimeBasedRollingPolicy) self).renameUtil;
                    o2 = ((api.ch.qos.logback.core.rolling.RollingPolicyBase) self).getParentsRawFileProperty();
                    ((api.ch.qos.logback.core.rolling.helper.RenameUtil) o1).rename(o2, o0);
                    block = 7; continue;
                case 3:
                    o2 = ((api.ch.qos.logback.core.rolling.RollingPolicyBase) self).getParentsRawFileProperty();
                    if (o2 != null) { block = 6; continue; }
                case 4:
                    o2 = ((api.ch.qos.logback.core.rolling.TimeBasedRollingPolicy) self).compressor;
                    o0 = ((api.ch.qos.logback.core.rolling.helper.Compressor) o2).asyncCompress(o0, o0, o1);
                case 5:
                    ((api.ch.qos.logback.core.rolling.TimeBasedRollingPolicy) self).compressionFuture = o0;
                    block = 7; continue;
                case 6:
                    o0 = ((api.ch.qos.logback.core.rolling.TimeBasedRollingPolicy) self).renameRawAndAsyncCompress(o0, o1);
                    block = 5; continue;
                case 7:
                    o0 = ((api.ch.qos.logback.core.rolling.TimeBasedRollingPolicy) self).archiveRemover;
                    if (o0 == null) { block = 9; continue; }
                case 8:
                    o0 = api.java.util.Date.$allocate();
                    o1 = ((api.ch.qos.logback.core.rolling.TimeBasedRollingPolicy) self).timeBasedFileNamingAndTriggeringPolicy;
                    l1 = ((api.ch.qos.logback.core.rolling.TimeBasedFileNamingAndTriggeringPolicy) o1).getCurrentTime();
                    ((api.java.util.Date) o0).$init(l1);
                    o1 = ((api.ch.qos.logback.core.rolling.TimeBasedRollingPolicy) self).archiveRemover;
                    o0 = ((api.ch.qos.logback.core.rolling.helper.ArchiveRemover) o1).cleanAsynchronously(o0);
                    ((api.ch.qos.logback.core.rolling.TimeBasedRollingPolicy) self).cleanUpFuture = o0;
                case 9:
                    return;
            }
        }
    }

    /** setCleanHistoryOnStart(Z)V */
    public static void setCleanHistoryOnStart(Object self, int arg1) throws Throwable {
        ((api.ch.qos.logback.core.rolling.TimeBasedRollingPolicy) self).cleanHistoryOnStart = arg1;
        return;
    }

    /** setMaxHistory(I)V */
    public static void setMaxHistory(Object self, int arg1) throws Throwable {
        ((api.ch.qos.logback.core.rolling.TimeBasedRollingPolicy) self).maxHistory = arg1;
        return;
    }

    /** setTimeBasedFileNamingAndTriggeringPolicy(Lch/qos/logback/core/rolling/TimeBasedFileNamingAndTriggeringPolicy;)V */
    public static void setTimeBasedFileNamingAndTriggeringPolicy(Object self, Object arg1) throws Throwable {
        ((api.ch.qos.logback.core.rolling.TimeBasedRollingPolicy) self).timeBasedFileNamingAndTriggeringPolicy = arg1;
        return;
    }

    /** setTotalSizeCap(Lch/qos/logback/core/util/FileSize;)V */
    public static void setTotalSizeCap(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = api.java.lang.StringBuilder.$allocate();
        ((api.java.lang.StringBuilder) o0).$init();
        o1 = "setting totalSizeCap to ";
        ((api.java.lang.StringBuilder) o0).append(o1);
        o1 = ((api.ch.qos.logback.core.util.FileSize) arg1).$toString();
        ((api.java.lang.StringBuilder) o0).append(o1);
        o0 = ((api.java.lang.StringBuilder) o0).$toString();
        ((api.ch.qos.logback.core.spi.ContextAwareBase) self).addInfo(o0);
        ((api.ch.qos.logback.core.rolling.TimeBasedRollingPolicy) self).totalSizeCap = arg1;
        return;
    }

    /** start()V */
    public static void start(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, i1 = 0;
        long l1 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.ch.qos.logback.core.rolling.TimeBasedRollingPolicy) self).renameUtil;
                    o1 = ((api.ch.qos.logback.core.spi.ContextAwareBase) self).context;
                    ((api.ch.qos.logback.core.spi.ContextAwareBase) o0).setContext(o1);
                    o0 = ((api.ch.qos.logback.core.rolling.RollingPolicyBase) self).fileNamePatternStr;
                    if (o0 == null) { block = 13; continue; }
                case 1:
                    o0 = api.ch.qos.logback.core.rolling.helper.FileNamePattern.$allocate();
                    o1 = ((api.ch.qos.logback.core.rolling.RollingPolicyBase) self).fileNamePatternStr;
                    o2 = ((api.ch.qos.logback.core.spi.ContextAwareBase) self).context;
                    ((api.ch.qos.logback.core.rolling.helper.FileNamePattern) o0).$init(o1, o2);
                    ((api.ch.qos.logback.core.rolling.RollingPolicyBase) self).fileNamePattern = o0;
                    ((api.ch.qos.logback.core.rolling.RollingPolicyBase) self).determineCompressionMode();
                    o0 = api.ch.qos.logback.core.rolling.helper.Compressor.$allocate();
                    o1 = ((api.ch.qos.logback.core.rolling.RollingPolicyBase) self).compressionMode;
                    ((api.ch.qos.logback.core.rolling.helper.Compressor) o0).$init(o1);
                    ((api.ch.qos.logback.core.rolling.TimeBasedRollingPolicy) self).compressor = o0;
                    o1 = ((api.ch.qos.logback.core.spi.ContextAwareBase) self).context;
                    ((api.ch.qos.logback.core.spi.ContextAwareBase) o0).setContext(o1);
                    o0 = api.ch.qos.logback.core.rolling.helper.FileNamePattern.$allocate();
                    o1 = ((api.ch.qos.logback.core.rolling.RollingPolicyBase) self).fileNamePatternStr;
                    o2 = ((api.ch.qos.logback.core.rolling.RollingPolicyBase) self).compressionMode;
                    o1 = api.ch.qos.logback.core.rolling.helper.Compressor.computeFileNameStrWithoutCompSuffix(o1, o2);
                    o2 = ((api.ch.qos.logback.core.spi.ContextAwareBase) self).context;
                    ((api.ch.qos.logback.core.rolling.helper.FileNamePattern) o0).$init(o1, o2);
                    ((api.ch.qos.logback.core.rolling.TimeBasedRollingPolicy) self).fileNamePatternWithoutCompSuffix = o0;
                    o0 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o0).$init();
                    o1 = "Will use the pattern ";
                    ((api.java.lang.StringBuilder) o0).append(o1);
                    o1 = ((api.ch.qos.logback.core.rolling.TimeBasedRollingPolicy) self).fileNamePatternWithoutCompSuffix;
                    ((api.java.lang.StringBuilder) o0).append$2(o1);
                    o1 = " for the active file";
                    ((api.java.lang.StringBuilder) o0).append(o1);
                    o0 = ((api.java.lang.StringBuilder) o0).$toString();
                    ((api.ch.qos.logback.core.spi.ContextAwareBase) self).addInfo(o0);
                    o0 = ((api.ch.qos.logback.core.rolling.RollingPolicyBase) self).compressionMode;
                    o1 = api.ch.qos.logback.core.rolling.helper.CompressionMode.ZIP;
                    if (o0 != o1) { block = 3; continue; }
                case 2:
                    o0 = ((api.ch.qos.logback.core.rolling.RollingPolicyBase) self).fileNamePatternStr;
                    o0 = ((api.ch.qos.logback.core.rolling.TimeBasedRollingPolicy) self).transformFileNamePattern2ZipEntry(o0);
                    o1 = api.ch.qos.logback.core.rolling.helper.FileNamePattern.$allocate();
                    o2 = ((api.ch.qos.logback.core.spi.ContextAwareBase) self).context;
                    ((api.ch.qos.logback.core.rolling.helper.FileNamePattern) o1).$init(o0, o2);
                    ((api.ch.qos.logback.core.rolling.RollingPolicyBase) self).zipEntryFileNamePattern = o1;
                case 3:
                    o0 = ((api.ch.qos.logback.core.rolling.TimeBasedRollingPolicy) self).timeBasedFileNamingAndTriggeringPolicy;
                    if (o0 != null) { block = 5; continue; }
                case 4:
                    o0 = api.ch.qos.logback.core.rolling.DefaultTimeBasedFileNamingAndTriggeringPolicy.$allocate();
                    ((api.ch.qos.logback.core.rolling.DefaultTimeBasedFileNamingAndTriggeringPolicy) o0).$init();
                    ((api.ch.qos.logback.core.rolling.TimeBasedRollingPolicy) self).timeBasedFileNamingAndTriggeringPolicy = o0;
                case 5:
                    o0 = ((api.ch.qos.logback.core.rolling.TimeBasedRollingPolicy) self).timeBasedFileNamingAndTriggeringPolicy;
                    o1 = ((api.ch.qos.logback.core.spi.ContextAwareBase) self).context;
                    ((api.ch.qos.logback.core.spi.ContextAware) o0).setContext(o1);
                    o0 = ((api.ch.qos.logback.core.rolling.TimeBasedRollingPolicy) self).timeBasedFileNamingAndTriggeringPolicy;
                    ((api.ch.qos.logback.core.rolling.TimeBasedFileNamingAndTriggeringPolicy) o0).setTimeBasedRollingPolicy(self);
                    o0 = ((api.ch.qos.logback.core.rolling.TimeBasedRollingPolicy) self).timeBasedFileNamingAndTriggeringPolicy;
                    ((api.ch.qos.logback.core.spi.LifeCycle) o0).start();
                    o0 = ((api.ch.qos.logback.core.rolling.TimeBasedRollingPolicy) self).timeBasedFileNamingAndTriggeringPolicy;
                    i0 = ((api.ch.qos.logback.core.spi.LifeCycle) o0).isStarted();
                    if (i0 != 0) { block = 7; continue; }
                case 6:
                    o0 = "Subcomponent did not start. TimeBasedRollingPolicy will not start.";
                    ((api.ch.qos.logback.core.spi.ContextAwareBase) self).addWarn(o0);
                    return;
                case 7:
                    i0 = ((api.ch.qos.logback.core.rolling.TimeBasedRollingPolicy) self).maxHistory;
                    if (i0 == 0) { block = 10; continue; }
                case 8:
                    o0 = ((api.ch.qos.logback.core.rolling.TimeBasedRollingPolicy) self).timeBasedFileNamingAndTriggeringPolicy;
                    o0 = ((api.ch.qos.logback.core.rolling.TimeBasedFileNamingAndTriggeringPolicy) o0).getArchiveRemover();
                    ((api.ch.qos.logback.core.rolling.TimeBasedRollingPolicy) self).archiveRemover = o0;
                    i1 = ((api.ch.qos.logback.core.rolling.TimeBasedRollingPolicy) self).maxHistory;
                    ((api.ch.qos.logback.core.rolling.helper.ArchiveRemover) o0).setMaxHistory(i1);
                    o0 = ((api.ch.qos.logback.core.rolling.TimeBasedRollingPolicy) self).archiveRemover;
                    o1 = ((api.ch.qos.logback.core.rolling.TimeBasedRollingPolicy) self).totalSizeCap;
                    l1 = ((api.ch.qos.logback.core.util.FileSize) o1).getSize();
                    ((api.ch.qos.logback.core.rolling.helper.ArchiveRemover) o0).setTotalSizeCap(l1);
                    i0 = ((api.ch.qos.logback.core.rolling.TimeBasedRollingPolicy) self).cleanHistoryOnStart;
                    if (i0 == 0) { block = 12; continue; }
                case 9:
                    o0 = "Cleaning on start up";
                    ((api.ch.qos.logback.core.spi.ContextAwareBase) self).addInfo(o0);
                    o0 = api.java.util.Date.$allocate();
                    o1 = ((api.ch.qos.logback.core.rolling.TimeBasedRollingPolicy) self).timeBasedFileNamingAndTriggeringPolicy;
                    l1 = ((api.ch.qos.logback.core.rolling.TimeBasedFileNamingAndTriggeringPolicy) o1).getCurrentTime();
                    ((api.java.util.Date) o0).$init(l1);
                    o1 = ((api.ch.qos.logback.core.rolling.TimeBasedRollingPolicy) self).archiveRemover;
                    o0 = ((api.ch.qos.logback.core.rolling.helper.ArchiveRemover) o1).cleanAsynchronously(o0);
                    ((api.ch.qos.logback.core.rolling.TimeBasedRollingPolicy) self).cleanUpFuture = o0;
                    block = 12; continue;
                case 10:
                    i0 = ((api.ch.qos.logback.core.rolling.TimeBasedRollingPolicy) self).isUnboundedTotalSizeCap();
                    if (i0 != 0) { block = 12; continue; }
                case 11:
                    o0 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o0).$init();
                    o1 = "\'maxHistory\' is not set, ignoring \'totalSizeCap\' option with value [";
                    ((api.java.lang.StringBuilder) o0).append(o1);
                    o1 = ((api.ch.qos.logback.core.rolling.TimeBasedRollingPolicy) self).totalSizeCap;
                    ((api.java.lang.StringBuilder) o0).append$2(o1);
                    o1 = "]";
                    ((api.java.lang.StringBuilder) o0).append(o1);
                    o0 = ((api.java.lang.StringBuilder) o0).$toString();
                    ((api.ch.qos.logback.core.spi.ContextAwareBase) self).addWarn(o0);
                case 12:
                    ((api.ch.qos.logback.core.rolling.RollingPolicyBase) self).$parent$start();
                    return;
                case 13:
                    o0 = "The FileNamePattern option must be set before using TimeBasedRollingPolicy. ";
                    ((api.ch.qos.logback.core.spi.ContextAwareBase) self).addWarn(o0);
                    o0 = "See also http://logback.qos.ch/codes.html#tbr_fnp_not_set";
                    ((api.ch.qos.logback.core.spi.ContextAwareBase) self).addWarn(o0);
                    o0 = api.java.lang.IllegalStateException.$allocate();
                    o1 = "The FileNamePattern option must be set before using TimeBasedRollingPolicy. See also http://logback.qos.ch/codes.html#tbr_fnp_not_set";
                    ((api.java.lang.IllegalStateException) o0).$init(o1);
                    throw (Throwable) o0;
            }
        }
    }

    /** stop()V */
    public static void stop(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.ch.qos.logback.core.rolling.RollingPolicyBase) self).isStarted();
                    if (i0 != 0) { block = 2; continue; }
                case 1:
                    return;
                case 2:
                    o0 = ((api.ch.qos.logback.core.rolling.TimeBasedRollingPolicy) self).compressionFuture;
                    o1 = "compression";
                    ((api.ch.qos.logback.core.rolling.TimeBasedRollingPolicy) self).waitForAsynchronousJobToStop(o0, o1);
                    o0 = ((api.ch.qos.logback.core.rolling.TimeBasedRollingPolicy) self).cleanUpFuture;
                    o1 = "clean-up";
                    ((api.ch.qos.logback.core.rolling.TimeBasedRollingPolicy) self).waitForAsynchronousJobToStop(o0, o1);
                    ((api.ch.qos.logback.core.rolling.RollingPolicyBase) self).$parent$stop();
                    return;
            }
        }
    }

    /** toString()Ljava/lang/String; */
    public static Object $toString(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        o0 = api.java.lang.StringBuilder.$allocate();
        ((api.java.lang.StringBuilder) o0).$init();
        o1 = "c.q.l.core.rolling.TimeBasedRollingPolicy@";
        ((api.java.lang.StringBuilder) o0).append(o1);
        i1 = ((api.java.lang.Object) self).$hashCode();
        ((api.java.lang.StringBuilder) o0).append(i1);
        o0 = ((api.java.lang.StringBuilder) o0).$toString();
        return o0;
    }
}
