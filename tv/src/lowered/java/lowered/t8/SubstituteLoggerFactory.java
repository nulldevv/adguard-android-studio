package lowered.t8;

/** SubstituteLoggerFactory.java (t8.k) */
public final class SubstituteLoggerFactory {
    public boolean e;
    /** Ljava/util/Map; */
    public Object i;
    /** Ljava/util/concurrent/LinkedBlockingQueue; */
    public Object j;

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        ((api.java.lang.Object) self).$init();
        i0 = 0;
        o0 = null;
        ((api.t8.SubstituteLoggerFactory) self).e = i0;
        o0 = api.java.util.HashMap.$allocate();
        ((api.java.util.HashMap) o0).$init();
        ((api.t8.SubstituteLoggerFactory) self).i = o0;
        o0 = api.java.util.concurrent.LinkedBlockingQueue.$allocate();
        ((api.java.util.concurrent.LinkedBlockingQueue) o0).$init();
        ((api.t8.SubstituteLoggerFactory) self).j = o0;
        return;
    }

    /** a()V */
    public static void a(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.t8.SubstituteLoggerFactory) self).i;
        ((api.java.util.Map) o0).clear();
        o0 = ((api.t8.SubstituteLoggerFactory) self).j;
        ((api.java.util.concurrent.LinkedBlockingQueue) o0).clear();
        return;
    }

    /** b()Ljava/util/concurrent/LinkedBlockingQueue; */
    public static Object b(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.t8.SubstituteLoggerFactory) self).j;
        return o0;
    }

    /** c()Ljava/util/List; */
    public static Object c(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = api.java.util.ArrayList.$allocate();
        o1 = ((api.t8.SubstituteLoggerFactory) self).i;
        o1 = ((api.java.util.Map) o1).values();
        ((api.java.util.ArrayList) o0).$init(o1);
        return o0;
    }

    /** d()V */
    public static void d(Object self) throws Throwable {
        int i0 = 0;
        i0 = 1;
        ((api.t8.SubstituteLoggerFactory) self).e = i0;
        return;
    }

    /** getLogger(Ljava/lang/String;)Lr8/c; */
    public static Object getLogger(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int i2 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    bridge.Runtime.lock(self);
                case 1:
                    try {
                        o0 = ((api.t8.SubstituteLoggerFactory) self).i;
                        o0 = ((api.java.util.Map) o0).get(arg1);
                        o0 = bridge.Runtime.cast(o0, api.t8.SubstituteLogger.class);
                        if (o0 != null) { block = 5; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 2:
                    try {
                        o0 = api.t8.SubstituteLogger.$allocate();
                        o1 = ((api.t8.SubstituteLoggerFactory) self).j;
                        i2 = ((api.t8.SubstituteLoggerFactory) self).e;
                        ((api.t8.SubstituteLogger) o0).$init(arg1, o1, i2);
                        o1 = ((api.t8.SubstituteLoggerFactory) self).i;
                        ((api.java.util.Map) o1).put(arg1, o0);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 3:
                    block = 5; continue;
                case 4:
                    arg1 = caughtError;
                    block = 6; continue;
                case 5:
                    bridge.Runtime.unlock(self);
                    return o0;
                case 6:
                    bridge.Runtime.unlock(self);
                    throw (Throwable) arg1;
            }
        }
    }
}
