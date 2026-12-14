package s6;

/** AndroidThreeTen.java */
public final class a {
    public static final java.util.concurrent.atomic.AtomicBoolean a;

    private a() {}

    static {
        java.util.concurrent.atomic.AtomicBoolean atomicBoolean = new java.util.concurrent.atomic.AtomicBoolean();
        a = atomicBoolean;
    }

    public static void a(android.content.Context context) {
        s6.a.b(context, "org/threeten/bp/TZDB.dat");
    }

    public static void b(android.content.Context context, String text) {
        java.util.concurrent.atomic.AtomicBoolean atomicBoolean = s6.a.a;
        boolean flag = atomicBoolean.getAndSet(true);
        if (flag) {
            return;
        }
        s6.b item = new s6.b(context, text);
        t9.a.a((t9.a) item);
    }
}
