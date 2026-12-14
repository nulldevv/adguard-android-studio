package c1;

/** ApplicationStatistics.kt */
public final class d {
    public final String a;
    public final c1.j b;
    public final java.util.List c;
    public final c1.j d;
    public final java.util.List e;
    public final java.util.Map f;
    public final long g;

    public d(String packageName, c1.j adsTrackersAndRequests, java.util.List chartPointsForAdsTrackersAndRequests, c1.j dataUsage, java.util.List chartPointsForDataUsage, java.util.Map companiesStatistics, long value) {
        kotlin.jvm.internal.p.g((Object) packageName, "packageName");
        kotlin.jvm.internal.p.g((Object) adsTrackersAndRequests, "adsTrackersAndRequests");
        kotlin.jvm.internal.p.g((Object) chartPointsForAdsTrackersAndRequests, "chartPointsForAdsTrackersAndRequests");
        kotlin.jvm.internal.p.g((Object) dataUsage, "dataUsage");
        kotlin.jvm.internal.p.g((Object) chartPointsForDataUsage, "chartPointsForDataUsage");
        kotlin.jvm.internal.p.g((Object) companiesStatistics, "companiesStatistics");
        this.a = packageName;
        this.b = adsTrackersAndRequests;
        this.c = chartPointsForAdsTrackersAndRequests;
        this.d = dataUsage;
        this.e = chartPointsForDataUsage;
        this.f = companiesStatistics;
        this.g = value;
    }

    public final c1.j a() {
        return this.b;
    }

    public final java.util.List b() {
        return this.c;
    }

    public final java.util.List c() {
        return this.e;
    }

    public final java.util.Map d() {
        return this.f;
    }

    public final c1.j e() {
        return this.d;
    }

    public boolean equals(Object object) {
        if (this != object) {
            boolean flag = object instanceof c1.d;
            if (flag) {
                c1.d item = (c1.d) object;
                String text = this.a;
                String text2 = item.a;
                boolean flag2 = kotlin.jvm.internal.p.b((Object) text, (Object) text2);
                if (flag2) {
                    c1.j item2 = this.b;
                    c1.j item3 = item.b;
                    boolean flag3 = kotlin.jvm.internal.p.b((Object) item2, (Object) item3);
                    if (flag3) {
                        java.util.List list = this.c;
                        java.util.List list2 = item.c;
                        boolean flag4 = kotlin.jvm.internal.p.b((Object) list, (Object) list2);
                        if (flag4) {
                            c1.j item4 = this.d;
                            c1.j item5 = item.d;
                            boolean flag5 = kotlin.jvm.internal.p.b((Object) item4, (Object) item5);
                            if (flag5) {
                                java.util.List list3 = this.e;
                                java.util.List list4 = item.e;
                                boolean flag6 = kotlin.jvm.internal.p.b((Object) list3, (Object) list4);
                                if (flag6) {
                                    java.util.Map map = this.f;
                                    java.util.Map map2 = item.f;
                                    boolean flag7 = kotlin.jvm.internal.p.b((Object) map, (Object) map2);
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

    public final long f() {
        return this.g;
    }

    public int hashCode() {
        String text = this.a;
        int value = text.hashCode();
        int value2 = (value * 31);
        c1.j item = this.b;
        int value3 = item.hashCode();
        int value4 = (value2 + value3);
        int value5 = (value4 * 31);
        java.util.List list = this.c;
        int value6 = list.hashCode();
        int value7 = (value5 + value6);
        int value8 = (value7 * 31);
        c1.j item2 = this.d;
        int value9 = item2.hashCode();
        int value10 = (value8 + value9);
        int value11 = (value10 * 31);
        java.util.List list2 = this.e;
        int value12 = list2.hashCode();
        int value13 = (value11 + value12);
        int value14 = (value13 * 31);
        java.util.Map map = this.f;
        int value15 = map.hashCode();
        int value16 = (value14 + value15);
        int value17 = (value16 * 31);
        long value18 = this.g;
        int value19 = Long.hashCode(value18);
        return (value17 + value19);
    }

    public String toString() {
        String text = this.a;
        c1.j item = this.b;
        java.util.List list = this.c;
        c1.j item2 = this.d;
        java.util.List list2 = this.e;
        java.util.Map map = this.f;
        long value = this.g;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("ApplicationStatistics(packageName=");
        stringBuilder.append(text);
        stringBuilder.append(", adsTrackersAndRequests=");
        stringBuilder.append((Object) item);
        stringBuilder.append(", chartPointsForAdsTrackersAndRequests=");
        stringBuilder.append((Object) list);
        stringBuilder.append(", dataUsage=");
        stringBuilder.append((Object) item2);
        stringBuilder.append(", chartPointsForDataUsage=");
        stringBuilder.append((Object) list2);
        stringBuilder.append(", companiesStatistics=");
        stringBuilder.append((Object) map);
        stringBuilder.append(", minTime=");
        stringBuilder.append(value);
        stringBuilder.append(")");
        return stringBuilder.toString();
    }
}
