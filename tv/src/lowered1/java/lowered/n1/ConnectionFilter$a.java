package lowered.n1;

/** ConnectionFilter.kt (n1.b$a) */
public final class ConnectionFilter$a {
    /** LB6/a; */
    public Object a;
    public boolean consumed;

    /** <init>(LB6/a;)V */
    public static void initialize(Object self, Object clone) throws Throwable {
        Object o0 = null;
        o0 = "clone";
        api.kotlin.jvm.internal.Intrinsics.f(clone, o0);
        ((api.java.lang.Object) self).$init();
        ((api.n1.ConnectionFilter$a) self).a = clone;
        return;
    }

    /** a()Ln1/b; */
    public static Object a(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    bridge.Runtime.lock(self);
                case 1:
                    try {
                        i0 = ((api.n1.ConnectionFilter$a) self).consumed;
                        i1 = 1;
                        i0 = i0 ^ i1;
                        if (i0 == 0) { block = 5; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 2:
                    try {
                        ((api.n1.ConnectionFilter$a) self).consumed = i1;
                        o0 = api.n1.ConnectionFilter.$allocate();
                        o1 = ((api.n1.ConnectionFilter$a) self).a;
                        o1 = ((api.B6.Functions$a) o1).invoke();
                        o1 = bridge.Runtime.cast(o1, api.com.adguard.filter.NativeNetworkFilter.class);
                        ((api.n1.ConnectionFilter) o0).$init(o1);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 3:
                    bridge.Runtime.unlock(self);
                    return o0;
                case 4:
                    o0 = caughtError;
                    block = 6; continue;
                case 5:
                    try {
                        o0 = "VPN filter factory has already been consumed";
                        o1 = api.java.lang.IllegalStateException.$allocate();
                        o0 = ((api.java.lang.Object) o0).$toString();
                        ((api.java.lang.IllegalStateException) o1).$init(o0);
                        throw (Throwable) o1;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 6:
                    bridge.Runtime.unlock(self);
                    throw (Throwable) o0;
            }
        }
    }
}
