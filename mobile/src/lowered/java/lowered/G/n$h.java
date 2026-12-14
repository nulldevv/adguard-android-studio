package lowered.G;

/** G.n$h */
public final class n$h {
    public int a;
    public long b;

    /** <init>(JI)V */
    public static void initialize(Object self, long arg1, int arg2) throws Throwable {
        ((api.java.lang.Object) self).$init();
        ((api.G.n$h) self).a = arg2;
        ((api.G.n$h) self).b = arg1;
        return;
    }

    /** a()J */
    public static long a(Object self) throws Throwable {
        Object o0 = null;
        int i2 = 0, i4 = 0;
        long l0 = 0L, l2 = 0L, l4 = 0L;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    bridge.Runtime.lock(self);
                case 1:
                    try {
                        l0 = ((api.G.n$h) self).b;
                        l2 = 1L;
                        l2 = l2 + l0;
                        ((api.G.n$h) self).b = l2;
                        i4 = ((api.G.n$h) self).a;
                        l4 = (long) i4;
                        i2 = Long.compare(l2, l4);
                        if (i2 <= 0) { block = 5; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 2:
                    try {
                        l2 = 0L;
                        ((api.G.n$h) self).b = l2;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 3:
                    block = 5; continue;
                case 4:
                    o0 = caughtError;
                    block = 6; continue;
                case 5:
                    bridge.Runtime.unlock(self);
                    return l0;
                case 6:
                    bridge.Runtime.unlock(self);
                    throw (Throwable) o0;
            }
        }
    }
}
