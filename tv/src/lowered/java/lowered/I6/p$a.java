package lowered.I6;

/** I6.p$a */
public final class p$a {

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        ((api.java.lang.Object) self).$init();
        return;
    }

    /** <init>(Lkotlin/jvm/internal/h;)V */
    public static void initialize$2(Object self, Object arg1) throws Throwable {
        ((api.I6.p$a) self).$init();
        return;
    }

    /** a(LI6/n;)LI6/p; */
    public static Object a(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = "type";
        api.kotlin.jvm.internal.p.f(arg1, o0);
        o0 = api.I6.p.$allocate();
        o1 = api.I6.q.IN;
        ((api.I6.p) o0).$init(o1, arg1);
        return o0;
    }

    /** b(LI6/n;)LI6/p; */
    public static Object b(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = "type";
        api.kotlin.jvm.internal.p.f(arg1, o0);
        o0 = api.I6.p.$allocate();
        o1 = api.I6.q.OUT;
        ((api.I6.p) o0).$init(o1, arg1);
        return o0;
    }

    /** c()LI6/p; */
    public static Object c(Object self) throws Throwable {
        Object o0 = null;
        o0 = api.I6.p.d;
        return o0;
    }

    /** d(LI6/n;)LI6/p; */
    public static Object d(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = "type";
        api.kotlin.jvm.internal.p.f(arg1, o0);
        o0 = api.I6.p.$allocate();
        o1 = api.I6.q.INVARIANT;
        ((api.I6.p) o0).$init(o1, arg1);
        return o0;
    }
}
