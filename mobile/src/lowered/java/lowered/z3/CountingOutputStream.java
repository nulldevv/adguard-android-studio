package lowered.z3;

/** CountingOutputStream.kt (z3.b) */
public final class CountingOutputStream {
    public long count;

    /** <init>(Ljava/io/OutputStream;)V */
    public static void initialize(Object self, Object out) throws Throwable {
        Object o0 = null;
        o0 = "out";
        api.kotlin.jvm.internal.Intrinsics.g(out, o0);
        ((api.z3.ProxyOutputStream) self).$init(out);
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
                        l0 = ((api.z3.CountingOutputStream) self).count;
                        l2 = (long) arg1;
                        l0 = l0 + l2;
                        ((api.z3.CountingOutputStream) self).count = l0;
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

    /** p()J */
    public static long getCount(Object self) throws Throwable {
        long l0 = 0L;
        l0 = ((api.z3.CountingOutputStream) self).count;
        return l0;
    }
}
