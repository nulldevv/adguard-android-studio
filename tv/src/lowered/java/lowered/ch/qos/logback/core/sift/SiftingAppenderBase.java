package lowered.ch.qos.logback.core.sift;

/** ch.qos.logback.core.sift.SiftingAppenderBase */
public abstract class SiftingAppenderBase {
    /** Lch/qos/logback/core/sift/AppenderFactory; */
    public Object appenderFactory;
    /** Lch/qos/logback/core/sift/AppenderTracker; */
    public Object appenderTracker;
    /** Lch/qos/logback/core/sift/Discriminator; */
    public Object discriminator;
    public int maxAppenderCount;
    /** Lch/qos/logback/core/util/Duration; */
    public Object timeout;

    /** eventMarksEndOfLife(Ljava/lang/Object;)Z */
    public abstract boolean eventMarksEndOfLife(Object arg1);

    /** getTimestamp(Ljava/lang/Object;)J */
    public abstract long getTimestamp(Object arg1);

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        long l1 = 0L;
        ((api.ch.qos.logback.core.AppenderBase) self).$init();
        o0 = api.ch.qos.logback.core.util.Duration.$allocate();
        l1 = 1800000L;
        ((api.ch.qos.logback.core.util.Duration) o0).$init(l1);
        ((api.ch.qos.logback.core.sift.SiftingAppenderBase) self).timeout = o0;
        i0 = 0x7fffffff;
        ((api.ch.qos.logback.core.sift.SiftingAppenderBase) self).maxAppenderCount = i0;
        return;
    }

    /** append(Ljava/lang/Object;)V */
    public static void append(Object self, Object arg1) throws Throwable {
        Object o0 = null, o3 = null, o4 = null;
        int i0 = 0, i4 = 0;
        long l1 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.ch.qos.logback.core.AppenderBase) self).isStarted();
                    if (i0 != 0) { block = 2; continue; }
                case 1:
                    return;
                case 2:
                    o0 = ((api.ch.qos.logback.core.sift.SiftingAppenderBase) self).discriminator;
                    o0 = ((api.ch.qos.logback.core.sift.Discriminator) o0).getDiscriminatingValue(arg1);
                    l1 = ((api.ch.qos.logback.core.sift.SiftingAppenderBase) self).getTimestamp(arg1);
                    o3 = ((api.ch.qos.logback.core.sift.SiftingAppenderBase) self).appenderTracker;
                    o3 = ((api.ch.qos.logback.core.spi.AbstractComponentTracker) o3).getOrCreate(o0, l1);
                    o3 = bridge.Runtime.cast(o3, api.ch.qos.logback.core.Appender.class);
                    i4 = ((api.ch.qos.logback.core.sift.SiftingAppenderBase) self).eventMarksEndOfLife(arg1);
                    if (i4 == 0) { block = 4; continue; }
                case 3:
                    o4 = ((api.ch.qos.logback.core.sift.SiftingAppenderBase) self).appenderTracker;
                    ((api.ch.qos.logback.core.spi.AbstractComponentTracker) o4).endOfLife(o0);
                case 4:
                    o0 = ((api.ch.qos.logback.core.sift.SiftingAppenderBase) self).appenderTracker;
                    ((api.ch.qos.logback.core.spi.AbstractComponentTracker) o0).removeStaleComponents(l1);
                    ((api.ch.qos.logback.core.Appender) o3).doAppend(arg1);
                    return;
            }
        }
    }

    /** getAppenderTracker()Lch/qos/logback/core/sift/AppenderTracker; */
    public static Object getAppenderTracker(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.ch.qos.logback.core.sift.SiftingAppenderBase) self).appenderTracker;
        return o0;
    }

    /** getDiscriminator()Lch/qos/logback/core/sift/Discriminator; */
    public static Object getDiscriminator(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.ch.qos.logback.core.sift.SiftingAppenderBase) self).discriminator;
        return o0;
    }

    /** getDiscriminatorKey()Ljava/lang/String; */
    public static Object getDiscriminatorKey(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.ch.qos.logback.core.sift.SiftingAppenderBase) self).discriminator;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    o0 = ((api.ch.qos.logback.core.sift.Discriminator) o0).getKey();
                    return o0;
                case 2:
                    i0 = 0;
                    o0 = null;
                    return o0;
            }
        }
    }

    /** getMaxAppenderCount()I */
    public static int getMaxAppenderCount(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.ch.qos.logback.core.sift.SiftingAppenderBase) self).maxAppenderCount;
        return i0;
    }

    /** getTimeout()Lch/qos/logback/core/util/Duration; */
    public static Object getTimeout(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.ch.qos.logback.core.sift.SiftingAppenderBase) self).timeout;
        return o0;
    }

    /** setAppenderFactory(Lch/qos/logback/core/sift/AppenderFactory;)V */
    public static void setAppenderFactory(Object self, Object arg1) throws Throwable {
        ((api.ch.qos.logback.core.sift.SiftingAppenderBase) self).appenderFactory = arg1;
        return;
    }

    /** setDiscriminator(Lch/qos/logback/core/sift/Discriminator;)V */
    public static void setDiscriminator(Object self, Object arg1) throws Throwable {
        ((api.ch.qos.logback.core.sift.SiftingAppenderBase) self).discriminator = arg1;
        return;
    }

    /** setMaxAppenderCount(I)V */
    public static void setMaxAppenderCount(Object self, int arg1) throws Throwable {
        ((api.ch.qos.logback.core.sift.SiftingAppenderBase) self).maxAppenderCount = arg1;
        return;
    }

    /** setTimeout(Lch/qos/logback/core/util/Duration;)V */
    public static void setTimeout(Object self, Object arg1) throws Throwable {
        ((api.ch.qos.logback.core.sift.SiftingAppenderBase) self).timeout = arg1;
        return;
    }

    /** start()V */
    public static void start(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i0 = 0, i1 = 0;
        long l2 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.ch.qos.logback.core.sift.SiftingAppenderBase) self).discriminator;
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    o0 = "Missing discriminator. Aborting";
                    ((api.ch.qos.logback.core.spi.ContextAwareBase) self).addError(o0);
                    i0 = 1;
                    block = 3; continue;
                case 2:
                    i0 = 0;
                    o0 = null;
                case 3:
                    o1 = ((api.ch.qos.logback.core.sift.SiftingAppenderBase) self).discriminator;
                    i1 = ((api.ch.qos.logback.core.spi.LifeCycle) o1).isStarted();
                    if (i1 != 0) { block = 5; continue; }
                case 4:
                    o1 = "Discriminator has not started successfully. Aborting";
                    ((api.ch.qos.logback.core.spi.ContextAwareBase) self).addError(o1);
                    i0 = i0 + 1;
                case 5:
                    o1 = ((api.ch.qos.logback.core.sift.SiftingAppenderBase) self).appenderFactory;
                    if (o1 != null) { block = 7; continue; }
                case 6:
                    o1 = "AppenderFactory has not been set. Aborting";
                    ((api.ch.qos.logback.core.spi.ContextAwareBase) self).addError(o1);
                    i0 = i0 + 1;
                    block = 8; continue;
                case 7:
                    o2 = api.ch.qos.logback.core.sift.AppenderTracker.$allocate();
                    o3 = ((api.ch.qos.logback.core.spi.ContextAwareBase) self).context;
                    ((api.ch.qos.logback.core.sift.AppenderTracker) o2).$init(o3, o1);
                    ((api.ch.qos.logback.core.sift.SiftingAppenderBase) self).appenderTracker = o2;
                    i1 = ((api.ch.qos.logback.core.sift.SiftingAppenderBase) self).maxAppenderCount;
                    ((api.ch.qos.logback.core.spi.AbstractComponentTracker) o2).setMaxComponents(i1);
                    o1 = ((api.ch.qos.logback.core.sift.SiftingAppenderBase) self).appenderTracker;
                    o2 = ((api.ch.qos.logback.core.sift.SiftingAppenderBase) self).timeout;
                    l2 = ((api.ch.qos.logback.core.util.Duration) o2).getMilliseconds();
                    ((api.ch.qos.logback.core.spi.AbstractComponentTracker) o1).setTimeout(l2);
                case 8:
                    if (i0 != 0) { block = 10; continue; }
                case 9:
                    ((api.ch.qos.logback.core.AppenderBase) self).$parent$start();
                case 10:
                    return;
            }
        }
    }

    /** stop()V */
    public static void stop(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.ch.qos.logback.core.sift.SiftingAppenderBase) self).appenderTracker;
                    o0 = ((api.ch.qos.logback.core.spi.AbstractComponentTracker) o0).allComponents();
                    o0 = ((api.java.util.Collection) o0).iterator();
                case 1:
                    i1 = ((api.java.util.Iterator) o0).hasNext();
                    if (i1 == 0) { block = 3; continue; }
                case 2:
                    o1 = ((api.java.util.Iterator) o0).next();
                    o1 = bridge.Runtime.cast(o1, api.ch.qos.logback.core.Appender.class);
                    ((api.ch.qos.logback.core.spi.LifeCycle) o1).stop();
                    block = 1; continue;
                case 3:
                    return;
            }
        }
    }
}
