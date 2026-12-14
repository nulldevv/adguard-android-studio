package b1;

/** SimplifiedConnectionsStatisticsReducer.kt */
public final class c$c {
    public final long a;
    public final H6.k b;
    public final H4.n c;
    public final B6.a d;

    public c$c(long value, H6.k timeRange, H4.n truncateUnit, B6.a getBundle) {
        kotlin.jvm.internal.p.f((Object) timeRange, "timeRange");
        kotlin.jvm.internal.p.f((Object) truncateUnit, "truncateUnit");
        kotlin.jvm.internal.p.f((Object) getBundle, "getBundle");
        this.a = value;
        this.b = timeRange;
        this.c = truncateUnit;
        this.d = getBundle;
    }

    public final long a() {
        return this.a;
    }

    public final H6.k b() {
        return this.b;
    }

    public final H4.n c() {
        return this.c;
    }

    public final B6.a d() {
        return this.d;
    }

    public boolean equals(Object object) {
        if (this != object) {
            boolean flag = object instanceof b1.c$c;
            if (flag) {
                b1.c$c item = (b1.c$c) object;
                long value = this.a;
                long value2 = item.a;
                int value3 = Long.compare(value, value2);
                if (value3 == 0) {
                    H6.k item2 = this.b;
                    H6.k item3 = item.b;
                    boolean flag2 = kotlin.jvm.internal.p.a((Object) item2, (Object) item3);
                    if (flag2) {
                        H4.n item4 = this.c;
                        H4.n item5 = item.c;
                        boolean flag3 = kotlin.jvm.internal.p.a((Object) item4, (Object) item5);
                        if (flag3) {
                            B6.a item6 = this.d;
                            B6.a item7 = item.d;
                            boolean flag4 = kotlin.jvm.internal.p.a((Object) item6, (Object) item7);
                            if (flag4) {
                                return true;
                            }
                            return false;
                        }
                        return false;
                    }
                    return false;
                }
                return false;
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        long value = this.a;
        int value2 = Long.hashCode(value);
        int value3 = (value2 * 31);
        H6.k item = this.b;
        int value4 = item.hashCode();
        int value5 = (value3 + value4);
        int value6 = (value5 * 31);
        H4.n item2 = this.c;
        int value7 = item2.hashCode();
        int value8 = (value6 + value7);
        int value9 = (value8 * 31);
        B6.a item3 = this.d;
        int value10 = item3.hashCode();
        return (value9 + value10);
    }

    public String toString() {
        long value = this.a;
        H6.k item = this.b;
        H4.n item2 = this.c;
        B6.a item3 = this.d;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("StatisticsRecordChronometricData(averageTime=");
        stringBuilder.append(value);
        stringBuilder.append(", timeRange=");
        stringBuilder.append((Object) item);
        stringBuilder.append(", truncateUnit=");
        stringBuilder.append((Object) item2);
        stringBuilder.append(", getBundle=");
        stringBuilder.append((Object) item3);
        stringBuilder.append(")");
        return stringBuilder.toString();
    }
}
