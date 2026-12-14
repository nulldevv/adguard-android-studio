package lowered.y1;

/** y1.b */
public final class b {
    /** Lcom/adguard/filter/NativeNetworkFilter; */
    public Object e;
    /** Ljava/lang/Object; */
    public Object i;
    public boolean j;

    /** <init>(Lcom/adguard/filter/NativeNetworkFilter;)V */
    public static void initialize(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = "nativeNetworkFilter";
        api.kotlin.jvm.internal.p.g(arg1, o0);
        ((api.java.lang.Object) self).$init();
        ((api.y1.b) self).e = arg1;
        arg1 = api.java.lang.Object.$allocate();
        ((api.java.lang.Object) arg1).$init();
        ((api.y1.b) self).i = arg1;
        return;
    }

    /** close()V */
    public static void close(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.y1.b) self).i;
                    bridge.Runtime.lock(o0);
                case 1:
                    try {
                        i1 = ((api.y1.b) self).j;
                        if (i1 != 0) { block = 4; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 2:
                    try {
                        i1 = 1;
                        ((api.y1.b) self).j = i1;
                        o1 = ((api.y1.b) self).e;
                        ((api.java.io.Closeable) o1).close();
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
                        o1 = api.e7.E.a;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 5:
                    bridge.Runtime.unlock(o0);
                    return;
                case 6:
                    bridge.Runtime.unlock(o0);
                    throw (Throwable) o1;
            }
        }
    }

    /** f(Ljava/lang/String;Ljava/lang/String;)Lcom/adguard/filter/NativeFilterRule; */
    public static Object f(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "ipAddress";
                    api.kotlin.jvm.internal.p.g(arg1, o0);
                    o0 = "packageName";
                    api.kotlin.jvm.internal.p.g(arg2, o0);
                    o0 = ((api.y1.b) self).i;
                    bridge.Runtime.lock(o0);
                case 1:
                    try {
                        i1 = ((api.y1.b) self).j;
                        i1 = i1 ^ 1;
                        if (i1 == 0) { block = 5; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 2:
                    try {
                        o1 = ((api.y1.b) self).e;
                        arg1 = ((api.com.adguard.filter.NativeNetworkFilter) o1).match(arg1, arg2);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 3:
                    bridge.Runtime.unlock(o0);
                    return arg1;
                case 4:
                    arg1 = caughtError;
                    block = 6; continue;
                case 5:
                    try {
                        arg1 = "Network filter is already closed";
                        arg2 = api.java.lang.IllegalStateException.$allocate();
                        arg1 = ((api.java.lang.Object) arg1).$toString();
                        ((api.java.lang.IllegalStateException) arg2).$init(arg1);
                        throw (Throwable) arg2;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 6:
                    bridge.Runtime.unlock(o0);
                    throw (Throwable) arg1;
            }
        }
    }
}
