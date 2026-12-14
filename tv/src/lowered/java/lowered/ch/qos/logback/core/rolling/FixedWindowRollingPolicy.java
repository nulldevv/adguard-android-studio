package lowered.ch.qos.logback.core.rolling;

/** ch.qos.logback.core.rolling.FixedWindowRollingPolicy */
public final class FixedWindowRollingPolicy {
    public static final String FNP_NOT_SET = "The \"FileNamePattern\" property must be set before using FixedWindowRollingPolicy. ";
    public static int MAX_WINDOW_SIZE;
    public static final String PRUDENT_MODE_UNSUPPORTED = "See also http://logback.qos.ch/codes.html#tbr_fnp_prudent_unsupported";
    public static final String SEE_PARENT_FN_NOT_SET = "Please refer to http://logback.qos.ch/codes.html#fwrp_parentFileName_not_set";
    public static final String ZIP_ENTRY_DATE_PATTERN = "yyyy-MM-dd_HHmm";
    /** Lch/qos/logback/core/rolling/helper/Compressor; */
    public Object compressor;
    public int maxIndex;
    public int minIndex;
    /** Lch/qos/logback/core/rolling/helper/RenameUtil; */
    public Object util;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        return;
    }

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        ((api.ch.qos.logback.core.rolling.RollingPolicyBase) self).$init();
        o0 = api.ch.qos.logback.core.rolling.helper.RenameUtil.$allocate();
        ((api.ch.qos.logback.core.rolling.helper.RenameUtil) o0).$init();
        ((api.ch.qos.logback.core.rolling.FixedWindowRollingPolicy) self).util = o0;
        i0 = 1;
        ((api.ch.qos.logback.core.rolling.FixedWindowRollingPolicy) self).minIndex = i0;
        i0 = 7;
        ((api.ch.qos.logback.core.rolling.FixedWindowRollingPolicy) self).maxIndex = i0;
        return;
    }

    /** transformFileNamePatternFromInt2Date(Ljava/lang/String;)Ljava/lang/String; */
    public static Object transformFileNamePatternFromInt2Date(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        arg1 = api.ch.qos.logback.core.rolling.helper.FileFilterUtil.slashify(arg1);
        arg1 = api.ch.qos.logback.core.rolling.helper.FileFilterUtil.afterLastSlash(arg1);
        o0 = "%i";
        o1 = "%d{yyyy-MM-dd_HHmm}";
        arg1 = ((api.java.lang.String) arg1).replace(o0, o1);
        return arg1;
    }

    /** getActiveFileName()Ljava/lang/String; */
    public static Object getActiveFileName(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.ch.qos.logback.core.rolling.RollingPolicyBase) self).getParentsRawFileProperty();
        return o0;
    }

    /** getMaxIndex()I */
    public static int getMaxIndex(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.ch.qos.logback.core.rolling.FixedWindowRollingPolicy) self).maxIndex;
        return i0;
    }

    /** getMaxWindowSize()I */
    public static int getMaxWindowSize(Object self) throws Throwable {
        int i0 = 0;
        i0 = api.ch.qos.logback.core.rolling.FixedWindowRollingPolicy.MAX_WINDOW_SIZE;
        return i0;
    }

    /** getMinIndex()I */
    public static int getMinIndex(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.ch.qos.logback.core.rolling.FixedWindowRollingPolicy) self).minIndex;
        return i0;
    }

    /** rollover()V */
    public static void rollover(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i5 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.ch.qos.logback.core.rolling.FixedWindowRollingPolicy) self).maxIndex;
                    if (i0 < 0) { block = 17; continue; }
                case 1:
                    o0 = api.java.io.File.$allocate();
                    o1 = ((api.ch.qos.logback.core.rolling.RollingPolicyBase) self).fileNamePattern;
                    i2 = ((api.ch.qos.logback.core.rolling.FixedWindowRollingPolicy) self).maxIndex;
                    o1 = ((api.ch.qos.logback.core.rolling.helper.FileNamePattern) o1).convertInt(i2);
                    ((api.java.io.File) o0).$init(o1);
                    i1 = ((api.java.io.File) o0).exists();
                    if (i1 == 0) { block = 3; continue; }
                case 2:
                    ((api.java.io.File) o0).delete();
                case 3:
                    i0 = ((api.ch.qos.logback.core.rolling.FixedWindowRollingPolicy) self).maxIndex;
                    i1 = 1;
                    i0 = i0 - i1;
                case 4:
                    i2 = ((api.ch.qos.logback.core.rolling.FixedWindowRollingPolicy) self).minIndex;
                    if (i0 < i2) { block = 9; continue; }
                case 5:
                    o2 = ((api.ch.qos.logback.core.rolling.RollingPolicyBase) self).fileNamePattern;
                    o2 = ((api.ch.qos.logback.core.rolling.helper.FileNamePattern) o2).convertInt(i0);
                    o3 = api.java.io.File.$allocate();
                    ((api.java.io.File) o3).$init(o2);
                    i3 = ((api.java.io.File) o3).exists();
                    if (i3 == 0) { block = 7; continue; }
                case 6:
                    o3 = ((api.ch.qos.logback.core.rolling.FixedWindowRollingPolicy) self).util;
                    o4 = ((api.ch.qos.logback.core.rolling.RollingPolicyBase) self).fileNamePattern;
                    i5 = i0 + 1;
                    o4 = ((api.ch.qos.logback.core.rolling.helper.FileNamePattern) o4).convertInt(i5);
                    ((api.ch.qos.logback.core.rolling.helper.RenameUtil) o3).rename(o2, o4);
                    block = 8; continue;
                case 7:
                    o3 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o3).$init();
                    o4 = "Skipping roll-over for inexistent file ";
                    ((api.java.lang.StringBuilder) o3).append(o4);
                    ((api.java.lang.StringBuilder) o3).append(o2);
                    o2 = ((api.java.lang.StringBuilder) o3).$toString();
                    ((api.ch.qos.logback.core.spi.ContextAwareBase) self).addInfo(o2);
                case 8:
                    i0 = i0 + -1;
                    block = 4; continue;
                case 9:
                    o0 = api.ch.qos.logback.core.rolling.FixedWindowRollingPolicy$1.$SwitchMap$ch$qos$logback$core$rolling$helper$CompressionMode;
                    o2 = ((api.ch.qos.logback.core.rolling.RollingPolicyBase) self).compressionMode;
                    i2 = ((api.java.lang.Enum) o2).ordinal();
                    i0 = ((int[]) o0)[i2];
                    if (i0 == i1) { block = 16; continue; }
                case 10:
                    i1 = 2;
                    if (i0 == i1) { block = 15; continue; }
                case 11:
                    i1 = 3;
                    if (i0 == i1) { block = 13; continue; }
                case 12:
                    block = 17; continue;
                case 13:
                    o0 = ((api.ch.qos.logback.core.rolling.FixedWindowRollingPolicy) self).compressor;
                    o1 = ((api.ch.qos.logback.core.rolling.FixedWindowRollingPolicy) self).getActiveFileName();
                    o2 = ((api.ch.qos.logback.core.rolling.RollingPolicyBase) self).fileNamePattern;
                    i3 = ((api.ch.qos.logback.core.rolling.FixedWindowRollingPolicy) self).minIndex;
                    o2 = ((api.ch.qos.logback.core.rolling.helper.FileNamePattern) o2).convertInt(i3);
                    o3 = ((api.ch.qos.logback.core.rolling.RollingPolicyBase) self).zipEntryFileNamePattern;
                    o4 = api.java.util.Date.$allocate();
                    ((api.java.util.Date) o4).$init();
                    o3 = ((api.ch.qos.logback.core.rolling.helper.FileNamePattern) o3).convert(o4);
                case 14:
                    ((api.ch.qos.logback.core.rolling.helper.Compressor) o0).compress(o1, o2, o3);
                    block = 17; continue;
                case 15:
                    o0 = ((api.ch.qos.logback.core.rolling.FixedWindowRollingPolicy) self).compressor;
                    o1 = ((api.ch.qos.logback.core.rolling.FixedWindowRollingPolicy) self).getActiveFileName();
                    o2 = ((api.ch.qos.logback.core.rolling.RollingPolicyBase) self).fileNamePattern;
                    i3 = ((api.ch.qos.logback.core.rolling.FixedWindowRollingPolicy) self).minIndex;
                    o2 = ((api.ch.qos.logback.core.rolling.helper.FileNamePattern) o2).convertInt(i3);
                    i3 = 0;
                    o3 = null;
                    block = 14; continue;
                case 16:
                    o0 = ((api.ch.qos.logback.core.rolling.FixedWindowRollingPolicy) self).util;
                    o1 = ((api.ch.qos.logback.core.rolling.FixedWindowRollingPolicy) self).getActiveFileName();
                    o2 = ((api.ch.qos.logback.core.rolling.RollingPolicyBase) self).fileNamePattern;
                    i3 = ((api.ch.qos.logback.core.rolling.FixedWindowRollingPolicy) self).minIndex;
                    o2 = ((api.ch.qos.logback.core.rolling.helper.FileNamePattern) o2).convertInt(i3);
                    ((api.ch.qos.logback.core.rolling.helper.RenameUtil) o0).rename(o1, o2);
                case 17:
                    return;
            }
        }
    }

    /** setMaxIndex(I)V */
    public static void setMaxIndex(Object self, int arg1) throws Throwable {
        ((api.ch.qos.logback.core.rolling.FixedWindowRollingPolicy) self).maxIndex = arg1;
        return;
    }

    /** setMinIndex(I)V */
    public static void setMinIndex(Object self, int arg1) throws Throwable {
        ((api.ch.qos.logback.core.rolling.FixedWindowRollingPolicy) self).minIndex = arg1;
        return;
    }

    /** start()V */
    public static void start(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.ch.qos.logback.core.rolling.FixedWindowRollingPolicy) self).util;
                    o1 = ((api.ch.qos.logback.core.spi.ContextAwareBase) self).context;
                    ((api.ch.qos.logback.core.spi.ContextAwareBase) o0).setContext(o1);
                    o0 = ((api.ch.qos.logback.core.rolling.RollingPolicyBase) self).fileNamePatternStr;
                    if (o0 == null) { block = 14; continue; }
                case 1:
                    o0 = api.ch.qos.logback.core.rolling.helper.FileNamePattern.$allocate();
                    o1 = ((api.ch.qos.logback.core.rolling.RollingPolicyBase) self).fileNamePatternStr;
                    o2 = ((api.ch.qos.logback.core.spi.ContextAwareBase) self).context;
                    ((api.ch.qos.logback.core.rolling.helper.FileNamePattern) o0).$init(o1, o2);
                    ((api.ch.qos.logback.core.rolling.RollingPolicyBase) self).fileNamePattern = o0;
                    ((api.ch.qos.logback.core.rolling.RollingPolicyBase) self).determineCompressionMode();
                    i0 = ((api.ch.qos.logback.core.rolling.RollingPolicyBase) self).isParentPrudent();
                    if (i0 != 0) { block = 13; continue; }
                case 2:
                    o0 = ((api.ch.qos.logback.core.rolling.RollingPolicyBase) self).getParentsRawFileProperty();
                    if (o0 == null) { block = 12; continue; }
                case 3:
                    i0 = ((api.ch.qos.logback.core.rolling.FixedWindowRollingPolicy) self).maxIndex;
                    i1 = ((api.ch.qos.logback.core.rolling.FixedWindowRollingPolicy) self).minIndex;
                    if (i0 >= i1) { block = 5; continue; }
                case 4:
                    o0 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o0).$init();
                    o1 = "MaxIndex (";
                    ((api.java.lang.StringBuilder) o0).append(o1);
                    i1 = ((api.ch.qos.logback.core.rolling.FixedWindowRollingPolicy) self).maxIndex;
                    ((api.java.lang.StringBuilder) o0).append(i1);
                    o1 = ") cannot be smaller than MinIndex (";
                    ((api.java.lang.StringBuilder) o0).append(o1);
                    i1 = ((api.ch.qos.logback.core.rolling.FixedWindowRollingPolicy) self).minIndex;
                    ((api.java.lang.StringBuilder) o0).append(i1);
                    o1 = ").";
                    ((api.java.lang.StringBuilder) o0).append(o1);
                    o0 = ((api.java.lang.StringBuilder) o0).$toString();
                    ((api.ch.qos.logback.core.spi.ContextAwareBase) self).addWarn(o0);
                    o0 = "Setting maxIndex to equal minIndex.";
                    ((api.ch.qos.logback.core.spi.ContextAwareBase) self).addWarn(o0);
                    i0 = ((api.ch.qos.logback.core.rolling.FixedWindowRollingPolicy) self).minIndex;
                    ((api.ch.qos.logback.core.rolling.FixedWindowRollingPolicy) self).maxIndex = i0;
                case 5:
                    i0 = ((api.ch.qos.logback.core.rolling.FixedWindowRollingPolicy) self).getMaxWindowSize();
                    i1 = ((api.ch.qos.logback.core.rolling.FixedWindowRollingPolicy) self).maxIndex;
                    i2 = ((api.ch.qos.logback.core.rolling.FixedWindowRollingPolicy) self).minIndex;
                    i1 = i1 - i2;
                    if (i1 <= i0) { block = 7; continue; }
                case 6:
                    o1 = "Large window sizes are not allowed.";
                    ((api.ch.qos.logback.core.spi.ContextAwareBase) self).addWarn(o1);
                    i1 = ((api.ch.qos.logback.core.rolling.FixedWindowRollingPolicy) self).minIndex;
                    i1 = i1 + i0;
                    ((api.ch.qos.logback.core.rolling.FixedWindowRollingPolicy) self).maxIndex = i1;
                    o0 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o0).$init();
                    o1 = "MaxIndex reduced to ";
                    ((api.java.lang.StringBuilder) o0).append(o1);
                    i1 = ((api.ch.qos.logback.core.rolling.FixedWindowRollingPolicy) self).maxIndex;
                    ((api.java.lang.StringBuilder) o0).append(i1);
                    o0 = ((api.java.lang.StringBuilder) o0).$toString();
                    ((api.ch.qos.logback.core.spi.ContextAwareBase) self).addWarn(o0);
                case 7:
                    o0 = ((api.ch.qos.logback.core.rolling.RollingPolicyBase) self).fileNamePattern;
                    o0 = ((api.ch.qos.logback.core.rolling.helper.FileNamePattern) o0).getIntegerTokenConverter();
                    if (o0 == null) { block = 11; continue; }
                case 8:
                    o0 = ((api.ch.qos.logback.core.rolling.RollingPolicyBase) self).compressionMode;
                    o1 = api.ch.qos.logback.core.rolling.helper.CompressionMode.ZIP;
                    if (o0 != o1) { block = 10; continue; }
                case 9:
                    o0 = ((api.ch.qos.logback.core.rolling.RollingPolicyBase) self).fileNamePatternStr;
                    o0 = ((api.ch.qos.logback.core.rolling.FixedWindowRollingPolicy) self).transformFileNamePatternFromInt2Date(o0);
                    o1 = api.ch.qos.logback.core.rolling.helper.FileNamePattern.$allocate();
                    o2 = ((api.ch.qos.logback.core.spi.ContextAwareBase) self).context;
                    ((api.ch.qos.logback.core.rolling.helper.FileNamePattern) o1).$init(o0, o2);
                    ((api.ch.qos.logback.core.rolling.RollingPolicyBase) self).zipEntryFileNamePattern = o1;
                case 10:
                    o0 = api.ch.qos.logback.core.rolling.helper.Compressor.$allocate();
                    o1 = ((api.ch.qos.logback.core.rolling.RollingPolicyBase) self).compressionMode;
                    ((api.ch.qos.logback.core.rolling.helper.Compressor) o0).$init(o1);
                    ((api.ch.qos.logback.core.rolling.FixedWindowRollingPolicy) self).compressor = o0;
                    o1 = ((api.ch.qos.logback.core.spi.ContextAwareBase) self).context;
                    ((api.ch.qos.logback.core.spi.ContextAwareBase) o0).setContext(o1);
                    ((api.ch.qos.logback.core.rolling.RollingPolicyBase) self).$parent$start();
                    return;
                case 11:
                    o0 = api.java.lang.IllegalStateException.$allocate();
                    o1 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o1).$init();
                    o2 = "FileNamePattern [";
                    ((api.java.lang.StringBuilder) o1).append(o2);
                    o2 = ((api.ch.qos.logback.core.rolling.RollingPolicyBase) self).fileNamePattern;
                    o2 = ((api.ch.qos.logback.core.rolling.helper.FileNamePattern) o2).getPattern();
                    ((api.java.lang.StringBuilder) o1).append(o2);
                    o2 = "] does not contain a valid IntegerToken";
                    ((api.java.lang.StringBuilder) o1).append(o2);
                    o1 = ((api.java.lang.StringBuilder) o1).$toString();
                    ((api.java.lang.IllegalStateException) o0).$init(o1);
                    throw (Throwable) o0;
                case 12:
                    o0 = "The File name property must be set before using this rolling policy.";
                    ((api.ch.qos.logback.core.spi.ContextAwareBase) self).addError(o0);
                    o0 = "Please refer to http://logback.qos.ch/codes.html#fwrp_parentFileName_not_set";
                    ((api.ch.qos.logback.core.spi.ContextAwareBase) self).addError(o0);
                    o0 = api.java.lang.IllegalStateException.$allocate();
                    o1 = "The \"File\" option must be set.";
                    ((api.java.lang.IllegalStateException) o0).$init(o1);
                    throw (Throwable) o0;
                case 13:
                    o0 = "Prudent mode is not supported with FixedWindowRollingPolicy.";
                    ((api.ch.qos.logback.core.spi.ContextAwareBase) self).addError(o0);
                    o0 = "See also http://logback.qos.ch/codes.html#tbr_fnp_prudent_unsupported";
                    ((api.ch.qos.logback.core.spi.ContextAwareBase) self).addError(o0);
                    o0 = api.java.lang.IllegalStateException.$allocate();
                    o1 = "Prudent mode is not supported.";
                    ((api.java.lang.IllegalStateException) o0).$init(o1);
                    throw (Throwable) o0;
                case 14:
                    o0 = "The \"FileNamePattern\" property must be set before using FixedWindowRollingPolicy. ";
                    ((api.ch.qos.logback.core.spi.ContextAwareBase) self).addError(o0);
                    o0 = "See also http://logback.qos.ch/codes.html#tbr_fnp_not_set";
                    ((api.ch.qos.logback.core.spi.ContextAwareBase) self).addError(o0);
                    o0 = api.java.lang.IllegalStateException.$allocate();
                    o1 = "The \"FileNamePattern\" property must be set before using FixedWindowRollingPolicy. See also http://logback.qos.ch/codes.html#tbr_fnp_not_set";
                    ((api.java.lang.IllegalStateException) o0).$init(o1);
                    throw (Throwable) o0;
            }
        }
    }
}
