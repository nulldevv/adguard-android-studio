package b1;

/** SimplifiedConnectionsStatisticsReducer.kt */
public final class c$i extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function2 {
    public final H6.k e;
    public final b1.a i;

    public c$i(H6.k item, b1.a item2) {
        super(2);
        this.e = item;
        this.i = item2;
    }

    public final Boolean a(m6.n averageTimeToNetworkType, b1.a item) {
        kotlin.jvm.internal.p.f((Object) averageTimeToNetworkType, "averageTimeToNetworkType");
        kotlin.jvm.internal.p.f((Object) item, "<anonymous parameter 1>");
        H6.k item2 = this.e;
        long value = ((H6.i) item2).b();
        H6.k item3 = this.e;
        long value2 = ((H6.i) item3).c();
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
        b1.a item4 = this.i;
        com.adguard.mobile.multikit.common.management.connectivity.NetworkType networkType = item4.f();
        Object object2 = averageTimeToNetworkType.d();
        if (networkType != object2) {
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
