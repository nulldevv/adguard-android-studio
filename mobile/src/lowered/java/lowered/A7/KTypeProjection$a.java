package lowered.A7;

/** KTypeProjection.kt (A7.p$a) */
public final class KTypeProjection$a {

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        ((api.java.lang.Object) self).$init();
        return;
    }

    /** <init>(Lkotlin/jvm/internal/h;)V */
    public static void initialize$2(Object self, Object arg1) throws Throwable {
        ((api.A7.KTypeProjection$a) self).$init();
        return;
    }

    /** a(LA7/n;)LA7/p; */
    public static Object a(Object self, Object type) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = "type";
        api.kotlin.jvm.internal.Intrinsics.g(type, o0);
        o0 = api.A7.KTypeProjection.$allocate();
        o1 = api.A7.KVariance.IN;
        ((api.A7.KTypeProjection) o0).$init(o1, type);
        return o0;
    }

    /** b(LA7/n;)LA7/p; */
    public static Object b(Object self, Object type) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = "type";
        api.kotlin.jvm.internal.Intrinsics.g(type, o0);
        o0 = api.A7.KTypeProjection.$allocate();
        o1 = api.A7.KVariance.OUT;
        ((api.A7.KTypeProjection) o0).$init(o1, type);
        return o0;
    }

    /** c()LA7/p; */
    public static Object getSTAR(Object self) throws Throwable {
        Object o0 = null;
        o0 = api.A7.KTypeProjection.d;
        return o0;
    }

    /** d(LA7/n;)LA7/p; */
    public static Object d(Object self, Object type) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = "type";
        api.kotlin.jvm.internal.Intrinsics.g(type, o0);
        o0 = api.A7.KTypeProjection.$allocate();
        o1 = api.A7.KVariance.INVARIANT;
        ((api.A7.KTypeProjection) o0).$init(o1, type);
        return o0;
    }
}
