package lowered.z3;

/** z3.a */
public final class a {
    public long e;

    /** <init>(Ljava/io/InputStream;)V */
    public static void initialize(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = "ins";
        api.kotlin.jvm.internal.p.g(arg1, o0);
        ((api.z3.d) self).$init(arg1);
        return;
    }

    /** f(I)V */
    public static void f(Object self, int arg1) throws Throwable {
        Object oA1 = null;
        int i0 = 0;
        long l0 = 0L, l2 = 0L;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    bridge.Runtime.lock(self);
                    i0 = -1;
                    if (arg1 == i0) { block = 4; continue; }
                case 1:
                    try {
                        l0 = ((api.z3.a) self).e;
                        l2 = (long) arg1;
                        l0 = l0 + l2;
                        ((api.z3.a) self).e = l0;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 2:
                    block = 4; continue;
                case 3:
                    oA1 = caughtError;
                    bridge.Runtime.unlock(self);
                    throw (Throwable) oA1;
                case 4:
                    bridge.Runtime.unlock(self);
                    return;
            }
        }
    }

    /** p()J */
    public static long p(Object self) throws Throwable {
        long l0 = 0L;
        l0 = ((api.z3.a) self).e;
        return l0;
    }

    /** skip(J)J */
    public static long skip(Object self, long arg1) throws Throwable {
        Object oA1 = null;
        long l0 = 0L;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    bridge.Runtime.lock(self);
                case 1:
                    try {
                        arg1 = ((api.z3.d) self).$parent$skip(arg1);
                        l0 = ((api.z3.a) self).e;
                        l0 = l0 + arg1;
                        ((api.z3.a) self).e = l0;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 2:
                    bridge.Runtime.unlock(self);
                    return arg1;
                case 3:
                    oA1 = caughtError;
                    bridge.Runtime.unlock(self);
                    throw (Throwable) oA1;
            }
        }
    }
}
