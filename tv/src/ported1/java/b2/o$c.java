package b2;

/** TvDialogDnsServersListViewModel.kt */
public final class o$c {
    public final b2.o$b a;
    public final java.util.List b;
    public final java.util.List c;
    public final java.util.List d;
    public final L2.b e;
    public final L2.b f;

    public o$c(b2.o$b automaticDnsServerItem, java.util.List adGuardProviders, java.util.List popularProviders, java.util.List customServers, L2.b item, L2.b item2) {
        kotlin.jvm.internal.p.f((Object) automaticDnsServerItem, "automaticDnsServerItem");
        kotlin.jvm.internal.p.f((Object) adGuardProviders, "adGuardProviders");
        kotlin.jvm.internal.p.f((Object) popularProviders, "popularProviders");
        kotlin.jvm.internal.p.f((Object) customServers, "customServers");
        this.a = automaticDnsServerItem;
        this.b = adGuardProviders;
        this.c = popularProviders;
        this.d = customServers;
        this.e = item;
        this.f = item2;
    }

    public final java.util.List a() {
        return this.b;
    }

    public final b2.o$b b() {
        return this.a;
    }

    public final java.util.List c() {
        return this.d;
    }

    public final L2.b d() {
        return this.f;
    }

    public final java.util.List e() {
        return this.c;
    }

    public boolean equals(Object object) {
        if (this != object) {
            boolean flag = object instanceof b2.o$c;
            if (flag) {
                b2.o$c item = (b2.o$c) object;
                b2.o$b item2 = this.a;
                b2.o$b item3 = item.a;
                boolean flag2 = kotlin.jvm.internal.p.a((Object) item2, (Object) item3);
                if (flag2) {
                    java.util.List list = this.b;
                    java.util.List list2 = item.b;
                    boolean flag3 = kotlin.jvm.internal.p.a((Object) list, (Object) list2);
                    if (flag3) {
                        java.util.List list3 = this.c;
                        java.util.List list4 = item.c;
                        boolean flag4 = kotlin.jvm.internal.p.a((Object) list3, (Object) list4);
                        if (flag4) {
                            java.util.List list5 = this.d;
                            java.util.List list6 = item.d;
                            boolean flag5 = kotlin.jvm.internal.p.a((Object) list5, (Object) list6);
                            if (flag5) {
                                L2.b item4 = this.e;
                                L2.b item5 = item.e;
                                boolean flag6 = kotlin.jvm.internal.p.a((Object) item4, (Object) item5);
                                if (flag6) {
                                    L2.b item6 = this.f;
                                    L2.b item7 = item.f;
                                    boolean flag7 = kotlin.jvm.internal.p.a((Object) item6, (Object) item7);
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

    public int hashCode() {
        b2.o$b item = this.a;
        int value = item.hashCode();
        int value2 = (value * 31);
        java.util.List list = this.b;
        int value3 = list.hashCode();
        int value4 = (value2 + value3);
        int value5 = (value4 * 31);
        java.util.List list2 = this.c;
        int value6 = list2.hashCode();
        int value7 = (value5 + value6);
        int value8 = (value7 * 31);
        java.util.List list3 = this.d;
        int value9 = list3.hashCode();
        int value10 = (value8 + value9);
        int value11 = (value10 * 31);
        L2.b item2 = this.e;
        if (item2 != null) {
            int value12 = item2.hashCode();
            int value13 = (value11 + value12);
            int value14 = (value13 * 31);
            L2.b item3 = this.f;
            if (item3 != null) {
                int value15 = item3.hashCode();
                return (value14 + value15);
            }
            return (value14 + 0);
        }
        int value16 = (value11 + 0);
        int value17 = (value16 * 31);
        L2.b item4 = this.f;
        if (item4 != null) {
            int value18 = item4.hashCode();
            return (value17 + value18);
        }
        return (value17 + 0);
    }

    public String toString() {
        b2.o$b item = this.a;
        java.util.List list = this.b;
        java.util.List list2 = this.c;
        java.util.List list3 = this.d;
        L2.b item2 = this.e;
        L2.b item3 = this.f;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("Configuration(automaticDnsServerItem=");
        stringBuilder.append((Object) item);
        stringBuilder.append(", adGuardProviders=");
        stringBuilder.append((Object) list);
        stringBuilder.append(", popularProviders=");
        stringBuilder.append((Object) list2);
        stringBuilder.append(", customServers=");
        stringBuilder.append((Object) list3);
        stringBuilder.append(", selectedServer=");
        stringBuilder.append((Object) item2);
        stringBuilder.append(", newCustomDnsServer=");
        stringBuilder.append((Object) item3);
        stringBuilder.append(")");
        return stringBuilder.toString();
    }
}
