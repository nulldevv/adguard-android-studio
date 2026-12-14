package lowered.o8;

/** o8.k */
public final class k {
    /** Lo8/k$a; */
    public static Object b;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        o0 = api.o8.k$a.$allocate();
        i1 = 0;
        o1 = null;
        ((api.o8.k$a) o0).$init(o1);
        api.o8.k.b = o0;
        return;
    }

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        Object o0 = null;
        o0 = api.e7.E.a;
        ((api.o8.g) self).$init(o0);
        return;
    }

    /** b()Ljava/lang/Object; */
    public static Object b(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.o8.k) self).c();
        return o0;
    }

    /** c()Le7/E; */
    public static Object c(Object self) throws Throwable {
        Object o0 = null;
        o0 = api.java.lang.UnsupportedOperationException.$allocate();
        ((api.java.lang.UnsupportedOperationException) o0).$init();
        throw (Throwable) o0;
    }
}
