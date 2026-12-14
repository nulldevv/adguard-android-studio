package W0;

/** StatisticsManager.kt */
public final class e extends kotlin.jvm.internal.r implements B6.a {
    public final W0.d e;
    public final long i;
    public final long j;
    public final long k;

    public e(W0.d item, long value, long value2, long value3) {
        super(0);
        this.e = item;
        this.i = value;
        this.j = value2;
        this.k = value3;
    }

    public Object invoke() {
        this.invokeTyped();
        m6.E item = m6.E.a;
        return item;
    }

    public final void invokeTyped() {
        W0.d item = this.e;
        java.util.HashMap hashMap = W0.d.i(item);
        long value = this.i;
        Long item2 = Long.valueOf(value);
        Object object = hashMap.get((Object) item2);
        W0.a item3 = (W0.a) object;
        if (item3 != null) {
            long value2 = item3.g();
            long value3 = this.j;
            long value4 = (value2 + value3);
            item3.s(value4);
            long value5 = item3.e();
            long value6 = this.k;
            long value7 = (value5 + value6);
            item3.q(value7);
            W0.d item4 = this.e;
            Z0.a item5 = W0.d.e(item4);
            W0.a item6 = item3.a();
            long value8 = this.j;
            long value9 = this.k;
            Z0.a.h(item5, item6, 0L, 0L, 0L, 0L, value8, value9, 0L, 158, (Object) null);
            W0.d item7 = this.e;
            W0.d.a(item7);
            return;
        }
    }
}
