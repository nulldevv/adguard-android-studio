package lowered.ch.qos.logback.core.rolling;

/** ch.qos.logback.core.rolling.TimeBasedFileNamingAndTriggeringPolicyBase */
public final class TimeBasedFileNamingAndTriggeringPolicyBase {
    public static String COLLIDING_DATE_FORMAT_URL;
    /** Lch/qos/logback/core/rolling/helper/ArchiveRemover; */
    public Object archiveRemover;
    public long artificialCurrentTime;
    /** Ljava/util/Date; */
    public Object dateInCurrentPeriod;
    public String elapsedPeriodsFileName;
    public boolean errorFree;
    public long nextCheck;
    /** Lch/qos/logback/core/rolling/helper/RollingCalendar; */
    public Object rc;
    public boolean started;
    /** Lch/qos/logback/core/rolling/TimeBasedRollingPolicy; */
    public Object tbrp;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        return;
    }

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        long l1 = 0L;
        ((api.ch.qos.logback.core.spi.ContextAwareBase) self).$init();
        i0 = 0;
        o0 = null;
        ((api.ch.qos.logback.core.rolling.TimeBasedFileNamingAndTriggeringPolicyBase) self).archiveRemover = o0;
        l1 = -1L;
        ((api.ch.qos.logback.core.rolling.TimeBasedFileNamingAndTriggeringPolicyBase) self).artificialCurrentTime = l1;
        ((api.ch.qos.logback.core.rolling.TimeBasedFileNamingAndTriggeringPolicyBase) self).dateInCurrentPeriod = o0;
        i0 = 0;
        o0 = null;
        ((api.ch.qos.logback.core.rolling.TimeBasedFileNamingAndTriggeringPolicyBase) self).started = i0;
        i0 = 1;
        ((api.ch.qos.logback.core.rolling.TimeBasedFileNamingAndTriggeringPolicyBase) self).errorFree = i0;
        return;
    }

    /** computeNextCheck()V */
    public static void computeNextCheck(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        long l0 = 0L;
        o0 = ((api.ch.qos.logback.core.rolling.TimeBasedFileNamingAndTriggeringPolicyBase) self).rc;
        o1 = ((api.ch.qos.logback.core.rolling.TimeBasedFileNamingAndTriggeringPolicyBase) self).dateInCurrentPeriod;
        o0 = ((api.ch.qos.logback.core.rolling.helper.RollingCalendar) o0).getNextTriggeringDate(o1);
        l0 = ((api.java.util.Date) o0).getTime();
        ((api.ch.qos.logback.core.rolling.TimeBasedFileNamingAndTriggeringPolicyBase) self).nextCheck = l0;
        return;
    }

    /** getArchiveRemover()Lch/qos/logback/core/rolling/helper/ArchiveRemover; */
    public static Object getArchiveRemover(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.ch.qos.logback.core.rolling.TimeBasedFileNamingAndTriggeringPolicyBase) self).archiveRemover;
        return o0;
    }

    /** getCurrentPeriodsFileNameWithoutCompressionSuffix()Ljava/lang/String; */
    public static Object getCurrentPeriodsFileNameWithoutCompressionSuffix(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = ((api.ch.qos.logback.core.rolling.TimeBasedFileNamingAndTriggeringPolicyBase) self).tbrp;
        o0 = ((api.ch.qos.logback.core.rolling.TimeBasedRollingPolicy) o0).fileNamePatternWithoutCompSuffix;
        o1 = ((api.ch.qos.logback.core.rolling.TimeBasedFileNamingAndTriggeringPolicyBase) self).dateInCurrentPeriod;
        o0 = ((api.ch.qos.logback.core.rolling.helper.FileNamePattern) o0).convert(o1);
        return o0;
    }

    /** getCurrentTime()J */
    public static long getCurrentTime(Object self) throws Throwable {
        int i2 = 0;
        long l0 = 0L, l2 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    l0 = ((api.ch.qos.logback.core.rolling.TimeBasedFileNamingAndTriggeringPolicyBase) self).artificialCurrentTime;
                    l2 = 0L;
                    i2 = Long.compare(l0, l2);
                    if (i2 < 0) { block = 2; continue; }
                case 1:
                    return l0;
                case 2:
                    l0 = api.java.lang.System.currentTimeMillis();
                    return l0;
            }
        }
    }

    /** getElapsedPeriodsFileName()Ljava/lang/String; */
    public static Object getElapsedPeriodsFileName(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.ch.qos.logback.core.rolling.TimeBasedFileNamingAndTriggeringPolicyBase) self).elapsedPeriodsFileName;
        return o0;
    }

    /** isErrorFree()Z */
    public static int isErrorFree(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.ch.qos.logback.core.rolling.TimeBasedFileNamingAndTriggeringPolicyBase) self).errorFree;
        return i0;
    }

    /** isStarted()Z */
    public static int isStarted(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.ch.qos.logback.core.rolling.TimeBasedFileNamingAndTriggeringPolicyBase) self).started;
        return i0;
    }

    /** setCurrentTime(J)V */
    public static void setCurrentTime(Object self, long arg1) throws Throwable {
        ((api.ch.qos.logback.core.rolling.TimeBasedFileNamingAndTriggeringPolicyBase) self).artificialCurrentTime = arg1;
        return;
    }

    /** setDateInCurrentPeriod(J)V */
    public static void setDateInCurrentPeriod(Object self, long arg1) throws Throwable {
        Object o0 = null;
        o0 = ((api.ch.qos.logback.core.rolling.TimeBasedFileNamingAndTriggeringPolicyBase) self).dateInCurrentPeriod;
        ((api.java.util.Date) o0).setTime(arg1);
        return;
    }

    /** setDateInCurrentPeriod(Ljava/util/Date;)V */
    public static void setDateInCurrentPeriod$2(Object self, Object arg1) throws Throwable {
        ((api.ch.qos.logback.core.rolling.TimeBasedFileNamingAndTriggeringPolicyBase) self).dateInCurrentPeriod = arg1;
        return;
    }

    /** setTimeBasedRollingPolicy(Lch/qos/logback/core/rolling/TimeBasedRollingPolicy;)V */
    public static void setTimeBasedRollingPolicy(Object self, Object arg1) throws Throwable {
        ((api.ch.qos.logback.core.rolling.TimeBasedFileNamingAndTriggeringPolicyBase) self).tbrp = arg1;
        return;
    }

    /** start()V */
    public static void start(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null;
        int i0 = 0, i1 = 0;
        long l1 = 0L, l2 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.ch.qos.logback.core.rolling.TimeBasedFileNamingAndTriggeringPolicyBase) self).tbrp;
                    o0 = ((api.ch.qos.logback.core.rolling.RollingPolicyBase) o0).fileNamePattern;
                    o0 = ((api.ch.qos.logback.core.rolling.helper.FileNamePattern) o0).getPrimaryDateTokenConverter();
                    if (o0 == null) { block = 12; continue; }
                case 1:
                    o1 = ((api.ch.qos.logback.core.rolling.helper.DateTokenConverter) o0).getTimeZone();
                    if (o1 == null) { block = 4; continue; }
                case 2:
                    o1 = api.ch.qos.logback.core.rolling.helper.RollingCalendar.$allocate();
                    o2 = ((api.ch.qos.logback.core.rolling.helper.DateTokenConverter) o0).getDatePattern();
                    o3 = ((api.ch.qos.logback.core.rolling.helper.DateTokenConverter) o0).getTimeZone();
                    o4 = api.java.util.Locale.US;
                    ((api.ch.qos.logback.core.rolling.helper.RollingCalendar) o1).$init(o2, o3, o4);
                case 3:
                    ((api.ch.qos.logback.core.rolling.TimeBasedFileNamingAndTriggeringPolicyBase) self).rc = o1;
                    block = 5; continue;
                case 4:
                    o1 = api.ch.qos.logback.core.rolling.helper.RollingCalendar.$allocate();
                    o2 = ((api.ch.qos.logback.core.rolling.helper.DateTokenConverter) o0).getDatePattern();
                    ((api.ch.qos.logback.core.rolling.helper.RollingCalendar) o1).$init(o2);
                    block = 3; continue;
                case 5:
                    o1 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o1).$init();
                    o2 = "The date pattern is \'";
                    ((api.java.lang.StringBuilder) o1).append(o2);
                    o0 = ((api.ch.qos.logback.core.rolling.helper.DateTokenConverter) o0).getDatePattern();
                    ((api.java.lang.StringBuilder) o1).append(o0);
                    o0 = "\' from file name pattern \'";
                    ((api.java.lang.StringBuilder) o1).append(o0);
                    o0 = ((api.ch.qos.logback.core.rolling.TimeBasedFileNamingAndTriggeringPolicyBase) self).tbrp;
                    o0 = ((api.ch.qos.logback.core.rolling.RollingPolicyBase) o0).fileNamePattern;
                    o0 = ((api.ch.qos.logback.core.rolling.helper.FileNamePattern) o0).getPattern();
                    ((api.java.lang.StringBuilder) o1).append(o0);
                    o0 = "\'.";
                    ((api.java.lang.StringBuilder) o1).append(o0);
                    o0 = ((api.java.lang.StringBuilder) o1).$toString();
                    ((api.ch.qos.logback.core.spi.ContextAwareBase) self).addInfo(o0);
                    o0 = ((api.ch.qos.logback.core.rolling.TimeBasedFileNamingAndTriggeringPolicyBase) self).rc;
                    ((api.ch.qos.logback.core.rolling.helper.RollingCalendar) o0).printPeriodicity(self);
                    o0 = ((api.ch.qos.logback.core.rolling.TimeBasedFileNamingAndTriggeringPolicyBase) self).rc;
                    i0 = ((api.ch.qos.logback.core.rolling.helper.RollingCalendar) o0).isCollisionFree();
                    if (i0 != 0) { block = 7; continue; }
                case 6:
                    o0 = "The date format in FileNamePattern will result in collisions in the names of archived log files.";
                    ((api.ch.qos.logback.core.spi.ContextAwareBase) self).addError(o0);
                    o0 = api.ch.qos.logback.core.rolling.TimeBasedFileNamingAndTriggeringPolicyBase.COLLIDING_DATE_FORMAT_URL;
                    ((api.ch.qos.logback.core.spi.ContextAwareBase) self).addError(o0);
                    ((api.ch.qos.logback.core.rolling.TimeBasedFileNamingAndTriggeringPolicyBase) self).withErrors();
                    return;
                case 7:
                    o0 = api.java.util.Date.$allocate();
                    l1 = ((api.ch.qos.logback.core.rolling.TimeBasedFileNamingAndTriggeringPolicyBase) self).getCurrentTime();
                    ((api.java.util.Date) o0).$init(l1);
                    ((api.ch.qos.logback.core.rolling.TimeBasedFileNamingAndTriggeringPolicyBase) self).setDateInCurrentPeriod(o0);
                    o0 = ((api.ch.qos.logback.core.rolling.TimeBasedFileNamingAndTriggeringPolicyBase) self).tbrp;
                    o0 = ((api.ch.qos.logback.core.rolling.RollingPolicyBase) o0).getParentsRawFileProperty();
                    if (o0 == null) { block = 11; continue; }
                case 8:
                    o0 = api.java.io.File.$allocate();
                    o1 = ((api.ch.qos.logback.core.rolling.TimeBasedFileNamingAndTriggeringPolicyBase) self).tbrp;
                    o1 = ((api.ch.qos.logback.core.rolling.RollingPolicyBase) o1).getParentsRawFileProperty();
                    ((api.java.io.File) o0).$init(o1);
                    i1 = ((api.java.io.File) o0).exists();
                    if (i1 == 0) { block = 11; continue; }
                case 9:
                    i1 = ((api.java.io.File) o0).canRead();
                    if (i1 == 0) { block = 11; continue; }
                case 10:
                    o1 = api.java.util.Date.$allocate();
                    l2 = ((api.java.io.File) o0).lastModified();
                    ((api.java.util.Date) o1).$init(l2);
                    ((api.ch.qos.logback.core.rolling.TimeBasedFileNamingAndTriggeringPolicyBase) self).setDateInCurrentPeriod(o1);
                case 11:
                    o0 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o0).$init();
                    o1 = "Setting initial period to ";
                    ((api.java.lang.StringBuilder) o0).append(o1);
                    o1 = ((api.ch.qos.logback.core.rolling.TimeBasedFileNamingAndTriggeringPolicyBase) self).dateInCurrentPeriod;
                    ((api.java.lang.StringBuilder) o0).append$2(o1);
                    o0 = ((api.java.lang.StringBuilder) o0).$toString();
                    ((api.ch.qos.logback.core.spi.ContextAwareBase) self).addInfo(o0);
                    ((api.ch.qos.logback.core.rolling.TimeBasedFileNamingAndTriggeringPolicyBase) self).computeNextCheck();
                    return;
                case 12:
                    o0 = api.java.lang.IllegalStateException.$allocate();
                    o1 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o1).$init();
                    o2 = "FileNamePattern [";
                    ((api.java.lang.StringBuilder) o1).append(o2);
                    o2 = ((api.ch.qos.logback.core.rolling.TimeBasedFileNamingAndTriggeringPolicyBase) self).tbrp;
                    o2 = ((api.ch.qos.logback.core.rolling.RollingPolicyBase) o2).fileNamePattern;
                    o2 = ((api.ch.qos.logback.core.rolling.helper.FileNamePattern) o2).getPattern();
                    ((api.java.lang.StringBuilder) o1).append(o2);
                    o2 = "] does not contain a valid DateToken";
                    ((api.java.lang.StringBuilder) o1).append(o2);
                    o1 = ((api.java.lang.StringBuilder) o1).$toString();
                    ((api.java.lang.IllegalStateException) o0).$init(o1);
                    throw (Throwable) o0;
            }
        }
    }

    /** stop()V */
    public static void stop(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        i0 = 0;
        o0 = null;
        ((api.ch.qos.logback.core.rolling.TimeBasedFileNamingAndTriggeringPolicyBase) self).started = i0;
        return;
    }

    /** withErrors()V */
    public static void withErrors(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        i0 = 0;
        o0 = null;
        ((api.ch.qos.logback.core.rolling.TimeBasedFileNamingAndTriggeringPolicyBase) self).errorFree = i0;
        return;
    }
}
