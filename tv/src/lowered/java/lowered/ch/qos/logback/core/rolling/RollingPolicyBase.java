package lowered.ch.qos.logback.core.rolling;

/** ch.qos.logback.core.rolling.RollingPolicyBase */
public final class RollingPolicyBase {
    /** Lch/qos/logback/core/rolling/helper/CompressionMode; */
    public Object compressionMode;
    /** Lch/qos/logback/core/rolling/helper/FileNamePattern; */
    public Object fileNamePattern;
    public String fileNamePatternStr;
    /** Lch/qos/logback/core/FileAppender; */
    public Object parent;
    public boolean started;
    /** Lch/qos/logback/core/rolling/helper/FileNamePattern; */
    public Object zipEntryFileNamePattern;

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        Object o0 = null;
        ((api.ch.qos.logback.core.spi.ContextAwareBase) self).$init();
        o0 = api.ch.qos.logback.core.rolling.helper.CompressionMode.NONE;
        ((api.ch.qos.logback.core.rolling.RollingPolicyBase) self).compressionMode = o0;
        return;
    }

    /** determineCompressionMode()V */
    public static void determineCompressionMode(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.ch.qos.logback.core.rolling.RollingPolicyBase) self).fileNamePatternStr;
                    o1 = ".gz";
                    i0 = ((api.java.lang.String) o0).endsWith(o1);
                    if (i0 == 0) { block = 3; continue; }
                case 1:
                    o0 = "Will use gz compression";
                    ((api.ch.qos.logback.core.spi.ContextAwareBase) self).addInfo(o0);
                    o0 = api.ch.qos.logback.core.rolling.helper.CompressionMode.GZ;
                case 2:
                    ((api.ch.qos.logback.core.rolling.RollingPolicyBase) self).compressionMode = o0;
                    block = 6; continue;
                case 3:
                    o0 = ((api.ch.qos.logback.core.rolling.RollingPolicyBase) self).fileNamePatternStr;
                    o1 = ".zip";
                    i0 = ((api.java.lang.String) o0).endsWith(o1);
                    if (i0 == 0) { block = 5; continue; }
                case 4:
                    o0 = "Will use zip compression";
                    ((api.ch.qos.logback.core.spi.ContextAwareBase) self).addInfo(o0);
                    o0 = api.ch.qos.logback.core.rolling.helper.CompressionMode.ZIP;
                    block = 2; continue;
                case 5:
                    o0 = "No compression will be used";
                    ((api.ch.qos.logback.core.spi.ContextAwareBase) self).addInfo(o0);
                    o0 = api.ch.qos.logback.core.rolling.helper.CompressionMode.NONE;
                    block = 2; continue;
                case 6:
                    return;
            }
        }
    }

    /** getCompressionMode()Lch/qos/logback/core/rolling/helper/CompressionMode; */
    public static Object getCompressionMode(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.ch.qos.logback.core.rolling.RollingPolicyBase) self).compressionMode;
        return o0;
    }

    /** getFileNamePattern()Ljava/lang/String; */
    public static Object getFileNamePattern(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.ch.qos.logback.core.rolling.RollingPolicyBase) self).fileNamePatternStr;
        return o0;
    }

    /** getParentsRawFileProperty()Ljava/lang/String; */
    public static Object getParentsRawFileProperty(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.ch.qos.logback.core.rolling.RollingPolicyBase) self).parent;
        o0 = ((api.ch.qos.logback.core.FileAppender) o0).rawFileProperty();
        return o0;
    }

    /** isParentPrudent()Z */
    public static int isParentPrudent(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        o0 = ((api.ch.qos.logback.core.rolling.RollingPolicyBase) self).parent;
        i0 = ((api.ch.qos.logback.core.FileAppender) o0).isPrudent();
        return i0;
    }

    /** isStarted()Z */
    public static int isStarted(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.ch.qos.logback.core.rolling.RollingPolicyBase) self).started;
        return i0;
    }

    /** setFileNamePattern(Ljava/lang/String;)V */
    public static void setFileNamePattern(Object self, Object arg1) throws Throwable {
        ((api.ch.qos.logback.core.rolling.RollingPolicyBase) self).fileNamePatternStr = arg1;
        return;
    }

    /** setParent(Lch/qos/logback/core/FileAppender;)V */
    public static void setParent(Object self, Object arg1) throws Throwable {
        ((api.ch.qos.logback.core.rolling.RollingPolicyBase) self).parent = arg1;
        return;
    }

    /** start()V */
    public static void start(Object self) throws Throwable {
        int i0 = 0;
        i0 = 1;
        ((api.ch.qos.logback.core.rolling.RollingPolicyBase) self).started = i0;
        return;
    }

    /** stop()V */
    public static void stop(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        i0 = 0;
        o0 = null;
        ((api.ch.qos.logback.core.rolling.RollingPolicyBase) self).started = i0;
        return;
    }
}
