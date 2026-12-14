package lowered.m6;

/** m6.f */
public final class f {
    /** Lm6/f; */
    public static Object a;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null;
        o0 = api.m6.f.$allocate();
        ((api.m6.f) o0).$init();
        api.m6.f.a = o0;
        return;
    }

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        ((api.java.lang.Object) self).$init();
        return;
    }

    /** a()Lm6/e; */
    public static Object a() throws Throwable {
        Object o0 = null;
        int i1 = 0, i2 = 0, i3 = 0;
        o0 = api.m6.e.$allocate();
        i1 = 9;
        i2 = 24;
        i3 = 1;
        ((api.m6.e) o0).$init(i3, i1, i2);
        return o0;
    }
}
