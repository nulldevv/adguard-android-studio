package B5;

/** AndroidThreeTen.java */
public final class a {
    public static final java.util.concurrent.atomic.AtomicBoolean a;

    private a() {}

    static {
        java.util.concurrent.atomic.AtomicBoolean atomicBoolean = new java.util.concurrent.atomic.AtomicBoolean();
        a = atomicBoolean;
    }

    public static void a(android.content.Context context) {
        B5.a.b(context, "org/threeten/bp/TZDB.dat");
    }

    public static void b(android.content.Context context, String text) {
        java.util.concurrent.atomic.AtomicBoolean atomicBoolean = B5.a.a;
        boolean flag = atomicBoolean.getAndSet(true);
        if (flag) {
            return;
        }
        B5.b item = new B5.b(context, text);
        w8.a.a((w8.a) item);
    }
}
