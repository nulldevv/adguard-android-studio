package lowered.ch.qos.logback.core.rolling;

/** ch.qos.logback.core.rolling.SizeAndTimeBasedRollingPolicy */
public final class SizeAndTimeBasedRollingPolicy {
    /** Lch/qos/logback/core/util/FileSize; */
    public Object maxFileSize;

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        ((api.ch.qos.logback.core.rolling.TimeBasedRollingPolicy) self).$init();
        return;
    }

    /** setMaxFileSize(Lch/qos/logback/core/util/FileSize;)V */
    public static void setMaxFileSize(Object self, Object arg1) throws Throwable {
        ((api.ch.qos.logback.core.rolling.SizeAndTimeBasedRollingPolicy) self).maxFileSize = arg1;
        return;
    }

    /** start()V */
    public static void start(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0;
        long l0 = 0L, l2 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.ch.qos.logback.core.rolling.SizeAndTimeBasedFNATP.$allocate();
                    o1 = api.ch.qos.logback.core.rolling.SizeAndTimeBasedFNATP$Usage.EMBEDDED;
                    ((api.ch.qos.logback.core.rolling.SizeAndTimeBasedFNATP) o0).$init(o1);
                    o1 = ((api.ch.qos.logback.core.rolling.SizeAndTimeBasedRollingPolicy) self).maxFileSize;
                    if (o1 != null) { block = 3; continue; }
                case 1:
                    o0 = "maxFileSize property is mandatory";
                case 2:
                    ((api.ch.qos.logback.core.spi.ContextAwareBase) self).addError(o0);
                    return;
                case 3:
                    o1 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o1).$init();
                    o2 = "Archive files will be limited to [";
                    ((api.java.lang.StringBuilder) o1).append(o2);
                    o2 = ((api.ch.qos.logback.core.rolling.SizeAndTimeBasedRollingPolicy) self).maxFileSize;
                    ((api.java.lang.StringBuilder) o1).append$2(o2);
                    o2 = "] each.";
                    ((api.java.lang.StringBuilder) o1).append(o2);
                    o1 = ((api.java.lang.StringBuilder) o1).$toString();
                    ((api.ch.qos.logback.core.spi.ContextAwareBase) self).addInfo(o1);
                    o1 = ((api.ch.qos.logback.core.rolling.SizeAndTimeBasedRollingPolicy) self).maxFileSize;
                    ((api.ch.qos.logback.core.rolling.SizeAndTimeBasedFNATP) o0).setMaxFileSize(o1);
                    ((api.ch.qos.logback.core.rolling.TimeBasedRollingPolicy) self).timeBasedFileNamingAndTriggeringPolicy = o0;
                    i0 = ((api.ch.qos.logback.core.rolling.TimeBasedRollingPolicy) self).isUnboundedTotalSizeCap();
                    if (i0 != 0) { block = 6; continue; }
                case 4:
                    o0 = ((api.ch.qos.logback.core.rolling.TimeBasedRollingPolicy) self).totalSizeCap;
                    l0 = ((api.ch.qos.logback.core.util.FileSize) o0).getSize();
                    o2 = ((api.ch.qos.logback.core.rolling.SizeAndTimeBasedRollingPolicy) self).maxFileSize;
                    l2 = ((api.ch.qos.logback.core.util.FileSize) o2).getSize();
                    i0 = Long.compare(l0, l2);
                    if (i0 >= 0) { block = 6; continue; }
                case 5:
                    o0 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o0).$init();
                    o1 = "totalSizeCap of [";
                    ((api.java.lang.StringBuilder) o0).append(o1);
                    o1 = ((api.ch.qos.logback.core.rolling.TimeBasedRollingPolicy) self).totalSizeCap;
                    ((api.java.lang.StringBuilder) o0).append$2(o1);
                    o1 = "] is smaller than maxFileSize [";
                    ((api.java.lang.StringBuilder) o0).append(o1);
                    o1 = ((api.ch.qos.logback.core.rolling.SizeAndTimeBasedRollingPolicy) self).maxFileSize;
                    ((api.java.lang.StringBuilder) o0).append$2(o1);
                    o1 = "] which is non-sensical";
                    ((api.java.lang.StringBuilder) o0).append(o1);
                    o0 = ((api.java.lang.StringBuilder) o0).$toString();
                    block = 2; continue;
                case 6:
                    ((api.ch.qos.logback.core.rolling.TimeBasedRollingPolicy) self).$parent$start();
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
        o1 = "c.q.l.core.rolling.SizeAndTimeBasedRollingPolicy@";
        ((api.java.lang.StringBuilder) o0).append(o1);
        i1 = ((api.java.lang.Object) self).$hashCode();
        ((api.java.lang.StringBuilder) o0).append(i1);
        o0 = ((api.java.lang.StringBuilder) o0).$toString();
        return o0;
    }
}
