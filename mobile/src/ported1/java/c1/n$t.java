package c1;

/** StatisticsManager.kt */
public final class n$t extends kotlin.jvm.internal.r implements t7.a {
    public final c1.n e;
    public final L5.l i;
    public final String j;
    public final com.adguard.mobile.multikit.common.management.connectivity.NetworkType k;

    public n$t(c1.n item, L5.l item2, String text, com.adguard.mobile.multikit.common.management.connectivity.NetworkType networkType) {
        super(0);
        this.e = item;
        this.i = item2;
        this.j = text;
        this.k = networkType;
    }

    public final c1.f a() {
        c1.n item = this.e;
        d1.e item2 = c1.n.f(item);
        L5.l item3 = this.i;
        String text = this.j;
        com.adguard.mobile.multikit.common.management.connectivity.NetworkType networkType = this.k;
        return item2.d(item3, text, networkType);
    }

    public Object invoke() {
        c1.f item = this.a();
        return item;
    }
}
