package lowered.w7;

/** w7.k */
public final class k {
    /** Lw7/k$a; */
    public static Object b;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        o0 = api.w7.k$a.$allocate();
        i1 = 0;
        o1 = null;
        ((api.w7.k$a) o0).$init(o1);
        api.w7.k.b = o0;
        return;
    }

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        Object o0 = null;
        o0 = api.m6.E.a;
        ((api.w7.g) self).$init(o0);
        return;
    }

    /** b()Ljava/lang/Object; */
    public static Object b(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.w7.k) self).c();
        return o0;
    }

    /** c()Lm6/E; */
    public static Object c(Object self) throws Throwable {
        Object o0 = null;
        o0 = api.java.lang.UnsupportedOperationException.$allocate();
        ((api.java.lang.UnsupportedOperationException) o0).$init();
        throw (Throwable) o0;
    }
}
