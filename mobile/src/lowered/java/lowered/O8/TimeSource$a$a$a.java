package lowered.O8;

/** TimeSource.kt (O8.a$a) */
public final class TimeSource$a$a$a {

    /** a(LO8/a;LO8/a;)I */
    public static int a(Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        int iA0 = 0;
        long l0 = 0L, lA0 = 0L;
        o0 = "other";
        api.kotlin.jvm.internal.Intrinsics.g(arg2, o0);
        lA0 = ((api.O8.TimeSource$a) arg1).minus(arg2);
        o0 = api.O8.Duration$b.e;
        l0 = ((api.O8.Duration$a) o0).a();
        iA0 = api.O8.Duration$b.e(lA0, l0);
        return iA0;
    }

    /** b(LO8/a;)Z */
    public static int b(Object arg1) throws Throwable {
        int iA0 = 0;
        iA0 = api.O8.TimeSource$a$g$a.a(arg1);
        return iA0;
    }

    /** c(LO8/a;)Z */
    public static int c(Object arg1) throws Throwable {
        int iA0 = 0;
        iA0 = api.O8.TimeSource$a$g$a.b(arg1);
        return iA0;
    }
}
