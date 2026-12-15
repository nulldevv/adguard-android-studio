package lowered.W7;

/** TimeSource.kt (W7.a$a) */
public final class TimeSource$a$a$a {

    /** a(LW7/a;LW7/a;)I */
    public static int a(Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        int iA0 = 0;
        long l0 = 0L, lA0 = 0L;
        o0 = "other";
        api.kotlin.jvm.internal.Intrinsics.f(arg2, o0);
        lA0 = ((api.W7.TimeSource$a) arg1).minus(arg2);
        o0 = api.W7.Duration$b.e;
        l0 = ((api.W7.Duration$a) o0).a();
        iA0 = api.W7.Duration$b.f(lA0, l0);
        return iA0;
    }

    /** b(LW7/a;)Z */
    public static int b(Object arg1) throws Throwable {
        int iA0 = 0;
        iA0 = api.W7.TimeSource$a$g$a.a(arg1);
        return iA0;
    }

    /** c(LW7/a;)Z */
    public static int c(Object arg1) throws Throwable {
        int iA0 = 0;
        iA0 = api.W7.TimeSource$a$g$a.b(arg1);
        return iA0;
    }
}
