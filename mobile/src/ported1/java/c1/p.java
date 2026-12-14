package c1;

/** StatisticsManager.kt */
public final class p extends kotlin.jvm.internal.r implements t7.a {
    public final c1.n e;
    public final long i;
    public final String j;
    public final long k;
    public final long l;
    public final long m;
    public final long n;
    public final long o;

    public p(c1.n item, long value, String text, long value2, long value3, long value4, long value5, long value6) {
        super(0);
        this.e = item;
        this.i = value;
        this.j = text;
        this.k = value2;
        this.l = value3;
        this.m = value4;
        this.n = value5;
        this.o = value6;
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
            c1.n item4 = this.e;
            String text = this.j;
            long value2 = this.k;
            long value3 = this.l;
            long value4 = this.m;
            long value5 = this.n;
            long value6 = this.o;
            e7.s item5 = c1.n.y(item4, item3, text, value2, value3, value4, value5, value6);
            Object object2 = item5.a();
            Number number = (Number) object2;
            long value7 = number.longValue();
            Object object3 = item5.b();
            Number number2 = (Number) object3;
            long value8 = number2.longValue();
            Object object4 = item5.c();
            Number number3 = (Number) object4;
            long value9 = number3.longValue();
            c1.n item6 = this.e;
            f1.a item7 = c1.n.k(item6);
            c1.k item8 = item3.a();
            long value10 = this.l;
            long value11 = this.m;
            long value12 = this.n;
            long value13 = this.o;
            item7.g(item8, value8, value7, value10, value11, value12, value13, value9);
            c1.n item9 = this.e;
            c1.n.a(item9);
            return;
        }
    }
}
