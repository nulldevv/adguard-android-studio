package lowered.h;

/** h.e$f */
public final class e$f {
    /** Lh/e$f; */
    public static Object e;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null;
        o0 = api.h.e$f.$allocate();
        ((api.h.e$f) o0).$init();
        api.h.e$f.e = o0;
        return;
    }

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        i0 = 0;
        o0 = null;
        ((api.kotlin.jvm.internal.r) self).$init(i0);
        return;
    }

    /** invoke()Le7/n; */
    public static Object invoke(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = api.h.e$c$b.a;
        o1 = api.java.lang.Boolean.TRUE;
        o0 = api.e7.t.a(o0, o1);
        return o0;
    }

    /** invoke()Ljava/lang/Object; */
    public static Object invoke$2(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.h.e$f) self).invoke();
        return o0;
    }
}
