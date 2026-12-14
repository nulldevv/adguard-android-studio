package lowered.ch.qos.logback.core;

/** ch.qos.logback.core.LifeCycleManager */
public final class LifeCycleManager {
    /** Ljava/util/Set; */
    public Object components;

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        Object o0 = null;
        ((api.java.lang.Object) self).$init();
        o0 = api.java.util.HashSet.$allocate();
        ((api.java.util.HashSet) o0).$init();
        ((api.ch.qos.logback.core.LifeCycleManager) self).components = o0;
        return;
    }

    /** register(Lch/qos/logback/core/spi/LifeCycle;)V */
    public static void register(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = ((api.ch.qos.logback.core.LifeCycleManager) self).components;
        ((api.java.util.Set) o0).add(arg1);
        return;
    }

    /** reset()V */
    public static void reset(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.ch.qos.logback.core.LifeCycleManager) self).components;
                    o0 = ((api.java.util.Set) o0).iterator();
                case 1:
                    i1 = ((api.java.util.Iterator) o0).hasNext();
                    if (i1 == 0) { block = 4; continue; }
                case 2:
                    o1 = ((api.java.util.Iterator) o0).next();
                    o1 = bridge.Runtime.cast(o1, api.ch.qos.logback.core.spi.LifeCycle.class);
                    i2 = ((api.ch.qos.logback.core.spi.LifeCycle) o1).isStarted();
                    if (i2 == 0) { block = 1; continue; }
                case 3:
                    ((api.ch.qos.logback.core.spi.LifeCycle) o1).stop();
                    block = 1; continue;
                case 4:
                    o0 = ((api.ch.qos.logback.core.LifeCycleManager) self).components;
                    ((api.java.util.Set) o0).clear();
                    return;
            }
        }
    }
}
