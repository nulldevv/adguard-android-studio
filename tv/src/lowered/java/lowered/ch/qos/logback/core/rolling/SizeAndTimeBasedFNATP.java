package lowered.ch.qos.logback.core.rolling;

/** ch.qos.logback.core.rolling.SizeAndTimeBasedFNATP */
public final class SizeAndTimeBasedFNATP {
    public static String MISSING_DATE_TOKEN;
    public static String MISSING_INT_TOKEN;
    public int currentPeriodsCounter;
    /** Lch/qos/logback/core/util/InvocationGate; */
    public Object invocationGate;
    /** Lch/qos/logback/core/util/FileSize; */
    public Object maxFileSize;
    /** Lch/qos/logback/core/rolling/SizeAndTimeBasedFNATP$Usage; */
    public Object usage;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        return;
    }

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        Object o0 = null;
        o0 = api.ch.qos.logback.core.rolling.SizeAndTimeBasedFNATP$Usage.DIRECT;
        ((api.ch.qos.logback.core.rolling.SizeAndTimeBasedFNATP) self).$init(o0);
        return;
    }

    /** <init>(Lch/qos/logback/core/rolling/SizeAndTimeBasedFNATP$Usage;)V */
    public static void initialize$2(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        ((api.ch.qos.logback.core.rolling.TimeBasedFileNamingAndTriggeringPolicyBase) self).$init();
        i0 = 0;
        o0 = null;
        ((api.ch.qos.logback.core.rolling.SizeAndTimeBasedFNATP) self).currentPeriodsCounter = i0;
        o0 = api.ch.qos.logback.core.util.DefaultInvocationGate.$allocate();
        ((api.ch.qos.logback.core.util.DefaultInvocationGate) o0).$init();
        ((api.ch.qos.logback.core.rolling.SizeAndTimeBasedFNATP) self).invocationGate = o0;
        ((api.ch.qos.logback.core.rolling.SizeAndTimeBasedFNATP) self).usage = arg1;
        return;
    }

    /** validDateAndIntegerTokens()Z */
    public static int validDateAndIntegerTokens(Object self) throws Throwable {
        Object o0 = null, o1 = null, o3 = null;
        int i0 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.ch.qos.logback.core.rolling.TimeBasedFileNamingAndTriggeringPolicyBase) self).tbrp;
                    o0 = ((api.ch.qos.logback.core.rolling.RollingPolicyBase) o0).fileNamePattern;
                    o0 = ((api.ch.qos.logback.core.rolling.helper.FileNamePattern) o0).getIntegerTokenConverter();
                    o1 = "]";
                    i2 = 1;
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    o0 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o0).$init();
                    o3 = api.ch.qos.logback.core.rolling.SizeAndTimeBasedFNATP.MISSING_INT_TOKEN;
                    ((api.java.lang.StringBuilder) o0).append(o3);
                    o3 = ((api.ch.qos.logback.core.rolling.TimeBasedFileNamingAndTriggeringPolicyBase) self).tbrp;
                    o3 = ((api.ch.qos.logback.core.rolling.RollingPolicyBase) o3).fileNamePatternStr;
                    ((api.java.lang.StringBuilder) o0).append(o3);
                    ((api.java.lang.StringBuilder) o0).append(o1);
                    o0 = ((api.java.lang.StringBuilder) o0).$toString();
                    ((api.ch.qos.logback.core.spi.ContextAwareBase) self).addError(o0);
                    o0 = "See also http://logback.qos.ch/codes.html#sat_missing_integer_token";
                    ((api.ch.qos.logback.core.spi.ContextAwareBase) self).addError(o0);
                    i0 = i2;
                    block = 3; continue;
                case 2:
                    i0 = 0;
                    o0 = null;
                case 3:
                    o3 = ((api.ch.qos.logback.core.rolling.TimeBasedFileNamingAndTriggeringPolicyBase) self).tbrp;
                    o3 = ((api.ch.qos.logback.core.rolling.RollingPolicyBase) o3).fileNamePattern;
                    o3 = ((api.ch.qos.logback.core.rolling.helper.FileNamePattern) o3).getPrimaryDateTokenConverter();
                    if (o3 != null) { block = 5; continue; }
                case 4:
                    o0 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o0).$init();
                    o3 = api.ch.qos.logback.core.rolling.SizeAndTimeBasedFNATP.MISSING_DATE_TOKEN;
                    ((api.java.lang.StringBuilder) o0).append(o3);
                    o3 = ((api.ch.qos.logback.core.rolling.TimeBasedFileNamingAndTriggeringPolicyBase) self).tbrp;
                    o3 = ((api.ch.qos.logback.core.rolling.RollingPolicyBase) o3).fileNamePatternStr;
                    ((api.java.lang.StringBuilder) o0).append(o3);
                    ((api.java.lang.StringBuilder) o0).append(o1);
                    o0 = ((api.java.lang.StringBuilder) o0).$toString();
                    ((api.ch.qos.logback.core.spi.ContextAwareBase) self).addError(o0);
                    i0 = i2;
                case 5:
                    i0 = i0 ^ i2;
                    return i0;
            }
        }
    }

    /** computeCurrentPeriodsHighestCounterValue(Ljava/lang/String;)V */
    public static void computeCurrentPeriodsHighestCounterValue(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.java.io.File.$allocate();
                    o1 = ((api.ch.qos.logback.core.rolling.SizeAndTimeBasedFNATP) self).getCurrentPeriodsFileNameWithoutCompressionSuffix();
                    ((api.java.io.File) o0).$init(o1);
                    o0 = ((api.java.io.File) o0).getParentFile();
                    o0 = api.ch.qos.logback.core.rolling.helper.FileFilterUtil.filesInFolderMatchingStemRegex(o0, arg1);
                    if (o0 == null) { block = 7; continue; }
                case 1:
                    i1 = java.lang.reflect.Array.getLength(o0);
                    if (i1 != 0) { block = 3; continue; }
                case 2:
                    block = 7; continue;
                case 3:
                    iA1 = api.ch.qos.logback.core.rolling.helper.FileFilterUtil.findHighestCounter(o0, arg1);
                    ((api.ch.qos.logback.core.rolling.SizeAndTimeBasedFNATP) self).currentPeriodsCounter = iA1;
                    arg1 = ((api.ch.qos.logback.core.rolling.TimeBasedFileNamingAndTriggeringPolicyBase) self).tbrp;
                    arg1 = ((api.ch.qos.logback.core.rolling.RollingPolicyBase) arg1).getParentsRawFileProperty();
                    if (arg1 != null) { block = 5; continue; }
                case 4:
                    arg1 = ((api.ch.qos.logback.core.rolling.TimeBasedFileNamingAndTriggeringPolicyBase) self).tbrp;
                    arg1 = ((api.ch.qos.logback.core.rolling.RollingPolicyBase) arg1).compressionMode;
                    o0 = api.ch.qos.logback.core.rolling.helper.CompressionMode.NONE;
                    if (arg1 == o0) { block = 6; continue; }
                case 5:
                    iA1 = ((api.ch.qos.logback.core.rolling.SizeAndTimeBasedFNATP) self).currentPeriodsCounter;
                    iA1 = iA1 + 1;
                    ((api.ch.qos.logback.core.rolling.SizeAndTimeBasedFNATP) self).currentPeriodsCounter = iA1;
                case 6:
                    return;
                case 7:
                    iA1 = 0;
                    arg1 = null;
                    ((api.ch.qos.logback.core.rolling.SizeAndTimeBasedFNATP) self).currentPeriodsCounter = iA1;
                    return;
            }
        }
    }

    /** createArchiveRemover()Lch/qos/logback/core/rolling/helper/ArchiveRemover; */
    public static Object createArchiveRemover(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        o0 = api.ch.qos.logback.core.rolling.helper.SizeAndTimeBasedArchiveRemover.$allocate();
        o1 = ((api.ch.qos.logback.core.rolling.TimeBasedFileNamingAndTriggeringPolicyBase) self).tbrp;
        o1 = ((api.ch.qos.logback.core.rolling.RollingPolicyBase) o1).fileNamePattern;
        o2 = ((api.ch.qos.logback.core.rolling.TimeBasedFileNamingAndTriggeringPolicyBase) self).rc;
        o3 = api.ch.qos.logback.core.rolling.helper.DefaultFileProvider.$allocate();
        ((api.ch.qos.logback.core.rolling.helper.DefaultFileProvider) o3).$init();
        ((api.ch.qos.logback.core.rolling.helper.SizeAndTimeBasedArchiveRemover) o0).$init(o1, o2, o3);
        return o0;
    }

    /** getCurrentPeriodsFileNameWithoutCompressionSuffix()Ljava/lang/String; */
    public static Object getCurrentPeriodsFileNameWithoutCompressionSuffix(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i2 = 0;
        o0 = ((api.ch.qos.logback.core.rolling.TimeBasedFileNamingAndTriggeringPolicyBase) self).tbrp;
        o0 = ((api.ch.qos.logback.core.rolling.TimeBasedRollingPolicy) o0).fileNamePatternWithoutCompSuffix;
        o1 = ((api.ch.qos.logback.core.rolling.TimeBasedFileNamingAndTriggeringPolicyBase) self).dateInCurrentPeriod;
        i2 = ((api.ch.qos.logback.core.rolling.SizeAndTimeBasedFNATP) self).currentPeriodsCounter;
        o2 = api.java.lang.Integer.valueOf(i2);
        o1 = new api.java.lang.Object[] {(api.java.lang.Object) o1, (api.java.lang.Object) o2};
        o0 = ((api.ch.qos.logback.core.rolling.helper.FileNamePattern) o0).convertMultipleArguments(o1);
        return o0;
    }

    /** isTriggeringEvent(Ljava/io/File;Ljava/lang/Object;)Z */
    public static int isTriggeringEvent(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o3 = null, o4 = null;
        int i0 = 0, i2 = 0, i3 = 0, i4 = 0, iA1 = 0, iA2 = 0;
        long l0 = 0L, l2 = 0L, lA1 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    l0 = ((api.ch.qos.logback.core.rolling.TimeBasedFileNamingAndTriggeringPolicyBase) self).getCurrentTime();
                    l2 = ((api.ch.qos.logback.core.rolling.TimeBasedFileNamingAndTriggeringPolicyBase) self).nextCheck;
                    iA2 = Long.compare(l0, l2);
                    i2 = 1;
                    i3 = 0;
                    o3 = null;
                    if (iA2 < 0) { block = 2; continue; }
                case 1:
                    arg1 = ((api.ch.qos.logback.core.rolling.TimeBasedFileNamingAndTriggeringPolicyBase) self).dateInCurrentPeriod;
                    arg2 = ((api.ch.qos.logback.core.rolling.TimeBasedFileNamingAndTriggeringPolicyBase) self).tbrp;
                    arg2 = ((api.ch.qos.logback.core.rolling.TimeBasedRollingPolicy) arg2).fileNamePatternWithoutCompSuffix;
                    i4 = ((api.ch.qos.logback.core.rolling.SizeAndTimeBasedFNATP) self).currentPeriodsCounter;
                    o4 = api.java.lang.Integer.valueOf(i4);
                    arg1 = new api.java.lang.Object[] {(api.java.lang.Object) arg1, (api.java.lang.Object) o4};
                    arg1 = ((api.ch.qos.logback.core.rolling.helper.FileNamePattern) arg2).convertMultipleArguments(arg1);
                    ((api.ch.qos.logback.core.rolling.TimeBasedFileNamingAndTriggeringPolicyBase) self).elapsedPeriodsFileName = arg1;
                    ((api.ch.qos.logback.core.rolling.SizeAndTimeBasedFNATP) self).currentPeriodsCounter = i3;
                    ((api.ch.qos.logback.core.rolling.TimeBasedFileNamingAndTriggeringPolicyBase) self).setDateInCurrentPeriod(l0);
                    ((api.ch.qos.logback.core.rolling.TimeBasedFileNamingAndTriggeringPolicyBase) self).computeNextCheck();
                    return i2;
                case 2:
                    arg2 = ((api.ch.qos.logback.core.rolling.SizeAndTimeBasedFNATP) self).invocationGate;
                    iA2 = ((api.ch.qos.logback.core.util.InvocationGate) arg2).isTooSoon(l0);
                    if (iA2 == 0) { block = 4; continue; }
                case 3:
                    return i3;
                case 4:
                    if (arg1 != null) { block = 7; continue; }
                case 5:
                    arg1 = "activeFile == null";
                case 6:
                    ((api.ch.qos.logback.core.spi.ContextAwareBase) self).addWarn(arg1);
                    return i3;
                case 7:
                    arg2 = ((api.ch.qos.logback.core.rolling.SizeAndTimeBasedFNATP) self).maxFileSize;
                    if (arg2 != null) { block = 9; continue; }
                case 8:
                    arg1 = "maxFileSize = null";
                    block = 6; continue;
                case 9:
                    lA1 = ((api.java.io.File) arg1).length();
                    o0 = ((api.ch.qos.logback.core.rolling.SizeAndTimeBasedFNATP) self).maxFileSize;
                    l0 = ((api.ch.qos.logback.core.util.FileSize) o0).getSize();
                    iA1 = Long.compare(lA1, l0);
                    if (iA1 < 0) { block = 11; continue; }
                case 10:
                    arg1 = ((api.ch.qos.logback.core.rolling.TimeBasedFileNamingAndTriggeringPolicyBase) self).tbrp;
                    arg1 = ((api.ch.qos.logback.core.rolling.TimeBasedRollingPolicy) arg1).fileNamePatternWithoutCompSuffix;
                    arg2 = ((api.ch.qos.logback.core.rolling.TimeBasedFileNamingAndTriggeringPolicyBase) self).dateInCurrentPeriod;
                    i0 = ((api.ch.qos.logback.core.rolling.SizeAndTimeBasedFNATP) self).currentPeriodsCounter;
                    o0 = api.java.lang.Integer.valueOf(i0);
                    arg2 = new api.java.lang.Object[] {(api.java.lang.Object) arg2, (api.java.lang.Object) o0};
                    arg1 = ((api.ch.qos.logback.core.rolling.helper.FileNamePattern) arg1).convertMultipleArguments(arg2);
                    ((api.ch.qos.logback.core.rolling.TimeBasedFileNamingAndTriggeringPolicyBase) self).elapsedPeriodsFileName = arg1;
                    iA1 = ((api.ch.qos.logback.core.rolling.SizeAndTimeBasedFNATP) self).currentPeriodsCounter;
                    iA1 = iA1 + i2;
                    ((api.ch.qos.logback.core.rolling.SizeAndTimeBasedFNATP) self).currentPeriodsCounter = iA1;
                    return i2;
                case 11:
                    return i3;
            }
        }
    }

    /** setMaxFileSize(Lch/qos/logback/core/util/FileSize;)V */
    public static void setMaxFileSize(Object self, Object arg1) throws Throwable {
        ((api.ch.qos.logback.core.rolling.SizeAndTimeBasedFNATP) self).maxFileSize = arg1;
        return;
    }

    /** start()V */
    public static void start(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.ch.qos.logback.core.rolling.TimeBasedFileNamingAndTriggeringPolicyBase) self).$parent$start();
                    o0 = ((api.ch.qos.logback.core.rolling.SizeAndTimeBasedFNATP) self).usage;
                    o1 = api.ch.qos.logback.core.rolling.SizeAndTimeBasedFNATP$Usage.DIRECT;
                    if (o0 != o1) { block = 2; continue; }
                case 1:
                    o0 = "SizeAndTimeBasedFNATP is deprecated. Use SizeAndTimeBasedRollingPolicy instead";
                    ((api.ch.qos.logback.core.spi.ContextAwareBase) self).addWarn(o0);
                    o0 = "For more information see http://logback.qos.ch/manual/appenders.html#SizeAndTimeBasedRollingPolicy";
                    ((api.ch.qos.logback.core.spi.ContextAwareBase) self).addWarn(o0);
                case 2:
                    i0 = ((api.ch.qos.logback.core.rolling.TimeBasedFileNamingAndTriggeringPolicyBase) self).$parent$isErrorFree();
                    if (i0 != 0) { block = 4; continue; }
                case 3:
                    return;
                case 4:
                    o0 = ((api.ch.qos.logback.core.rolling.SizeAndTimeBasedFNATP) self).maxFileSize;
                    if (o0 != null) { block = 6; continue; }
                case 5:
                    o0 = "maxFileSize property is mandatory.";
                    ((api.ch.qos.logback.core.spi.ContextAwareBase) self).addError(o0);
                    ((api.ch.qos.logback.core.rolling.TimeBasedFileNamingAndTriggeringPolicyBase) self).withErrors();
                case 6:
                    i0 = ((api.ch.qos.logback.core.rolling.SizeAndTimeBasedFNATP) self).validDateAndIntegerTokens();
                    if (i0 != 0) { block = 8; continue; }
                case 7:
                    ((api.ch.qos.logback.core.rolling.TimeBasedFileNamingAndTriggeringPolicyBase) self).withErrors();
                    return;
                case 8:
                    o0 = ((api.ch.qos.logback.core.rolling.SizeAndTimeBasedFNATP) self).createArchiveRemover();
                    ((api.ch.qos.logback.core.rolling.TimeBasedFileNamingAndTriggeringPolicyBase) self).archiveRemover = o0;
                    o1 = ((api.ch.qos.logback.core.spi.ContextAwareBase) self).context;
                    ((api.ch.qos.logback.core.spi.ContextAware) o0).setContext(o1);
                    o0 = ((api.ch.qos.logback.core.rolling.TimeBasedFileNamingAndTriggeringPolicyBase) self).tbrp;
                    o0 = ((api.ch.qos.logback.core.rolling.RollingPolicyBase) o0).fileNamePattern;
                    o1 = ((api.ch.qos.logback.core.rolling.TimeBasedFileNamingAndTriggeringPolicyBase) self).dateInCurrentPeriod;
                    o0 = ((api.ch.qos.logback.core.rolling.helper.FileNamePattern) o0).toRegexForFixedDate(o1);
                    o0 = api.ch.qos.logback.core.rolling.helper.FileFilterUtil.afterLastSlash(o0);
                    ((api.ch.qos.logback.core.rolling.SizeAndTimeBasedFNATP) self).computeCurrentPeriodsHighestCounterValue(o0);
                    i0 = ((api.ch.qos.logback.core.rolling.TimeBasedFileNamingAndTriggeringPolicyBase) self).isErrorFree();
                    if (i0 == 0) { block = 10; continue; }
                case 9:
                    i0 = 1;
                    ((api.ch.qos.logback.core.rolling.TimeBasedFileNamingAndTriggeringPolicyBase) self).started = i0;
                case 10:
                    return;
            }
        }
    }
}
