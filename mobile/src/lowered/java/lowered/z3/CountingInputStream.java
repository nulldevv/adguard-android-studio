package lowered.z3;

/** CountingInputStream.kt (z3.a) */
public final class CountingInputStream {
    public long count;

    /** <init>(Ljava/io/InputStream;)V */
    public static void initialize(Object self, Object ins) throws Throwable {
        Object o0 = null;
        o0 = "ins";
        api.kotlin.jvm.internal.Intrinsics.g(ins, o0);
        ((api.z3.ProxyInputStream) self).$init(ins);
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
                        l0 = ((api.z3.CountingInputStream) self).count;
                        l2 = (long) arg1;
                        l0 = l0 + l2;
                        ((api.z3.CountingInputStream) self).count = l0;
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
    public static long getCount(Object self) throws Throwable {
        long l0 = 0L;
        l0 = ((api.z3.CountingInputStream) self).count;
        return l0;
    }

    /** skip(J)J */
    public static long skip(Object self, long length) throws Throwable {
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
                        length = ((api.z3.ProxyInputStream) self).skip(length);
                        l0 = ((api.z3.CountingInputStream) self).count;
                        l0 = l0 + length;
                        ((api.z3.CountingInputStream) self).count = l0;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 2:
                    bridge.Runtime.unlock(self);
                    return length;
                case 3:
                    oA1 = caughtError;
                    bridge.Runtime.unlock(self);
                    throw (Throwable) oA1;
            }
        }
    }
}
