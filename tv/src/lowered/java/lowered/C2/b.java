package lowered.C2;

/** C2.b */
public final class b {
    public long e;

    /** <init>(Ljava/io/OutputStream;)V */
    public static void initialize(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = "out";
        api.kotlin.jvm.internal.p.f(arg1, o0);
        ((api.C2.e) self).$init(arg1);
        return;
    }

    /** i(I)V */
    public static void i(Object self, int arg1) throws Throwable {
        Object oA1 = null;
        long l0 = 0L, l2 = 0L;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    bridge.Runtime.lock(self);
                case 1:
                    try {
                        l0 = ((api.C2.b) self).e;
                        l2 = (long) arg1;
                        l0 = l0 + l2;
                        ((api.C2.b) self).e = l0;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 2:
                    bridge.Runtime.unlock(self);
                    return;
                case 3:
                    oA1 = caughtError;
                    bridge.Runtime.unlock(self);
                    throw (Throwable) oA1;
            }
        }
    }

    /** o()J */
    public static long o(Object self) throws Throwable {
        long l0 = 0L;
        l0 = ((api.C2.b) self).e;
        return l0;
    }
}
