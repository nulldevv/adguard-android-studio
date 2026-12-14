package V2;

/** StatisticsViewModel.kt */
public final class m$e {
    public final java.util.Collection a;
    public final java.util.Collection b;
    public final z7.k c;

    public m$e(java.util.Collection blockedDnsPoints, java.util.Collection totalRequestsDnsPoints, z7.k range) {
        kotlin.jvm.internal.p.g((Object) blockedDnsPoints, "blockedDnsPoints");
        kotlin.jvm.internal.p.g((Object) totalRequestsDnsPoints, "totalRequestsDnsPoints");
        kotlin.jvm.internal.p.g((Object) range, "range");
        this.a = blockedDnsPoints;
        this.b = totalRequestsDnsPoints;
        this.c = range;
    }

    public final java.util.Collection a() {
        return this.a;
    }

    public final z7.k b() {
        return this.c;
    }

    public final java.util.Collection c() {
        return this.b;
    }

    public boolean equals(Object object) {
        if (this != object) {
            boolean flag = object instanceof V2.m$e;
            if (flag) {
                V2.m$e item = (V2.m$e) object;
                java.util.Collection collection = this.a;
                java.util.Collection collection2 = item.a;
                boolean flag2 = kotlin.jvm.internal.p.b((Object) collection, (Object) collection2);
                if (flag2) {
                    java.util.Collection collection3 = this.b;
                    java.util.Collection collection4 = item.b;
                    boolean flag3 = kotlin.jvm.internal.p.b((Object) collection3, (Object) collection4);
                    if (flag3) {
                        z7.k item2 = this.c;
                        z7.k item3 = item.c;
                        boolean flag4 = kotlin.jvm.internal.p.b((Object) item2, (Object) item3);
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
        return true;
    }

    public int hashCode() {
        java.util.Collection collection = this.a;
        int value = collection.hashCode();
        int value2 = (value * 31);
        java.util.Collection collection2 = this.b;
        int value3 = collection2.hashCode();
        int value4 = (value2 + value3);
        int value5 = (value4 * 31);
        z7.k item = this.c;
        int value6 = item.hashCode();
        return (value5 + value6);
    }

    public String toString() {
        java.util.Collection collection = this.a;
        java.util.Collection collection2 = this.b;
        z7.k item = this.c;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("BundleForDnsDataUsageCharts(blockedDnsPoints=");
        stringBuilder.append((Object) collection);
        stringBuilder.append(", totalRequestsDnsPoints=");
        stringBuilder.append((Object) collection2);
        stringBuilder.append(", range=");
        stringBuilder.append((Object) item);
        stringBuilder.append(")");
        return stringBuilder.toString();
    }
}
