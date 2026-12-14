package lowered.g;

/** g.a$a */
public final class a$a {
    /** Lg/a$a; */
    public static Object e;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null;
        o0 = api.g.a$a.$allocate();
        ((api.g.a$a) o0).$init();
        api.g.a$a.e = o0;
        return;
    }

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        int i0 = 0;
        i0 = 1;
        ((api.kotlin.jvm.internal.r) self).$init(i0);
        return;
    }

    /** a(Lh/d$d;)Ljava/lang/CharSequence; */
    public static Object a(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = "app";
        api.kotlin.jvm.internal.p.f(arg1, o0);
        arg1 = ((api.h.d$d) arg1).a();
        return arg1;
    }

    /** invoke(Ljava/lang/Object;)Ljava/lang/Object; */
    public static Object invoke(Object self, Object arg1) throws Throwable {
        arg1 = bridge.Runtime.cast(arg1, api.h.d$d.class);
        arg1 = ((api.g.a$a) self).a(arg1);
        return arg1;
    }
}
