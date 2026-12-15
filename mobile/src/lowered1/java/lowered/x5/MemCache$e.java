package lowered.x5;

/** MemCache.kt (x5.n$e) */
public final class MemCache$e {
    /** Lx5/n$f; */
    public Object e;
    /** Lt7/a; */
    public Object i;

    /** <init>(Lx5/n$f;Lt7/a;)V */
    public static void initialize(Object self, Object arg1, Object arg2) throws Throwable {
        int iA1 = 0;
        ((api.x5.MemCache$e) self).e = arg1;
        ((api.x5.MemCache$e) self).i = arg2;
        iA1 = 0;
        arg1 = null;
        ((api.kotlin.jvm.internal.Lambda) self).$init(iA1);
        return;
    }

    /** a()LC5/b; */
    public static Object a(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i2 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.x5.MemCache$e) self).e;
                    o1 = ((api.x5.MemCache$e) self).i;
                    bridge.Runtime.lock(o0);
                case 1:
                    try {
                        i2 = ((api.x5.MemCache$f) o0).a();
                        if (i2 != 0) { block = 4; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 2:
                    try {
                        i2 = 1;
                        ((api.x5.MemCache$f) o0).c(i2);
                        o1 = ((api.t7.Functions$a) o1).invoke();
                        ((api.x5.MemCache$f) o0).d(o1);
                        block = 4; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 3:
                    try {
                        o1 = caughtError;
                        block = 6; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 4:
                    try {
                        o1 = api.C5.OptionalHolder.$allocate();
                        o2 = ((api.x5.MemCache$f) o0).b();
                        ((api.C5.OptionalHolder) o1).$init(o2);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 5:
                    bridge.Runtime.unlock(o0);
                    return o1;
                case 6:
                    bridge.Runtime.unlock(o0);
                    throw (Throwable) o1;
            }
        }
    }

    /** invoke()Ljava/lang/Object; */
    public static Object invoke(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.x5.MemCache$e) self).a();
        return o0;
    }
}
