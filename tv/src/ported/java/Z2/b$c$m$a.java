package Z2;

/** AndroidRespawnConfigurator.kt */
public final class b$c$m$a extends kotlin.jvm.internal.n implements B6.a {
    public static final Z2.b$c$m$a e;

    static {
        Z2.b$c$m$a item = new Z2.b$c$m$a();
        e = item;
    }

    public b$c$m$a() {
        super(0, android.os.SystemClock.class, "elapsedRealtime", "elapsedRealtime()J", 0);
    }

    public Object invoke() {
        Long item = this.t();
        return item;
    }

    public final Long t() {
        long value = android.os.SystemClock.elapsedRealtime();
        return Long.valueOf(value);
    }
}
