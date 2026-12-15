package lowered.I6;

/** KTypeProjection.kt (I6.p$a) */
public final class KTypeProjection$a {

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        ((api.java.lang.Object) self).$init();
        return;
    }

    /** <init>(Lkotlin/jvm/internal/h;)V */
    public static void initialize$2(Object self, Object arg1) throws Throwable {
        ((api.I6.KTypeProjection$a) self).$init();
        return;
    }

    /** a(LI6/n;)LI6/p; */
    public static Object a(Object self, Object type) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = "type";
        api.kotlin.jvm.internal.Intrinsics.f(type, o0);
        o0 = api.I6.KTypeProjection.$allocate();
        o1 = api.I6.KVariance.IN;
        ((api.I6.KTypeProjection) o0).$init(o1, type);
        return o0;
    }

    /** b(LI6/n;)LI6/p; */
    public static Object b(Object self, Object type) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = "type";
        api.kotlin.jvm.internal.Intrinsics.f(type, o0);
        o0 = api.I6.KTypeProjection.$allocate();
        o1 = api.I6.KVariance.OUT;
        ((api.I6.KTypeProjection) o0).$init(o1, type);
        return o0;
    }

    /** c()LI6/p; */
    public static Object getSTAR(Object self) throws Throwable {
        Object o0 = null;
        o0 = api.I6.KTypeProjection.d;
        return o0;
    }

    /** d(LI6/n;)LI6/p; */
    public static Object d(Object self, Object type) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = "type";
        api.kotlin.jvm.internal.Intrinsics.f(type, o0);
        o0 = api.I6.KTypeProjection.$allocate();
        o1 = api.I6.KVariance.INVARIANT;
        ((api.I6.KTypeProjection) o0).$init(o1, type);
        return o0;
    }
}
