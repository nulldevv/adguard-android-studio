package c1;

/** CompanyStatistics.kt */
public final class f {
    public final c1.j a;
    public final java.util.List b;
    public final c1.j c;
    public final java.util.List d;
    public final java.util.Map e;
    public final java.util.HashMap f;
    public final long g;

    public f(c1.j adsTrackersAndRequests, java.util.List chartPointsForAdsTrackersAndRequests, c1.j dataUsage, java.util.List chartPointsForDataUsage, java.util.Map domainsStatistics, java.util.HashMap appsStatistics, long value) {
        kotlin.jvm.internal.p.g((Object) adsTrackersAndRequests, "adsTrackersAndRequests");
        kotlin.jvm.internal.p.g((Object) chartPointsForAdsTrackersAndRequests, "chartPointsForAdsTrackersAndRequests");
        kotlin.jvm.internal.p.g((Object) dataUsage, "dataUsage");
        kotlin.jvm.internal.p.g((Object) chartPointsForDataUsage, "chartPointsForDataUsage");
        kotlin.jvm.internal.p.g((Object) domainsStatistics, "domainsStatistics");
        kotlin.jvm.internal.p.g((Object) appsStatistics, "appsStatistics");
        this.a = adsTrackersAndRequests;
        this.b = chartPointsForAdsTrackersAndRequests;
        this.c = dataUsage;
        this.d = chartPointsForDataUsage;
        this.e = domainsStatistics;
        this.f = appsStatistics;
        this.g = value;
    }

    public final c1.j a() {
        return this.a;
    }

    public final java.util.HashMap b() {
        return this.f;
    }

    public final java.util.List c() {
        return this.b;
    }

    public final java.util.List d() {
        return this.d;
    }

    public final c1.j e() {
        return this.c;
    }

    public boolean equals(Object object) {
        if (this != object) {
            boolean flag = object instanceof c1.f;
            if (flag) {
                c1.f item = (c1.f) object;
                c1.j item2 = this.a;
                c1.j item3 = item.a;
                boolean flag2 = kotlin.jvm.internal.p.b((Object) item2, (Object) item3);
                if (flag2) {
                    java.util.List list = this.b;
                    java.util.List list2 = item.b;
                    boolean flag3 = kotlin.jvm.internal.p.b((Object) list, (Object) list2);
                    if (flag3) {
                        c1.j item4 = this.c;
                        c1.j item5 = item.c;
                        boolean flag4 = kotlin.jvm.internal.p.b((Object) item4, (Object) item5);
                        if (flag4) {
                            java.util.List list3 = this.d;
                            java.util.List list4 = item.d;
                            boolean flag5 = kotlin.jvm.internal.p.b((Object) list3, (Object) list4);
                            if (flag5) {
                                java.util.Map map = this.e;
                                java.util.Map map2 = item.e;
                                boolean flag6 = kotlin.jvm.internal.p.b((Object) map, (Object) map2);
                                if (flag6) {
                                    java.util.HashMap hashMap = this.f;
                                    java.util.HashMap hashMap2 = item.f;
                                    boolean flag7 = kotlin.jvm.internal.p.b((Object) hashMap, (Object) hashMap2);
                                    if (flag7) {
                                        long value = this.g;
                                        long value2 = item.g;
                                        int value3 = Long.compare(value, value2);
                                        if (value3 == 0) {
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
        return true;
    }

    public final java.util.Map f() {
        return this.e;
    }

    public final long g() {
        return this.g;
    }

    public int hashCode() {
        c1.j item = this.a;
        int value = item.hashCode();
        int value2 = (value * 31);
        java.util.List list = this.b;
        int value3 = list.hashCode();
        int value4 = (value2 + value3);
        int value5 = (value4 * 31);
        c1.j item2 = this.c;
        int value6 = item2.hashCode();
        int value7 = (value5 + value6);
        int value8 = (value7 * 31);
        java.util.List list2 = this.d;
        int value9 = list2.hashCode();
        int value10 = (value8 + value9);
        int value11 = (value10 * 31);
        java.util.Map map = this.e;
        int value12 = map.hashCode();
        int value13 = (value11 + value12);
        int value14 = (value13 * 31);
        java.util.HashMap hashMap = this.f;
        int value15 = hashMap.hashCode();
        int value16 = (value14 + value15);
        int value17 = (value16 * 31);
        long value18 = this.g;
        int value19 = Long.hashCode(value18);
        return (value17 + value19);
    }

    public String toString() {
        c1.j item = this.a;
        java.util.List list = this.b;
        c1.j item2 = this.c;
        java.util.List list2 = this.d;
        java.util.Map map = this.e;
        java.util.HashMap hashMap = this.f;
        long value = this.g;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("CompanyStatistics(adsTrackersAndRequests=");
        stringBuilder.append((Object) item);
        stringBuilder.append(", chartPointsForAdsTrackersAndRequests=");
        stringBuilder.append((Object) list);
        stringBuilder.append(", dataUsage=");
        stringBuilder.append((Object) item2);
        stringBuilder.append(", chartPointsForDataUsage=");
        stringBuilder.append((Object) list2);
        stringBuilder.append(", domainsStatistics=");
        stringBuilder.append((Object) map);
        stringBuilder.append(", appsStatistics=");
        stringBuilder.append((Object) hashMap);
        stringBuilder.append(", minTime=");
        stringBuilder.append(value);
        stringBuilder.append(")");
        return stringBuilder.toString();
    }
}
