package e8;

/** Tasks.kt */
public final class l {
    public static final String a;
    public static final long b;
    public static final int c;
    public static final int d;
    public static final long e;
    public static e8.g f;
    public static final e8.i g;
    public static final e8.i h;

    private l() {}

    static {
        String text = c8.G.e("kotlinx.coroutines.scheduler.default.name", "DefaultDispatcher");
        a = text;
        long value = c8.G.h("kotlinx.coroutines.scheduler.resolution.ns", 100000L, 0L, 0L, 12, (Object) null);
        b = value;
        int value2 = c8.G.a();
        int value3 = H6.l.c(value2, 2);
        int value4 = c8.G.g("kotlinx.coroutines.scheduler.core.pool.size", value3, 1, 0, 8, (Object) null);
        c = value4;
        int value5 = c8.G.g("kotlinx.coroutines.scheduler.max.pool.size", 0x1ffffe, 0, 0x1ffffe, 4, (Object) null);
        d = value5;
        java.util.concurrent.TimeUnit timeUnit = java.util.concurrent.TimeUnit.SECONDS;
        long value6 = c8.G.h("kotlinx.coroutines.scheduler.keep.alive.sec", 60L, 0L, 0L, 12, (Object) null);
        long value7 = timeUnit.toNanos(value6);
        e = value7;
        e8.e item = e8.e.a;
        f = item;
        e8.j item2 = new e8.j(0);
        g = item2;
        e8.j item3 = new e8.j(1);
        h = item3;
    }
}
