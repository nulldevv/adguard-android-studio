package L2;

/** DnsServersViewModel.kt */
public final class f$e {
    public final java.util.List a;
    public final java.util.List b;
    public final java.util.List c;
    public final L2.f$g d;
    public final boolean e;
    public final boolean f;
    public final boolean g;
    public final boolean h;
    public final boolean i;
    public final I0.c j;
    public final X4.a k;

    public f$e(java.util.List adGuardProviders, java.util.List popularProviders, java.util.List customServers, L2.f$g selectedServer, boolean flag, boolean flag2, boolean flag3, boolean flag4, boolean flag5, I0.c item, X4.a colorStrategy) {
        kotlin.jvm.internal.p.g((Object) adGuardProviders, "adGuardProviders");
        kotlin.jvm.internal.p.g((Object) popularProviders, "popularProviders");
        kotlin.jvm.internal.p.g((Object) customServers, "customServers");
        kotlin.jvm.internal.p.g((Object) selectedServer, "selectedServer");
        kotlin.jvm.internal.p.g((Object) colorStrategy, "colorStrategy");
        this.a = adGuardProviders;
        this.b = popularProviders;
        this.c = customServers;
        this.d = selectedServer;
        this.e = flag;
        this.f = flag2;
        this.g = flag3;
        this.h = flag4;
        this.i = flag5;
        this.j = item;
        this.k = colorStrategy;
    }

    public final java.util.List a() {
        return this.a;
    }

    public final X4.a b() {
        return this.k;
    }

    public final java.util.List c() {
        return this.c;
    }

    public final boolean d() {
        return this.e;
    }

    public final boolean e() {
        return this.i;
    }

    public boolean equals(Object object) {
        if (this != object) {
            boolean flag = object instanceof L2.f$e;
            if (flag) {
                L2.f$e item = (L2.f$e) object;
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
                            L2.f$g item2 = this.d;
                            L2.f$g item3 = item.d;
                            boolean flag5 = kotlin.jvm.internal.p.b((Object) item2, (Object) item3);
                            if (flag5) {
                                boolean flag6 = this.e;
                                boolean flag7 = item.e;
                                if (flag6 == flag7) {
                                    boolean flag8 = this.f;
                                    boolean flag9 = item.f;
                                    if (flag8 == flag9) {
                                        boolean flag10 = this.g;
                                        boolean flag11 = item.g;
                                        if (flag10 == flag11) {
                                            boolean flag12 = this.h;
                                            boolean flag13 = item.h;
                                            if (flag12 == flag13) {
                                                boolean flag14 = this.i;
                                                boolean flag15 = item.i;
                                                if (flag14 == flag15) {
                                                    I0.c item4 = this.j;
                                                    I0.c item5 = item.j;
                                                    boolean flag16 = kotlin.jvm.internal.p.b((Object) item4, (Object) item5);
                                                    if (flag16) {
                                                        X4.a item6 = this.k;
                                                        X4.a item7 = item.k;
                                                        if (item6 == item7) {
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

    public final boolean f() {
        return this.h;
    }

    public final boolean g() {
        return this.g;
    }

    public final java.util.List h() {
        return this.b;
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
        L2.f$g item = this.d;
        int value9 = item.hashCode();
        int value10 = (value8 + value9);
        int value11 = (value10 * 31);
        boolean flag = this.e;
        int value12 = Boolean.hashCode(flag);
        int value13 = (value11 + value12);
        int value14 = (value13 * 31);
        boolean flag2 = this.f;
        int value15 = Boolean.hashCode(flag2);
        int value16 = (value14 + value15);
        int value17 = (value16 * 31);
        boolean flag3 = this.g;
        int value18 = Boolean.hashCode(flag3);
        int value19 = (value17 + value18);
        int value20 = (value19 * 31);
        boolean flag4 = this.h;
        int value21 = Boolean.hashCode(flag4);
        int value22 = (value20 + value21);
        int value23 = (value22 * 31);
        boolean flag5 = this.i;
        int value24 = Boolean.hashCode(flag5);
        int value25 = (value23 + value24);
        int value26 = (value25 * 31);
        I0.c item2 = this.j;
        if (item2 != null) {
            int value27 = item2.hashCode();
            int value28 = (value26 + value27);
            int value29 = (value28 * 31);
            X4.a item3 = this.k;
            int value30 = item3.hashCode();
            return (value29 + value30);
        }
        int value31 = (value26 + 0);
        int value32 = (value31 * 31);
        X4.a item4 = this.k;
        int value33 = item4.hashCode();
        return (value32 + value33);
    }

    public final boolean i() {
        return this.f;
    }

    public final I0.c j() {
        return this.j;
    }

    public final L2.f$g k() {
        return this.d;
    }

    public String toString() {
        java.util.List list = this.a;
        java.util.List list2 = this.b;
        java.util.List list3 = this.c;
        L2.f$g item = this.d;
        boolean flag = this.e;
        boolean flag2 = this.f;
        boolean flag3 = this.g;
        boolean flag4 = this.h;
        boolean flag5 = this.i;
        I0.c item2 = this.j;
        X4.a item3 = this.k;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("Configuration(adGuardProviders=");
        stringBuilder.append((Object) list);
        stringBuilder.append(", popularProviders=");
        stringBuilder.append((Object) list2);
        stringBuilder.append(", customServers=");
        stringBuilder.append((Object) list3);
        stringBuilder.append(", selectedServer=");
        stringBuilder.append((Object) item);
        stringBuilder.append(", dnsProtectionEnabled=");
        stringBuilder.append(flag);
        stringBuilder.append(", privateDnsEnabled=");
        stringBuilder.append(flag2);
        stringBuilder.append(", manualProxyEnabled=");
        stringBuilder.append(flag3);
        stringBuilder.append(", integrationOrOutboundProxyEnabled=");
        stringBuilder.append(flag4);
        stringBuilder.append(", fakeDnsEnabled=");
        stringBuilder.append(flag5);
        stringBuilder.append(", selectedProxy=");
        stringBuilder.append((Object) item2);
        stringBuilder.append(", colorStrategy=");
        stringBuilder.append((Object) item3);
        stringBuilder.append(")");
        return stringBuilder.toString();
    }
}
