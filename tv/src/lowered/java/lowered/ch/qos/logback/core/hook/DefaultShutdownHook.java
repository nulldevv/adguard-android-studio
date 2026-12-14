package lowered.ch.qos.logback.core.hook;

/** ch.qos.logback.core.hook.DefaultShutdownHook */
public final class DefaultShutdownHook {
    /** Lch/qos/logback/core/util/Duration; */
    public static Object DEFAULT_DELAY;
    /** Lch/qos/logback/core/util/Duration; */
    public Object delay;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null;
        long l0 = 0L;
        l0 = 0L;
        o0 = api.ch.qos.logback.core.util.Duration.buildByMilliseconds(Double.longBitsToDouble(l0));
        api.ch.qos.logback.core.hook.DefaultShutdownHook.DEFAULT_DELAY = o0;
        return;
    }

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        Object o0 = null;
        ((api.ch.qos.logback.core.hook.ShutdownHookBase) self).$init();
        o0 = api.ch.qos.logback.core.hook.DefaultShutdownHook.DEFAULT_DELAY;
        ((api.ch.qos.logback.core.hook.DefaultShutdownHook) self).delay = o0;
        return;
    }

    /** getDelay()Lch/qos/logback/core/util/Duration; */
    public static Object getDelay(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.ch.qos.logback.core.hook.DefaultShutdownHook) self).delay;
        return o0;
    }

    /** run()V */
    public static void run(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0;
        long l0 = 0L, l2 = 0L;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.ch.qos.logback.core.hook.DefaultShutdownHook) self).delay;
                    l0 = ((api.ch.qos.logback.core.util.Duration) o0).getMilliseconds();
                    l2 = 0L;
                    i0 = Long.compare(l0, l2);
                    if (i0 <= 0) { block = 3; continue; }
                case 1:
                    o0 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o0).$init();
                    o1 = "Sleeping for ";
                    ((api.java.lang.StringBuilder) o0).append(o1);
                    o1 = ((api.ch.qos.logback.core.hook.DefaultShutdownHook) self).delay;
                    ((api.java.lang.StringBuilder) o0).append$2(o1);
                    o0 = ((api.java.lang.StringBuilder) o0).$toString();
                    ((api.ch.qos.logback.core.spi.ContextAwareBase) self).addInfo(o0);
                case 2:
                    try {
                        o0 = ((api.ch.qos.logback.core.hook.DefaultShutdownHook) self).delay;
                        l0 = ((api.ch.qos.logback.core.util.Duration) o0).getMilliseconds();
                        api.java.lang.Thread.sleep(l0);
                    } catch (caught.api.java.lang.InterruptedException error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 3:
                    ((api.ch.qos.logback.core.hook.ShutdownHookBase) self).$parent$stop();
                    return;
            }
        }
    }

    /** setDelay(Lch/qos/logback/core/util/Duration;)V */
    public static void setDelay(Object self, Object arg1) throws Throwable {
        ((api.ch.qos.logback.core.hook.DefaultShutdownHook) self).delay = arg1;
        return;
    }
}
