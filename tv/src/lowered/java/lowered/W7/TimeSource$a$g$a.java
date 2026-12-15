package lowered.W7;

/** TimeSource.kt (W7.g$a) */
public final class TimeSource$a$g$a {

    /** a(LW7/g;)Z */
    public static int a(Object arg1) throws Throwable {
        int iA0 = 0;
        long l0 = 0L;
        l0 = ((api.W7.TimeSource$g) arg1).elapsedNow();
        iA0 = api.W7.Duration$b.s(l0);
        return iA0;
    }

    /** b(LW7/g;)Z */
    public static int b(Object arg1) throws Throwable {
        int iA0 = 0;
        long l0 = 0L;
        l0 = ((api.W7.TimeSource$g) arg1).elapsedNow();
        iA0 = api.W7.Duration$b.s(l0);
        iA0 = iA0 ^ 1;
        return iA0;
    }
}
