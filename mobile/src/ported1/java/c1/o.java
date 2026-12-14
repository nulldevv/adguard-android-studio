package c1;

/** StatisticsManager.kt */
public final class o extends kotlin.jvm.internal.r implements t7.a {
    public final c1.n e;
    public final long i;
    public final long j;
    public final long k;

    public o(c1.n item, long value, long value2, long value3) {
        super(0);
        this.e = item;
        this.i = value;
        this.j = value2;
        this.k = value3;
    }

    public Object invoke() {
        this.invokeTyped();
        e7.E item = e7.E.a;
        return item;
    }

    public final void invokeTyped() {
        c1.n item = this.e;
        java.util.HashMap hashMap = c1.n.q(item);
        long value = this.i;
        Long item2 = Long.valueOf(value);
        Object object = hashMap.get((Object) item2);
        c1.k item3 = (c1.k) object;
        if (item3 != null) {
            long value2 = item3.g();
            long value3 = this.j;
            long value4 = (value2 + value3);
            item3.s(value4);
            long value5 = item3.e();
            long value6 = this.k;
            long value7 = (value5 + value6);
            item3.q(value7);
            c1.n item4 = this.e;
            f1.a item5 = c1.n.k(item4);
            c1.k item6 = item3.a();
            long value8 = this.j;
            long value9 = this.k;
            f1.a.h(item5, item6, 0L, 0L, 0L, 0L, value8, value9, 0L, 158, (Object) null);
            c1.n item7 = this.e;
            c1.n.a(item7);
            return;
        }
    }
}
