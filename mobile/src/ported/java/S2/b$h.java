package S2;

/** HttpsFilteredAppsViewModel.kt */
public final class b$h {
    public final java.util.List a;
    public final java.util.List b;
    public final java.util.List c;
    public final java.util.List d;
    public final boolean e;

    public b$h(java.util.List appsToFilterHttpsTrafficSafely, java.util.List allAppsToFilterHttpsTraffic, java.util.List unsafeAppGroupsToShow, java.util.List unsafeAppsToShow, boolean flag) {
        kotlin.jvm.internal.p.g((Object) appsToFilterHttpsTrafficSafely, "appsToFilterHttpsTrafficSafely");
        kotlin.jvm.internal.p.g((Object) allAppsToFilterHttpsTraffic, "allAppsToFilterHttpsTraffic");
        kotlin.jvm.internal.p.g((Object) unsafeAppGroupsToShow, "unsafeAppGroupsToShow");
        kotlin.jvm.internal.p.g((Object) unsafeAppsToShow, "unsafeAppsToShow");
        this.a = appsToFilterHttpsTrafficSafely;
        this.b = allAppsToFilterHttpsTraffic;
        this.c = unsafeAppGroupsToShow;
        this.d = unsafeAppsToShow;
        this.e = flag;
    }

    public final java.util.List a() {
        return this.b;
    }

    public final java.util.List b() {
        return this.a;
    }

    public final java.util.List c() {
        return this.c;
    }

    public final boolean d() {
        return this.e;
    }

    public final java.util.List e() {
        return this.d;
    }

    public boolean equals(Object object) {
        if (this != object) {
            boolean flag = object instanceof S2.b$h;
            if (flag) {
                S2.b$h item = (S2.b$h) object;
                java.util.List list = this.a;
                java.util.List list2 = item.a;
                boolean flag2 = kotlin.jvm.internal.p.b((Object) list, (Object) list2);
                if (flag2) {
                    java.util.List list3 = this.b;
                    java.util.List list4 = item.b;
                    boolean flag3 = kotlin.jvm.internal.p.b((Object) list3, (Object) list4);
                    if (flag3) {
                        java.util.List list5 = this.c;
                        java.util.List list6 = item.c;
                        boolean flag4 = kotlin.jvm.internal.p.b((Object) list5, (Object) list6);
                        if (flag4) {
                            java.util.List list7 = this.d;
                            java.util.List list8 = item.d;
                            boolean flag5 = kotlin.jvm.internal.p.b((Object) list7, (Object) list8);
                            if (flag5) {
                                boolean flag6 = this.e;
                                boolean flag7 = item.e;
                                if (flag6 == flag7) {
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
        java.util.List list = this.a;
        int value = list.hashCode();
        int value2 = (value * 31);
        java.util.List list2 = this.b;
        int value3 = list2.hashCode();
        int value4 = (value2 + value3);
        int value5 = (value4 * 31);
        java.util.List list3 = this.c;
        int value6 = list3.hashCode();
        int value7 = (value5 + value6);
        int value8 = (value7 * 31);
        java.util.List list4 = this.d;
        int value9 = list4.hashCode();
        int value10 = (value8 + value9);
        int value11 = (value10 * 31);
        boolean flag = this.e;
        int value12 = Boolean.hashCode(flag);
        return (value11 + value12);
    }

    public String toString() {
        java.util.List list = this.a;
        java.util.List list2 = this.b;
        java.util.List list3 = this.c;
        java.util.List list4 = this.d;
        boolean flag = this.e;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("DisabledAppsToFilterHttpsTraffic(appsToFilterHttpsTrafficSafely=");
        stringBuilder.append((Object) list);
        stringBuilder.append(", allAppsToFilterHttpsTraffic=");
        stringBuilder.append((Object) list2);
        stringBuilder.append(", unsafeAppGroupsToShow=");
        stringBuilder.append((Object) list3);
        stringBuilder.append(", unsafeAppsToShow=");
        stringBuilder.append((Object) list4);
        stringBuilder.append(", unsafeAppsExist=");
        stringBuilder.append(flag);
        stringBuilder.append(")");
        return stringBuilder.toString();
    }
}
