package W0;

/** StatisticsManager.kt */
public final class d$q extends kotlin.jvm.internal.r implements B6.a {
    public final W0.d e;
    public final long i;
    public final String j;
    public final com.adguard.mobile.multikit.common.management.connectivity.NetworkType k;
    public final String l;

    public d$q(W0.d item, long value, String text, com.adguard.mobile.multikit.common.management.connectivity.NetworkType networkType, String text2) {
        super(0);
        this.e = item;
        this.i = value;
        this.j = text;
        this.k = networkType;
        this.l = text2;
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
        m6.n item3 = m6.t.a((Object) item, (Object) item2);
        Object object = item3.a();
        Number number = (Number) object;
        long value3 = number.longValue();
        Object object2 = item3.b();
        W0.a item4 = (W0.a) object2;
        Long item5 = Long.valueOf(value3);
        W0.d item6 = this.e;
        java.util.HashMap hashMap = W0.d.i(item6);
        ((java.util.Map) hashMap).put((Object) item5, (Object) item4);
        W0.d item7 = this.e;
        Z0.a item8 = W0.d.e(item7);
        W0.a item9 = item4.a();
        item8.f(item9);
        W0.d item10 = this.e;
        W0.d.a(item10);
    }
}
