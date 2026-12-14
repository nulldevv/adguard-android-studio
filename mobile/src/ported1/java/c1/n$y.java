package c1;

/** StatisticsManager.kt */
public final class n$y extends kotlin.jvm.internal.r implements t7.a {
    public final c1.n e;
    public final long i;
    public final String j;
    public final com.adguard.mobile.multikit.common.management.connectivity.NetworkType k;
    public final String l;

    public n$y(c1.n item, long value, String text, com.adguard.mobile.multikit.common.management.connectivity.NetworkType networkType, String text2) {
        super(0);
        this.e = item;
        this.i = value;
        this.j = text;
        this.k = networkType;
        this.l = text2;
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
        e7.n item3 = e7.t.a((Object) item, (Object) item2);
        Object object = item3.a();
        Number number = (Number) object;
        long value3 = number.longValue();
        Object object2 = item3.b();
        c1.k item4 = (c1.k) object2;
        Long item5 = Long.valueOf(value3);
        c1.n item6 = this.e;
        java.util.HashMap hashMap = c1.n.q(item6);
        ((java.util.Map) hashMap).put((Object) item5, (Object) item4);
        c1.n item7 = this.e;
        f1.a item8 = c1.n.k(item7);
        c1.k item9 = item4.a();
        item8.f(item9);
        c1.n item10 = this.e;
        c1.n.a(item10);
    }
}
