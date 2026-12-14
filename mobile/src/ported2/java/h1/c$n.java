package h1;

/** SimplifiedConnectionsStatisticsReducer.kt */
public final class c$n extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function2 {
    public final z7.k e;
    public final e7.n i;

    public c$n(z7.k item, e7.n item2) {
        super(2);
        this.e = item;
        this.i = item2;
    }

    public final Boolean a(e7.n averageTimeToNetworkType, h1.a item) {
        kotlin.jvm.internal.p.g((Object) averageTimeToNetworkType, "averageTimeToNetworkType");
        kotlin.jvm.internal.p.g((Object) item, "<anonymous parameter 1>");
        z7.k item2 = this.e;
        long value = ((z7.i) item2).b();
        z7.k item3 = this.e;
        long value2 = ((z7.i) item3).c();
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
        e7.n item4 = this.i;
        Object object2 = item4.d();
        Object object3 = averageTimeToNetworkType.d();
        if (object2 != object3) {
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
