package b1;

/** SimplifiedConnectionsStatisticsReducer.kt */
public final class c$k extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public final b1.c e;

    public c$k(b1.c item) {
        super(1);
        this.e = item;
    }

    public final Long a(long value) {
        b1.c item = this.e;
        long value2 = a1.c.c((a1.b) item, value, -24, true);
        return Long.valueOf(value2);
    }

    public Object invoke(Object object) {
        Number number = (Number) object;
        long value = number.longValue();
        Long item = this.a(value);
        return item;
    }
}
