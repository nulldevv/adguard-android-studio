package lowered.k2;

/** k2.d */
public final class d {
    /** Lk2/d$a; */
    public static Object j;
    /** Lcom/adguard/flm/FlmAdapter; */
    public Object e;
    /** Lcom/adguard/flm/FlmAdapter; */
    public Object i;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        o0 = api.k2.d$a.$allocate();
        i1 = 0;
        o1 = null;
        ((api.k2.d$a) o0).$init(o1);
        api.k2.d.j = o0;
        return;
    }

    /** <init>(Lcom/adguard/flm/FlmAdapter;Lcom/adguard/flm/FlmAdapter;)V */
    public static void initialize(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        o0 = "standard";
        api.kotlin.jvm.internal.p.f(arg1, o0);
        o0 = "dns";
        api.kotlin.jvm.internal.p.f(arg2, o0);
        ((api.java.lang.Object) self).$init();
        ((api.k2.d) self).e = arg1;
        ((api.k2.d) self).i = arg2;
        return;
    }

    /** close()V */
    public static void close(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    try {
                        o0 = ((api.k2.d) self).e;
                        ((api.java.lang.AutoCloseable) o0).close();
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 2; continue;
                    }
                case 1:
                    o0 = ((api.k2.d) self).i;
                    ((api.java.lang.AutoCloseable) o0).close();
                    return;
                case 2:
                    o0 = caughtError;
                    o1 = ((api.k2.d) self).i;
                    ((api.java.lang.AutoCloseable) o1).close();
                    throw (Throwable) o0;
            }
        }
    }

    /** f()Lcom/adguard/flm/FlmAdapter; */
    public static Object f(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.k2.d) self).i;
        return o0;
    }

    /** i()Lcom/adguard/flm/FlmAdapter; */
    public static Object i(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.k2.d) self).e;
        return o0;
    }
}
