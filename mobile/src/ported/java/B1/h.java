package B1;

/** PersistentStatisticsData.kt */
public final class h {
    public static final B1.h$a l;
    public final String a;
    public final com.adguard.mobile.multikit.common.management.connectivity.NetworkType b;
    public long c;
    public long d;
    public long e;
    public long f;
    public long g;
    public long h;
    public long i;
    public long j;
    public final String k;

    static {
        B1.h$a item = new B1.h$a((kotlin.jvm.internal.h) null);
        l = item;
    }

    public h(String packageName, com.adguard.mobile.multikit.common.management.connectivity.NetworkType networkType, long value, long value2, long value3, long value4, long value5, long value6, long value7, long value8, String text) {
        kotlin.jvm.internal.p.g((Object) packageName, "packageName");
        kotlin.jvm.internal.p.g((Object) networkType, "networkType");
        this.a = packageName;
        this.b = networkType;
        this.c = value;
        this.d = value2;
        this.e = value3;
        this.f = value4;
        this.g = value5;
        this.h = value6;
        this.i = value7;
        this.j = value8;
        this.k = text;
    }

    public final long a() {
        return this.j;
    }

    public final long b() {
        return this.f;
    }

    public final long c() {
        return this.g;
    }

    public final long d() {
        return this.h;
    }

    public final long e() {
        return this.d;
    }

    public boolean equals(Object object) {
        if (this != object) {
            boolean flag = object instanceof B1.h;
            if (flag) {
                B1.h item = (B1.h) object;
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
                                    long value10 = this.f;
                                    long value11 = item.f;
                                    int value12 = Long.compare(value10, value11);
                                    if (value12 == 0) {
                                        long value13 = this.g;
                                        long value14 = item.g;
                                        int value15 = Long.compare(value13, value14);
                                        if (value15 == 0) {
                                            long value16 = this.h;
                                            long value17 = item.h;
                                            int value18 = Long.compare(value16, value17);
                                            if (value18 == 0) {
                                                long value19 = this.i;
                                                long value20 = item.i;
                                                int value21 = Long.compare(value19, value20);
                                                if (value21 == 0) {
                                                    long value22 = this.j;
                                                    long value23 = item.j;
                                                    int value24 = Long.compare(value22, value23);
                                                    if (value24 == 0) {
                                                        String text3 = this.k;
                                                        String text4 = item.k;
                                                        boolean flag3 = kotlin.jvm.internal.p.b((Object) text3, (Object) text4);
                                                        if (flag3) {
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

    public final long f() {
        return this.e;
    }

    public final long g() {
        return this.c;
    }

    public final com.adguard.mobile.multikit.common.management.connectivity.NetworkType h() {
        return this.b;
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
        int value16 = (value13 + value15);
        int value17 = (value16 * 31);
        long value18 = this.f;
        int value19 = Long.hashCode(value18);
        int value20 = (value17 + value19);
        int value21 = (value20 * 31);
        long value22 = this.g;
        int value23 = Long.hashCode(value22);
        int value24 = (value21 + value23);
        int value25 = (value24 * 31);
        long value26 = this.h;
        int value27 = Long.hashCode(value26);
        int value28 = (value25 + value27);
        int value29 = (value28 * 31);
        long value30 = this.i;
        int value31 = Long.hashCode(value30);
        int value32 = (value29 + value31);
        int value33 = (value32 * 31);
        long value34 = this.j;
        int value35 = Long.hashCode(value34);
        int value36 = (value33 + value35);
        int value37 = (value36 * 31);
        String text2 = this.k;
        if (text2 != null) {
            int value38 = text2.hashCode();
            return (value37 + value38);
        }
        return (value37 + 0);
    }

    public final String i() {
        return this.a;
    }

    public final String j() {
        return this.k;
    }

    public final long k() {
        return this.i;
    }

    public final void l(long value, long value2, long value3, long value4, long value5, long value6, long value7) {
        long value8 = this.c;
        long value9 = (value8 + value);
        this.c = value9;
        long value10 = this.d;
        long value11 = (value10 + value2);
        this.d = value11;
        long value12 = this.e;
        long value13 = (value12 + value3);
        this.e = value13;
        long value14 = this.f;
        long value15 = (value14 + value4);
        this.f = value15;
        long value16 = this.g;
        long value17 = (value16 + value5);
        this.g = value17;
        long value18 = this.h;
        long value19 = (value18 + value6);
        this.h = value19;
        long value20 = this.i;
        long value21 = (value20 + value7);
        this.i = value21;
    }

    public String toString() {
        String text = this.a;
        com.adguard.mobile.multikit.common.management.connectivity.NetworkType networkType = this.b;
        long value = this.c;
        long value2 = this.d;
        long value3 = this.e;
        long value4 = this.f;
        long value5 = this.g;
        long value6 = this.h;
        long value7 = this.i;
        long value8 = this.j;
        String text2 = this.k;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("PersistentStatisticsData(packageName=");
        stringBuilder.append(text);
        stringBuilder.append(", networkType=");
        stringBuilder.append((Object) networkType);
        stringBuilder.append(", bytesSent=");
        stringBuilder.append(value);
        stringBuilder.append(", bytesReceived=");
        stringBuilder.append(value2);
        stringBuilder.append(", bytesSaved=");
        stringBuilder.append(value3);
        stringBuilder.append(", blockedAds=");
        stringBuilder.append(value4);
        stringBuilder.append(", blockedThreats=");
        stringBuilder.append(value5);
        stringBuilder.append(", blockedTrackers=");
        stringBuilder.append(value6);
        stringBuilder.append(", totalRequests=");
        stringBuilder.append(value7);
        stringBuilder.append(", averageTime=");
        stringBuilder.append(value8);
        stringBuilder.append(", serverAddress=");
        stringBuilder.append(text2);
        stringBuilder.append(")");
        return stringBuilder.toString();
    }
}
