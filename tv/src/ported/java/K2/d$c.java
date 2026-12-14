package K2;

/** DnsServersManager.kt */
public final class d$c implements x2.c {
    public final java.util.List e;
    public final L2.a i;
    public final java.util.List j;
    public L2.b k;
    public java.util.Map l;
    public java.util.Set m;

    public d$c(java.util.List providers, L2.a item, java.util.List customServers, L2.b item2, java.util.Map preferredServersByUser, java.util.Set availableServerTypes) {
        kotlin.jvm.internal.p.f((Object) providers, "providers");
        kotlin.jvm.internal.p.f((Object) customServers, "customServers");
        kotlin.jvm.internal.p.f((Object) preferredServersByUser, "preferredServersByUser");
        kotlin.jvm.internal.p.f((Object) availableServerTypes, "availableServerTypes");
        this.e = providers;
        this.i = item;
        this.j = customServers;
        this.k = item2;
        this.l = preferredServersByUser;
        this.m = availableServerTypes;
    }

    public final java.util.Set a() {
        return this.m;
    }

    public final java.util.List b() {
        return this.j;
    }

    public final java.util.Map c() {
        return this.l;
    }

    public final java.util.List d() {
        return this.e;
    }

    public final L2.b e() {
        return this.k;
    }

    public boolean equals(Object object) {
        if (this != object) {
            boolean flag = object instanceof K2.d$c;
            if (flag) {
                K2.d$c item = (K2.d$c) object;
                java.util.List list = this.e;
                java.util.List list2 = item.e;
                boolean flag2 = kotlin.jvm.internal.p.a((Object) list, (Object) list2);
                if (flag2) {
                    L2.a item2 = this.i;
                    L2.a item3 = item.i;
                    boolean flag3 = kotlin.jvm.internal.p.a((Object) item2, (Object) item3);
                    if (flag3) {
                        java.util.List list3 = this.j;
                        java.util.List list4 = item.j;
                        boolean flag4 = kotlin.jvm.internal.p.a((Object) list3, (Object) list4);
                        if (flag4) {
                            L2.b item4 = this.k;
                            L2.b item5 = item.k;
                            boolean flag5 = kotlin.jvm.internal.p.a((Object) item4, (Object) item5);
                            if (flag5) {
                                java.util.Map map = this.l;
                                java.util.Map map2 = item.l;
                                boolean flag6 = kotlin.jvm.internal.p.a((Object) map, (Object) map2);
                                if (flag6) {
                                    java.util.Set set = this.m;
                                    java.util.Set set2 = item.m;
                                    boolean flag7 = kotlin.jvm.internal.p.a((Object) set, (Object) set2);
                                    if (flag7) {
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
        return true;
    }

    public final L2.a f() {
        return this.i;
    }

    public final void g(L2.b item) {
        this.k = item;
    }

    public int hashCode() {
        java.util.List list = this.e;
        int value = list.hashCode();
        int value2 = (value * 31);
        L2.a item = this.i;
        if (item != null) {
            int value3 = item.hashCode();
            int value4 = (value2 + value3);
            int value5 = (value4 * 31);
            java.util.List list2 = this.j;
            int value6 = list2.hashCode();
            int value7 = (value5 + value6);
            int value8 = (value7 * 31);
            L2.b item2 = this.k;
            if (item2 != null) {
                int value9 = item2.hashCode();
                int value10 = (value8 + value9);
                int value11 = (value10 * 31);
                java.util.Map map = this.l;
                int value12 = map.hashCode();
                int value13 = (value11 + value12);
                int value14 = (value13 * 31);
                java.util.Set set = this.m;
                int value15 = set.hashCode();
                return (value14 + value15);
            }
            int value16 = (value8 + 0);
            int value17 = (value16 * 31);
            java.util.Map map2 = this.l;
            int value18 = map2.hashCode();
            int value19 = (value17 + value18);
            int value20 = (value19 * 31);
            java.util.Set set2 = this.m;
            int value21 = set2.hashCode();
            return (value20 + value21);
        }
        int value22 = (value2 + 0);
        int value23 = (value22 * 31);
        java.util.List list3 = this.j;
        int value24 = list3.hashCode();
        int value25 = (value23 + value24);
        int value26 = (value25 * 31);
        L2.b item3 = this.k;
        if (item3 != null) {
            int value27 = item3.hashCode();
            int value28 = (value26 + value27);
            int value29 = (value28 * 31);
            java.util.Map map3 = this.l;
            int value30 = map3.hashCode();
            int value31 = (value29 + value30);
            int value32 = (value31 * 31);
            java.util.Set set3 = this.m;
            int value33 = set3.hashCode();
            return (value32 + value33);
        }
        int value34 = (value26 + 0);
        int value35 = (value34 * 31);
        java.util.Map map4 = this.l;
        int value36 = map4.hashCode();
        int value37 = (value35 + value36);
        int value38 = (value37 * 31);
        java.util.Set set4 = this.m;
        int value39 = set4.hashCode();
        return (value38 + value39);
    }

    public String toString() {
        java.util.List list = this.e;
        L2.a item = this.i;
        java.util.List list2 = this.j;
        L2.b item2 = this.k;
        java.util.Map map = this.l;
        java.util.Set set = this.m;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("DnsData(providers=");
        stringBuilder.append((Object) list);
        stringBuilder.append(", systemProvider=");
        stringBuilder.append((Object) item);
        stringBuilder.append(", customServers=");
        stringBuilder.append((Object) list2);
        stringBuilder.append(", selectedServer=");
        stringBuilder.append((Object) item2);
        stringBuilder.append(", preferredServersByUser=");
        stringBuilder.append((Object) map);
        stringBuilder.append(", availableServerTypes=");
        stringBuilder.append((Object) set);
        stringBuilder.append(")");
        return stringBuilder.toString();
    }
}
