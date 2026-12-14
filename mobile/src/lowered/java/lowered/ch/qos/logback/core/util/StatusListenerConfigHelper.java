package lowered.ch.qos.logback.core.util;

/** ch.qos.logback.core.util.StatusListenerConfigHelper */
public final class StatusListenerConfigHelper {

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        ((api.java.lang.Object) self).$init();
        return;
    }

    /** addOnConsoleListenerInstance(Lch/qos/logback/core/Context;Lch/qos/logback/core/status/OnConsoleStatusListener;)V */
    public static void addOnConsoleListenerInstance(Object arg1, Object arg2) throws Throwable {
        int iA0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.ch.qos.logback.core.spi.ContextAwareBase) arg2).setContext(arg1);
                    arg1 = ((api.ch.qos.logback.core.Context) arg1).getStatusManager();
                    iA0 = ((api.ch.qos.logback.core.status.StatusManager) arg1).add$2(arg2);
                    if (iA0 == 0) { block = 2; continue; }
                case 1:
                    ((api.ch.qos.logback.core.status.OnPrintStreamStatusListenerBase) arg2).start();
                case 2:
                    return;
            }
        }
    }

    /** addStatusListener(Lch/qos/logback/core/Context;Ljava/lang/String;)V */
    public static void addStatusListener(Object arg1, Object arg2) throws Throwable {
        arg2 = api.ch.qos.logback.core.util.StatusListenerConfigHelper.createListenerPerClassName(arg1, arg2);
        api.ch.qos.logback.core.util.StatusListenerConfigHelper.initAndAddListener(arg1, arg2);
        return;
    }

    /** createListenerPerClassName(Lch/qos/logback/core/Context;Ljava/lang/String;)Lch/qos/logback/core/status/StatusListener; */
    public static Object createListenerPerClassName(Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        int iA0 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    try {
                        o0 = api.ch.qos.logback.core.status.StatusListener.class;
                        arg1 = api.ch.qos.logback.core.util.OptionHelper.instantiateByClassName(arg2, o0, arg1);
                        arg1 = bridge.Runtime.cast(arg1, api.ch.qos.logback.core.status.StatusListener.class);
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 2; continue;
                    }
                case 1:
                    return arg1;
                case 2:
                    arg1 = caughtError;
                    ((api.java.lang.Throwable) arg1).printStackTrace();
                    iA0 = 0;
                    arg1 = null;
                    return arg1;
            }
        }
    }

    /** initAndAddListener(Lch/qos/logback/core/Context;Lch/qos/logback/core/status/StatusListener;)V */
    public static void initAndAddListener(Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        int i0 = 0, iA0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg2 == null) { block = 6; continue; }
                case 1:
                    i0 = (arg2 instanceof api.ch.qos.logback.core.spi.ContextAware ? 1 : 0);
                    if (i0 == 0) { block = 3; continue; }
                case 2:
                    o0 = arg2;
                    o0 = bridge.Runtime.cast(o0, api.ch.qos.logback.core.spi.ContextAware.class);
                    ((api.ch.qos.logback.core.spi.ContextAware) o0).setContext(arg1);
                case 3:
                    arg1 = ((api.ch.qos.logback.core.Context) arg1).getStatusManager();
                    iA0 = ((api.ch.qos.logback.core.status.StatusManager) arg1).add$2(arg2);
                    if (iA0 == 0) { block = 6; continue; }
                case 4:
                    iA0 = (arg2 instanceof api.ch.qos.logback.core.spi.LifeCycle ? 1 : 0);
                    if (iA0 == 0) { block = 6; continue; }
                case 5:
                    arg2 = bridge.Runtime.cast(arg2, api.ch.qos.logback.core.spi.LifeCycle.class);
                    ((api.ch.qos.logback.core.spi.LifeCycle) arg2).start();
                case 6:
                    return;
            }
        }
    }

    /** installIfAsked(Lch/qos/logback/core/Context;)V */
    public static void installIfAsked(Object arg1) throws Throwable {
        Object o0 = null;
        int i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "logback.statusListenerClass";
                    o0 = api.ch.qos.logback.core.util.OptionHelper.getSystemProperty(o0);
                    i1 = api.ch.qos.logback.core.util.OptionHelper.isEmpty(o0);
                    if (i1 != 0) { block = 2; continue; }
                case 1:
                    api.ch.qos.logback.core.util.StatusListenerConfigHelper.addStatusListener(arg1, o0);
                case 2:
                    return;
            }
        }
    }
}
