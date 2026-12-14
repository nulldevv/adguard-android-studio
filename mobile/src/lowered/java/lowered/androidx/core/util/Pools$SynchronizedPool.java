package lowered.androidx.core.util;

/** androidx.core.util.Pools$SynchronizedPool */
public final class Pools$SynchronizedPool {
    /** Ljava/lang/Object; */
    public Object lock;

    /** <init>(I)V */
    public static void initialize(Object self, int arg1) throws Throwable {
        Object oA1 = null;
        ((api.androidx.core.util.Pools$SimplePool) self).$init(arg1);
        oA1 = api.java.lang.Object.$allocate();
        ((api.java.lang.Object) oA1).$init();
        ((api.androidx.core.util.Pools$SynchronizedPool) self).lock = oA1;
        return;
    }

    /** acquire()Ljava/lang/Object; */
    public static Object acquire(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.core.util.Pools$SynchronizedPool) self).lock;
                    bridge.Runtime.lock(o0);
                case 1:
                    try {
                        o1 = ((api.androidx.core.util.Pools$SimplePool) self).$parent$acquire();
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 2:
                    bridge.Runtime.unlock(o0);
                    return o1;
                case 3:
                    o1 = caughtError;
                    bridge.Runtime.unlock(o0);
                    throw (Throwable) o1;
            }
        }
    }

    /** release(Ljava/lang/Object;)Z */
    public static int release(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int iA1 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "instance";
                    api.kotlin.jvm.internal.p.g(arg1, o0);
                    o0 = ((api.androidx.core.util.Pools$SynchronizedPool) self).lock;
                    bridge.Runtime.lock(o0);
                case 1:
                    try {
                        iA1 = ((api.androidx.core.util.Pools$SimplePool) self).$parent$release(arg1);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 2:
                    bridge.Runtime.unlock(o0);
                    return iA1;
                case 3:
                    arg1 = caughtError;
                    bridge.Runtime.unlock(o0);
                    throw (Throwable) arg1;
            }
        }
    }
}
