package W0;

/** StatisticsManager.kt */
public final class f extends kotlin.jvm.internal.r implements B6.a {
    public final W0.d e;
    public final long i;
    public final String j;
    public final long k;
    public final long l;
    public final long m;
    public final long n;
    public final long o;

    public f(W0.d item, long value, String text, long value2, long value3, long value4, long value5, long value6) {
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
            W0.d item4 = this.e;
            String text = this.j;
            long value2 = this.k;
            long value3 = this.l;
            long value4 = this.m;
            long value5 = this.n;
            long value6 = this.o;
            m6.s item5 = W0.d.q(item4, item3, text, value2, value3, value4, value5, value6);
            Object object2 = item5.a();
            Number number = (Number) object2;
            long value7 = number.longValue();
            Object object3 = item5.b();
            Number number2 = (Number) object3;
            long value8 = number2.longValue();
            Object object4 = item5.c();
            Number number3 = (Number) object4;
            long value9 = number3.longValue();
            W0.d item6 = this.e;
            Z0.a item7 = W0.d.e(item6);
            W0.a item8 = item3.a();
            long value10 = this.l;
            long value11 = this.m;
            long value12 = this.n;
            long value13 = this.o;
            item7.g(item8, value8, value7, value10, value11, value12, value13, value9);
            W0.d item9 = this.e;
            W0.d.a(item9);
            return;
        }
    }
}
