package h1;

/** SimplifiedConnectionsStatisticsReducer.kt */
public final class c$m extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public final h1.c e;

    public c$m(h1.c item) {
        super(1);
        this.e = item;
    }

    public final Long a(long value) {
        h1.c item = this.e;
        long value2 = g1.c.a((g1.b) item, value, -30, true);
        return Long.valueOf(value2);
    }

    public Object invoke(Object object) {
        Number number = (Number) object;
        long value = number.longValue();
        Long item = this.a(value);
        return item;
    }
}
