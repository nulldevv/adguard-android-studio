package W8;

/** Tasks.kt */
public final class l {
    public static final String a;
    public static final long b;
    public static final int c;
    public static final int d;
    public static final long e;
    public static W8.g f;
    public static final W8.i g;
    public static final W8.i h;

    private l() {}

    static {
        String text = U8.G.e("kotlinx.coroutines.scheduler.default.name", "DefaultDispatcher");
        a = text;
        long value = U8.G.h("kotlinx.coroutines.scheduler.resolution.ns", 100000L, 0L, 0L, 12, (Object) null);
        b = value;
        int value2 = U8.G.a();
        int value3 = z7.l.c(value2, 2);
        int value4 = U8.G.g("kotlinx.coroutines.scheduler.core.pool.size", value3, 1, 0, 8, (Object) null);
        c = value4;
        int value5 = U8.G.g("kotlinx.coroutines.scheduler.max.pool.size", 0x1ffffe, 0, 0x1ffffe, 4, (Object) null);
        d = value5;
        java.util.concurrent.TimeUnit timeUnit = java.util.concurrent.TimeUnit.SECONDS;
        long value6 = U8.G.h("kotlinx.coroutines.scheduler.keep.alive.sec", 60L, 0L, 0L, 12, (Object) null);
        long value7 = timeUnit.toNanos(value6);
        e = value7;
        W8.e item = W8.e.a;
        f = item;
        W8.j item2 = new W8.j(0);
        g = item2;
        W8.j item3 = new W8.j(1);
        h = item3;
    }
}
