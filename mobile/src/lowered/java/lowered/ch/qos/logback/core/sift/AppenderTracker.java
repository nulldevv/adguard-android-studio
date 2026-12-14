package lowered.ch.qos.logback.core.sift;

/** ch.qos.logback.core.sift.AppenderTracker */
public final class AppenderTracker {
    /** Lch/qos/logback/core/sift/AppenderFactory; */
    public Object appenderFactory;
    /** Lch/qos/logback/core/Context; */
    public Object context;
    /** Lch/qos/logback/core/spi/ContextAwareImpl; */
    public Object contextAware;
    public int nopaWarningCount;

    /** <init>(Lch/qos/logback/core/Context;Lch/qos/logback/core/sift/AppenderFactory;)V */
    public static void initialize(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        ((api.ch.qos.logback.core.spi.AbstractComponentTracker) self).$init();
        i0 = 0;
        o0 = null;
        ((api.ch.qos.logback.core.sift.AppenderTracker) self).nopaWarningCount = i0;
        ((api.ch.qos.logback.core.sift.AppenderTracker) self).context = arg1;
        ((api.ch.qos.logback.core.sift.AppenderTracker) self).appenderFactory = arg2;
        arg2 = api.ch.qos.logback.core.spi.ContextAwareImpl.$allocate();
        ((api.ch.qos.logback.core.spi.ContextAwareImpl) arg2).$init(arg1, self);
        ((api.ch.qos.logback.core.sift.AppenderTracker) self).contextAware = arg2;
        return;
    }

    /** buildNOPAppender(Ljava/lang/String;)Lch/qos/logback/core/helpers/NOPAppender; */
    public static Object buildNOPAppender(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.ch.qos.logback.core.sift.AppenderTracker) self).nopaWarningCount;
                    i1 = 4;
                    if (i0 >= i1) { block = 2; continue; }
                case 1:
                    i0 = i0 + 1;
                    ((api.ch.qos.logback.core.sift.AppenderTracker) self).nopaWarningCount = i0;
                    o0 = ((api.ch.qos.logback.core.sift.AppenderTracker) self).contextAware;
                    o1 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o1).$init();
                    o2 = "Building NOPAppender for discriminating value [";
                    ((api.java.lang.StringBuilder) o1).append(o2);
                    ((api.java.lang.StringBuilder) o1).append(arg1);
                    arg1 = "]";
                    ((api.java.lang.StringBuilder) o1).append(arg1);
                    arg1 = ((api.java.lang.StringBuilder) o1).$toString();
                    ((api.ch.qos.logback.core.spi.ContextAwareImpl) o0).addError(arg1);
                case 2:
                    arg1 = api.ch.qos.logback.core.helpers.NOPAppender.$allocate();
                    ((api.ch.qos.logback.core.helpers.NOPAppender) arg1).$init();
                    o0 = ((api.ch.qos.logback.core.sift.AppenderTracker) self).context;
                    ((api.ch.qos.logback.core.spi.ContextAwareBase) arg1).setContext(o0);
                    ((api.ch.qos.logback.core.AppenderBase) arg1).start();
                    return arg1;
            }
        }
    }

    /** buildComponent(Ljava/lang/String;)Lch/qos/logback/core/Appender; */
    public static Object buildComponent(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    try {
                        o0 = ((api.ch.qos.logback.core.sift.AppenderTracker) self).appenderFactory;
                        o1 = ((api.ch.qos.logback.core.sift.AppenderTracker) self).context;
                        o0 = ((api.ch.qos.logback.core.sift.AppenderFactory) o0).buildAppender(o1, arg1);
                    } catch (caught.api.ch.qos.logback.core.joran.spi.JoranException error) {
                        caughtError = error;
                        block = 2; continue;
                    }
                case 1:
                    block = 3; continue;
                case 2:
                    o0 = ((api.ch.qos.logback.core.sift.AppenderTracker) self).contextAware;
                    o1 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o1).$init();
                    o2 = "Error while building appender with discriminating value [";
                    ((api.java.lang.StringBuilder) o1).append(o2);
                    ((api.java.lang.StringBuilder) o1).append(arg1);
                    o2 = "]";
                    ((api.java.lang.StringBuilder) o1).append(o2);
                    o1 = ((api.java.lang.StringBuilder) o1).$toString();
                    ((api.ch.qos.logback.core.spi.ContextAwareImpl) o0).addError(o1);
                    i0 = 0;
                    o0 = null;
                case 3:
                    if (o0 != null) { block = 5; continue; }
                case 4:
                    o0 = ((api.ch.qos.logback.core.sift.AppenderTracker) self).buildNOPAppender(arg1);
                case 5:
                    return o0;
            }
        }
    }

    /** buildComponent(Ljava/lang/String;)Ljava/lang/Object; */
    public static Object buildComponent$2(Object self, Object arg1) throws Throwable {
        arg1 = ((api.ch.qos.logback.core.sift.AppenderTracker) self).buildComponent(arg1);
        return arg1;
    }

    /** isComponentStale(Lch/qos/logback/core/Appender;)Z */
    public static int isComponentStale(Object self, Object arg1) throws Throwable {
        int iA1 = 0;
        iA1 = ((api.ch.qos.logback.core.spi.LifeCycle) arg1).isStarted();
        iA1 = iA1 ^ 1;
        return iA1;
    }

    /** isComponentStale(Ljava/lang/Object;)Z */
    public static int isComponentStale$2(Object self, Object arg1) throws Throwable {
        int iA1 = 0;
        arg1 = bridge.Runtime.cast(arg1, api.ch.qos.logback.core.Appender.class);
        iA1 = ((api.ch.qos.logback.core.sift.AppenderTracker) self).isComponentStale(arg1);
        return iA1;
    }

    /** processPriorToRemoval(Lch/qos/logback/core/Appender;)V */
    public static void processPriorToRemoval(Object self, Object arg1) throws Throwable {
        ((api.ch.qos.logback.core.spi.LifeCycle) arg1).stop();
        return;
    }

    /** processPriorToRemoval(Ljava/lang/Object;)V */
    public static void processPriorToRemoval$2(Object self, Object arg1) throws Throwable {
        arg1 = bridge.Runtime.cast(arg1, api.ch.qos.logback.core.Appender.class);
        ((api.ch.qos.logback.core.sift.AppenderTracker) self).processPriorToRemoval(arg1);
        return;
    }
}
