package h1;

/** SimplifiedConnectionsStatisticsReducer.kt */
public final class c$j extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function2 {
    public final z7.k e;
    public final com.adguard.mobile.multikit.common.management.connectivity.NetworkType i;

    public c$j(z7.k item, com.adguard.mobile.multikit.common.management.connectivity.NetworkType networkType) {
        super(2);
        this.e = item;
        this.i = networkType;
    }

    public final Boolean a(e7.n averageTimeToNetworkType, h1.a stats) {
        kotlin.jvm.internal.p.g((Object) averageTimeToNetworkType, "averageTimeToNetworkType");
        kotlin.jvm.internal.p.g((Object) stats, "stats");
        z7.k item = this.e;
        long value = ((z7.i) item).b();
        z7.k item2 = this.e;
        long value2 = ((z7.i) item2).c();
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
        com.adguard.mobile.multikit.common.management.connectivity.NetworkType networkType = stats.n();
        com.adguard.mobile.multikit.common.management.connectivity.NetworkType networkType2 = this.i;
        if (networkType != networkType2) {
            return Boolean.valueOf(false);
        }
        return Boolean.valueOf(true);
    }

    public Object invoke(Object object, Object object2) {
        e7.n item = (e7.n) object;
        h1.a item2 = (h1.a) object2;
        Boolean item3 = this.a(item, item2);
        return item3;
    }
}
