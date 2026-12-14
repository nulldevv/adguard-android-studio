package c1;

/** AggregatedAppStatistics.kt */
public final class a {
    public final String a;
    public final com.adguard.mobile.multikit.common.management.connectivity.NetworkType b;
    public final long c;
    public final long d;
    public final long e;

    public a(String packageName, com.adguard.mobile.multikit.common.management.connectivity.NetworkType networkType, long value, long value2, long value3) {
        kotlin.jvm.internal.p.g((Object) packageName, "packageName");
        kotlin.jvm.internal.p.g((Object) networkType, "networkType");
        this.a = packageName;
        this.b = networkType;
        this.c = value;
        this.d = value2;
        this.e = value3;
    }

    public final long a() {
        return this.c;
    }

    public final long b() {
        return this.d;
    }

    public final String c() {
        return this.a;
    }

    public final long d() {
        return this.e;
    }

    public boolean equals(Object object) {
        if (this != object) {
            boolean flag = object instanceof c1.a;
            if (flag) {
                c1.a item = (c1.a) object;
                String text = this.a;
                String text2 = item.a;
                boolean flag2 = kotlin.jvm.internal.p.b((Object) text, (Object) text2);
                if (flag2) {
                    com.adguard.mobile.multikit.common.management.connectivity.NetworkType networkType = this.b;
                    com.adguard.mobile.multikit.common.management.connectivity.NetworkType networkType2 = item.b;
                    if (networkType == networkType2) {
                        long value = this.c;
                        long value2 = item.c;
                        int value3 = Long.compare(value, value2);
                        if (value3 == 0) {
                            long value4 = this.d;
                            long value5 = item.d;
                            int value6 = Long.compare(value4, value5);
                            if (value6 == 0) {
                                long value7 = this.e;
                                long value8 = item.e;
                                int value9 = Long.compare(value7, value8);
                                if (value9 == 0) {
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
            return false;
        }
        return true;
    }

    public int hashCode() {
        String text = this.a;
        int value = text.hashCode();
        int value2 = (value * 31);
        com.adguard.mobile.multikit.common.management.connectivity.NetworkType networkType = this.b;
        int value3 = networkType.hashCode();
        int value4 = (value2 + value3);
        int value5 = (value4 * 31);
        long value6 = this.c;
        int value7 = Long.hashCode(value6);
        int value8 = (value5 + value7);
        int value9 = (value8 * 31);
        long value10 = this.d;
        int value11 = Long.hashCode(value10);
        int value12 = (value9 + value11);
        int value13 = (value12 * 31);
        long value14 = this.e;
        int value15 = Long.hashCode(value14);
        return (value13 + value15);
    }

    public String toString() {
        String text = this.a;
        com.adguard.mobile.multikit.common.management.connectivity.NetworkType networkType = this.b;
        long value = this.c;
        long value2 = this.d;
        long value3 = this.e;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("AggregatedAppStatistics(packageName=");
        stringBuilder.append(text);
        stringBuilder.append(", networkType=");
        stringBuilder.append((Object) networkType);
        stringBuilder.append(", blockedAds=");
        stringBuilder.append(value);
        stringBuilder.append(", blockedTrackers=");
        stringBuilder.append(value2);
        stringBuilder.append(", totalRequests=");
        stringBuilder.append(value3);
        stringBuilder.append(")");
        return stringBuilder.toString();
    }
}
