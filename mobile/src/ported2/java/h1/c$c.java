package h1;

/** SimplifiedConnectionsStatisticsReducer.kt */
public final class c$c {
    public final long a;
    public final z7.k b;
    public final L5.n c;
    public final t7.a d;

    public c$c(long value, z7.k timeRange, L5.n truncateUnit, t7.a getBundle) {
        kotlin.jvm.internal.p.g((Object) timeRange, "timeRange");
        kotlin.jvm.internal.p.g((Object) truncateUnit, "truncateUnit");
        kotlin.jvm.internal.p.g((Object) getBundle, "getBundle");
        this.a = value;
        this.b = timeRange;
        this.c = truncateUnit;
        this.d = getBundle;
    }

    public final long a() {
        return this.a;
    }

    public final z7.k b() {
        return this.b;
    }

    public final L5.n c() {
        return this.c;
    }

    public final t7.a d() {
        return this.d;
    }

    public boolean equals(Object object) {
        if (this != object) {
            boolean flag = object instanceof h1.c$c;
            if (flag) {
                h1.c$c item = (h1.c$c) object;
                long value = this.a;
                long value2 = item.a;
                int value3 = Long.compare(value, value2);
                if (value3 == 0) {
                    z7.k item2 = this.b;
                    z7.k item3 = item.b;
                    boolean flag2 = kotlin.jvm.internal.p.b((Object) item2, (Object) item3);
                    if (flag2) {
                        L5.n item4 = this.c;
                        L5.n item5 = item.c;
                        boolean flag3 = kotlin.jvm.internal.p.b((Object) item4, (Object) item5);
                        if (flag3) {
                            t7.a item6 = this.d;
                            t7.a item7 = item.d;
                            boolean flag4 = kotlin.jvm.internal.p.b((Object) item6, (Object) item7);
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
        z7.k item = this.b;
        int value4 = item.hashCode();
        int value5 = (value3 + value4);
        int value6 = (value5 * 31);
        L5.n item2 = this.c;
        int value7 = item2.hashCode();
        int value8 = (value6 + value7);
        int value9 = (value8 * 31);
        t7.a item3 = this.d;
        int value10 = item3.hashCode();
        return (value9 + value10);
    }

    public String toString() {
        long value = this.a;
        z7.k item = this.b;
        L5.n item2 = this.c;
        t7.a item3 = this.d;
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
