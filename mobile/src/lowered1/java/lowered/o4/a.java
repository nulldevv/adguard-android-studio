package lowered.o4;

/** o4.a */
public final class a {
    /** Lo4/a$a; */
    public static Object e;
    /** LC3/n; */
    public static Object f;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        o0 = api.o4.a$a.$allocate();
        i1 = 0;
        o1 = null;
        ((api.o4.a$a) o0).$init(o1);
        api.o4.a.e = o0;
        o0 = api.C3.q.a;
        o1 = api.o4.a.class;
        o1 = api.kotlin.jvm.internal.H.b(o1);
        o0 = ((api.C3.q) o0).b(o1);
        api.o4.a.f = o0;
        return;
    }

    /** <init>(Landroid/content/Context;Ljava/lang/String;Lkotlin/jvm/functions/Function1;)V */
    public static void initialize(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null;
        o0 = "context";
        api.kotlin.jvm.internal.p.g(arg1, o0);
        o0 = "name";
        api.kotlin.jvm.internal.p.g(arg2, o0);
        o0 = "storageChangedBlock";
        api.kotlin.jvm.internal.p.g(arg3, o0);
        o0 = api.o4.a.e;
        arg1 = api.o4.a$a.a(o0, arg1, arg2);
        ((api.o4.e) self).$init$2(arg1, arg3);
        return;
    }

    /** v()LC3/n; */
    public static Object v() throws Throwable {
        Object o0 = null;
        o0 = api.o4.a.f;
        return o0;
    }

    /** u()LC3/n; */
    public static Object u(Object self) throws Throwable {
        Object o0 = null;
        o0 = api.o4.a.f;
        return o0;
    }
}
