package W0;

/** StatisticsManager.kt */
public final class d$r extends kotlin.jvm.internal.r implements B6.a {
    public final W0.d e;
    public final long i;
    public final String j;
    public final com.adguard.mobile.multikit.common.management.connectivity.NetworkType k;
    public final String l;
    public final W0.d m;
    public final long n;
    public final long o;
    public final long p;
    public final long q;
    public final long r;

    public d$r(W0.d item, long value, String text, com.adguard.mobile.multikit.common.management.connectivity.NetworkType networkType, String text2, W0.d item2, long value2, long value3, long value4, long value5, long value6) {
        super(0);
        this.e = item;
        this.i = value;
        this.j = text;
        this.k = networkType;
        this.l = text2;
        this.m = item2;
        this.n = value2;
        this.o = value3;
        this.p = value4;
        this.q = value5;
        this.r = value6;
    }

    public Object invoke() {
        this.invokeTyped();
        m6.E item = m6.E.a;
        return item;
    }

    public final void invokeTyped() {
        long value = this.i;
        Long item = Long.valueOf(value);
        String text = this.j;
        com.adguard.mobile.multikit.common.management.connectivity.NetworkType networkType = this.k;
        long value2 = System.currentTimeMillis();
        String text2 = this.l;
        W0.a item2 = new W0.a(text, networkType, value2, text2);
        W0.d item3 = this.m;
        String text3 = this.l;
        long value3 = this.n;
        long value4 = this.o;
        long value5 = this.p;
        long value6 = this.q;
        long value7 = this.r;
        W0.d.q(item3, item2, text3, value3, value4, value5, value6, value7);
        m6.n item4 = m6.t.a((Object) item, (Object) item2);
        Object object = item4.a();
        Number number = (Number) object;
        long value8 = number.longValue();
        Object object2 = item4.b();
        W0.a item5 = (W0.a) object2;
        Long item6 = Long.valueOf(value8);
        W0.d item7 = this.e;
        java.util.HashMap hashMap = W0.d.i(item7);
        ((java.util.Map) hashMap).put((Object) item6, (Object) item5);
        W0.d item8 = this.e;
        Z0.a item9 = W0.d.e(item8);
        W0.a item10 = item5.a();
        item9.f(item10);
        W0.d item11 = this.e;
        W0.d.a(item11);
    }
}
