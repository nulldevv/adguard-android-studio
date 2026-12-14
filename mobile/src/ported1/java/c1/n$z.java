package c1;

/** StatisticsManager.kt */
public final class n$z extends kotlin.jvm.internal.r implements t7.a {
    public final c1.n e;
    public final long i;
    public final String j;
    public final com.adguard.mobile.multikit.common.management.connectivity.NetworkType k;
    public final String l;
    public final c1.n m;
    public final long n;
    public final long o;
    public final long p;
    public final long q;
    public final long r;

    public n$z(c1.n item, long value, String text, com.adguard.mobile.multikit.common.management.connectivity.NetworkType networkType, String text2, c1.n item2, long value2, long value3, long value4, long value5, long value6) {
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
        e7.E item = e7.E.a;
        return item;
    }

    public final void invokeTyped() {
        long value = this.i;
        Long item = Long.valueOf(value);
        String text = this.j;
        com.adguard.mobile.multikit.common.management.connectivity.NetworkType networkType = this.k;
        long value2 = System.currentTimeMillis();
        String text2 = this.l;
        c1.k item2 = new c1.k(text, networkType, value2, text2);
        c1.n item3 = this.m;
        String text3 = this.l;
        long value3 = this.n;
        long value4 = this.o;
        long value5 = this.p;
        long value6 = this.q;
        long value7 = this.r;
        c1.n.y(item3, item2, text3, value3, value4, value5, value6, value7);
        e7.n item4 = e7.t.a((Object) item, (Object) item2);
        Object object = item4.a();
        Number number = (Number) object;
        long value8 = number.longValue();
        Object object2 = item4.b();
        c1.k item5 = (c1.k) object2;
        Long item6 = Long.valueOf(value8);
        c1.n item7 = this.e;
        java.util.HashMap hashMap = c1.n.q(item7);
        ((java.util.Map) hashMap).put((Object) item6, (Object) item5);
        c1.n item8 = this.e;
        f1.a item9 = c1.n.k(item8);
        c1.k item10 = item5.a();
        item9.f(item10);
        c1.n item11 = this.e;
        c1.n.a(item11);
    }
}
