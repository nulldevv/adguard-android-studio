package lowered.A7;

/** A7.p$a */
public final class p$a {

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        ((api.java.lang.Object) self).$init();
        return;
    }

    /** <init>(Lkotlin/jvm/internal/h;)V */
    public static void initialize$2(Object self, Object arg1) throws Throwable {
        ((api.A7.p$a) self).$init();
        return;
    }

    /** a(LA7/n;)LA7/p; */
    public static Object a(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = "type";
        api.kotlin.jvm.internal.p.g(arg1, o0);
        o0 = api.A7.p.$allocate();
        o1 = api.A7.q.IN;
        ((api.A7.p) o0).$init(o1, arg1);
        return o0;
    }

    /** b(LA7/n;)LA7/p; */
    public static Object b(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = "type";
        api.kotlin.jvm.internal.p.g(arg1, o0);
        o0 = api.A7.p.$allocate();
        o1 = api.A7.q.OUT;
        ((api.A7.p) o0).$init(o1, arg1);
        return o0;
    }

    /** c()LA7/p; */
    public static Object c(Object self) throws Throwable {
        Object o0 = null;
        o0 = api.A7.p.d;
        return o0;
    }

    /** d(LA7/n;)LA7/p; */
    public static Object d(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = "type";
        api.kotlin.jvm.internal.p.g(arg1, o0);
        o0 = api.A7.p.$allocate();
        o1 = api.A7.q.INVARIANT;
        ((api.A7.p) o0).$init(o1, arg1);
        return o0;
    }
}
