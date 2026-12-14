package lowered.ch.qos.logback.core.rolling;

/** ch.qos.logback.core.rolling.DefaultTimeBasedFileNamingAndTriggeringPolicy */
public final class DefaultTimeBasedFileNamingAndTriggeringPolicy {

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        ((api.ch.qos.logback.core.rolling.TimeBasedFileNamingAndTriggeringPolicyBase) self).$init();
        return;
    }

    /** isTriggeringEvent(Ljava/io/File;Ljava/lang/Object;)Z */
    public static int isTriggeringEvent(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, iA1 = 0;
        long l0 = 0L, lA1 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    lA1 = ((api.ch.qos.logback.core.rolling.TimeBasedFileNamingAndTriggeringPolicyBase) self).getCurrentTime();
                    l0 = ((api.ch.qos.logback.core.rolling.TimeBasedFileNamingAndTriggeringPolicyBase) self).nextCheck;
                    i0 = Long.compare(lA1, l0);
                    if (i0 < 0) { block = 2; continue; }
                case 1:
                    o0 = ((api.ch.qos.logback.core.rolling.TimeBasedFileNamingAndTriggeringPolicyBase) self).dateInCurrentPeriod;
                    o1 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o1).$init();
                    o2 = "Elapsed period: ";
                    ((api.java.lang.StringBuilder) o1).append(o2);
                    ((api.java.lang.StringBuilder) o1).append$2(o0);
                    o1 = ((api.java.lang.StringBuilder) o1).$toString();
                    ((api.ch.qos.logback.core.spi.ContextAwareBase) self).addInfo(o1);
                    o1 = ((api.ch.qos.logback.core.rolling.TimeBasedFileNamingAndTriggeringPolicyBase) self).tbrp;
                    o1 = ((api.ch.qos.logback.core.rolling.TimeBasedRollingPolicy) o1).fileNamePatternWithoutCompSuffix;
                    o0 = ((api.ch.qos.logback.core.rolling.helper.FileNamePattern) o1).convert(o0);
                    ((api.ch.qos.logback.core.rolling.TimeBasedFileNamingAndTriggeringPolicyBase) self).elapsedPeriodsFileName = o0;
                    ((api.ch.qos.logback.core.rolling.TimeBasedFileNamingAndTriggeringPolicyBase) self).setDateInCurrentPeriod(lA1);
                    ((api.ch.qos.logback.core.rolling.TimeBasedFileNamingAndTriggeringPolicyBase) self).computeNextCheck();
                    iA1 = 1;
                    return iA1;
                case 2:
                    iA1 = 0;
                    arg1 = null;
                    return iA1;
            }
        }
    }

    /** start()V */
    public static void start(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.ch.qos.logback.core.rolling.TimeBasedFileNamingAndTriggeringPolicyBase) self).$parent$start();
                    i0 = ((api.ch.qos.logback.core.rolling.TimeBasedFileNamingAndTriggeringPolicyBase) self).$parent$isErrorFree();
                    if (i0 != 0) { block = 2; continue; }
                case 1:
                    return;
                case 2:
                    o0 = ((api.ch.qos.logback.core.rolling.TimeBasedFileNamingAndTriggeringPolicyBase) self).tbrp;
                    o0 = ((api.ch.qos.logback.core.rolling.RollingPolicyBase) o0).fileNamePattern;
                    i0 = ((api.ch.qos.logback.core.rolling.helper.FileNamePattern) o0).hasIntegerTokenCOnverter();
                    if (i0 == 0) { block = 4; continue; }
                case 3:
                    o0 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o0).$init();
                    o1 = "Filename pattern [";
                    ((api.java.lang.StringBuilder) o0).append(o1);
                    o1 = ((api.ch.qos.logback.core.rolling.TimeBasedFileNamingAndTriggeringPolicyBase) self).tbrp;
                    o1 = ((api.ch.qos.logback.core.rolling.RollingPolicyBase) o1).fileNamePattern;
                    ((api.java.lang.StringBuilder) o0).append$2(o1);
                    o1 = "] contains an integer token converter, i.e. %i, INCOMPATIBLE with this configuration. Remove it.";
                    ((api.java.lang.StringBuilder) o0).append(o1);
                    o0 = ((api.java.lang.StringBuilder) o0).$toString();
                    ((api.ch.qos.logback.core.spi.ContextAwareBase) self).addError(o0);
                    return;
                case 4:
                    o0 = api.ch.qos.logback.core.rolling.helper.TimeBasedArchiveRemover.$allocate();
                    o1 = ((api.ch.qos.logback.core.rolling.TimeBasedFileNamingAndTriggeringPolicyBase) self).tbrp;
                    o1 = ((api.ch.qos.logback.core.rolling.RollingPolicyBase) o1).fileNamePattern;
                    o2 = ((api.ch.qos.logback.core.rolling.TimeBasedFileNamingAndTriggeringPolicyBase) self).rc;
                    o3 = api.ch.qos.logback.core.rolling.helper.DefaultFileProvider.$allocate();
                    ((api.ch.qos.logback.core.rolling.helper.DefaultFileProvider) o3).$init();
                    ((api.ch.qos.logback.core.rolling.helper.TimeBasedArchiveRemover) o0).$init(o1, o2, o3);
                    ((api.ch.qos.logback.core.rolling.TimeBasedFileNamingAndTriggeringPolicyBase) self).archiveRemover = o0;
                    o1 = ((api.ch.qos.logback.core.spi.ContextAwareBase) self).context;
                    ((api.ch.qos.logback.core.spi.ContextAware) o0).setContext(o1);
                    i0 = 1;
                    ((api.ch.qos.logback.core.rolling.TimeBasedFileNamingAndTriggeringPolicyBase) self).started = i0;
                    return;
            }
        }
    }

    /** toString()Ljava/lang/String; */
    public static Object $toString(Object self) throws Throwable {
        Object o0 = null;
        o0 = "c.q.l.core.rolling.DefaultTimeBasedFileNamingAndTriggeringPolicy";
        return o0;
    }
}
