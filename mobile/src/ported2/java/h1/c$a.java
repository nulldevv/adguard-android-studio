package h1;

/** SimplifiedConnectionsStatisticsReducer.kt */
public final class c$a extends kotlin.jvm.internal.n implements t7.a {
    public static final h1.c$a e;

    static {
        h1.c$a item = new h1.c$a();
        e = item;
    }

    public c$a() {
        super(0, System.class, "currentTimeMillis", "currentTimeMillis()J", 0);
    }

    public final Long b() {
        long value = System.currentTimeMillis();
        return Long.valueOf(value);
    }

    public Object invoke() {
        Long item = this.b();
        return item;
    }
}
