package b1;

/** SimplifiedConnectionsStatisticsReducer.kt */
public final class c$j extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function2 {
    public final H6.k e;
    public final com.adguard.mobile.multikit.common.management.connectivity.NetworkType i;

    public c$j(H6.k item, com.adguard.mobile.multikit.common.management.connectivity.NetworkType networkType) {
        super(2);
        this.e = item;
        this.i = networkType;
    }

    public final Boolean a(m6.n averageTimeToNetworkType, b1.a stats) {
        kotlin.jvm.internal.p.f((Object) averageTimeToNetworkType, "averageTimeToNetworkType");
        kotlin.jvm.internal.p.f((Object) stats, "stats");
        H6.k item = this.e;
        long value = ((H6.i) item).b();
        H6.k item2 = this.e;
        long value2 = ((H6.i) item2).c();
        Object object = averageTimeToNetworkType.c();
        Number number = (Number) object;
        long value3 = number.longValue();
        int value4 = Long.compare(value, value3);
        if (value4 > 0) {
            return Boolean.valueOf(false);
        }
        int value5 = Long.compare(value3, value2);
        if (value5 > 0) {
            return Boolean.valueOf(false);
        }
        com.adguard.mobile.multikit.common.management.connectivity.NetworkType networkType = stats.f();
        com.adguard.mobile.multikit.common.management.connectivity.NetworkType networkType2 = this.i;
        if (networkType != networkType2) {
            return Boolean.valueOf(false);
        }
        return Boolean.valueOf(true);
    }

    public Object invoke(Object object, Object object2) {
        m6.n item = (m6.n) object;
        b1.a item2 = (b1.a) object2;
        Boolean item3 = this.a(item, item2);
        return item3;
    }
}
