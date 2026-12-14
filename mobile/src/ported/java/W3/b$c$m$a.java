package W3;

/** AndroidRespawnConfigurator.kt */
public final class b$c$m$a extends kotlin.jvm.internal.n implements t7.a {
    public static final W3.b$c$m$a e;

    static {
        W3.b$c$m$a item = new W3.b$c$m$a();
        e = item;
    }

    public b$c$m$a() {
        super(0, android.os.SystemClock.class, "elapsedRealtime", "elapsedRealtime()J", 0);
    }

    public final Long b() {
        long value = android.os.SystemClock.elapsedRealtime();
        return Long.valueOf(value);
    }

    public Object invoke() {
        Long item = this.b();
        return item;
    }
}
