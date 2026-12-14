package lowered.e;

/** e.a$a */
public final class a$a {
    /** Le/a$a; */
    public static Object e;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null;
        o0 = api.e.a$a.$allocate();
        ((api.e.a$a) o0).$init();
        api.e.a$a.e = o0;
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

    /** a()Lm3/m; */
    public static Object a(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = api.m3.m.$allocate();
        o1 = api.l3.f.a();
        ((api.m3.m) o0).$init(o1);
        return o0;
    }

    /** invoke()Ljava/lang/Object; */
    public static Object invoke(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.e.a$a) self).a();
        return o0;
    }
}
