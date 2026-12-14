package lowered.r3;

/** r3.a */
public final class a {
    /** Lr3/a$a; */
    public static Object e;
    /** LF2/n; */
    public static Object f;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        o0 = api.r3.a$a.$allocate();
        i1 = 0;
        o1 = null;
        ((api.r3.a$a) o0).$init(o1);
        api.r3.a.e = o0;
        o0 = api.F2.q.a;
        o1 = api.r3.a.class;
        o1 = api.kotlin.jvm.internal.G.b(o1);
        o0 = ((api.F2.q) o0).b(o1);
        api.r3.a.f = o0;
        return;
    }

    /** <init>(Landroid/content/Context;Ljava/lang/String;Lkotlin/jvm/functions/Function1;)V */
    public static void initialize(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null;
        o0 = "context";
        api.kotlin.jvm.internal.p.f(arg1, o0);
        o0 = "name";
        api.kotlin.jvm.internal.p.f(arg2, o0);
        o0 = "storageChangedBlock";
        api.kotlin.jvm.internal.p.f(arg3, o0);
        o0 = api.r3.a.e;
        arg1 = api.r3.a$a.a(o0, arg1, arg2);
        ((api.r3.e) self).$init$2(arg1, arg3);
        return;
    }

    /** v()LF2/n; */
    public static Object v() throws Throwable {
        Object o0 = null;
        o0 = api.r3.a.f;
        return o0;
    }

    /** u()LF2/n; */
    public static Object u(Object self) throws Throwable {
        Object o0 = null;
        o0 = api.r3.a.f;
        return o0;
    }
}
