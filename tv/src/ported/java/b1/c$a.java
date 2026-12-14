package b1;

/** SimplifiedConnectionsStatisticsReducer.kt */
public final class c$a extends kotlin.jvm.internal.n implements B6.a {
    public static final b1.c$a e;

    static {
        b1.c$a item = new b1.c$a();
        e = item;
    }

    public c$a() {
        super(0, System.class, "currentTimeMillis", "currentTimeMillis()J", 0);
    }

    public Object invoke() {
        Long item = this.t();
        return item;
    }

    public final Long t() {
        long value = System.currentTimeMillis();
        return Long.valueOf(value);
    }
}
